package controller;

import model.ProgramState;
import model.statements.IStmt;
import repository.IRepository;
import exceptions.MyException;
import exceptions.ControllerException;
import model.utilities.GarbageCollector;

import java.util.List;

public class Controller implements IController {

    private IRepository repo;
    private boolean displayFlag;
    private boolean useSafeGC;

    public Controller(IRepository repo) {
        this.repo = repo;
        this.displayFlag = false;
        this.useSafeGC = false;
    }

    @Override
    public void oneStep() throws MyException {
        ProgramState state = repo.getCrtPrg();
        if(state.getExeStack().isEmpty()) {
            throw new ControllerException("Controller: Program state stack is empty");
        }

        IStmt curStmt = state.getExeStack().pop();
        curStmt.execute(state);

        if(displayFlag) {
            displayState();
        }
    }

    @Override
    public void allSteps() throws MyException {
        ProgramState state = repo.getCrtPrg();
        repo.logPrgStateExec();

        while(!state.getExeStack().isEmpty()) {
            oneStep();
            repo.logPrgStateExec();

            List<Integer> addresses = GarbageCollector.getAddrFromSymTable(
                    state.getSymTable().getValues().values()
            );

            state.getHeap().setContent(
                    useSafeGC
                            ? GarbageCollector.safeGarbageCollector(addresses, state.getHeap().getContent())
                            : GarbageCollector.unsafeGarbageCollector(addresses, state.getHeap().getContent())
            );
            repo.logPrgStateExec();
        }

        if(displayFlag) {
            displayState();
        }
    }

    @Override
    public void displayState() {
        try {
            System.out.println(this.repo.getCrtPrg().toString());
        } catch (MyException e) {
            System.out.println("Error displaying state: " + e.getMessage());
        }
    }

    public void setDisplayFlag(boolean flag) {
        this.displayFlag = flag;
    }

    public void setUseSafeGC(boolean useSafeGC) {
        this.useSafeGC = useSafeGC;
    }
}

