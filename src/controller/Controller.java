package controller;

import model.ProgramState;
import model.statements.IStmt;
import repository.IRepository;
import exceptions.MyException;
import exceptions.ControllerException;

public class Controller implements IController {

    private IRepository repo;
    private boolean displayFlag;

    public Controller(IRepository repo) {
        this.repo = repo;
        this.displayFlag = false;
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
}

