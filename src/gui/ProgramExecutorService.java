package gui;

import controller.Controller;
import exceptions.MyException;
import model.ProgramState;
import model.statements.IStmt;
import model.types.IType;
import model.values.IValue;
import model.values.StringValue;
import repository.IRepository;
import repository.Repository;
import model.adt.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.*;

public class ProgramExecutorService {
    private Controller controller;
    private IRepository repository;
    private List<IStmt> availablePrograms;
    private int currentProgramIndex;
    private List<IValue> finalOutput;

    public ProgramExecutorService(List<IStmt> programs) {
        this.availablePrograms = programs;
        this.currentProgramIndex = -1;
        this.finalOutput = new ArrayList<>();
    }

    public List<String> getAvailableProgramsStrings() {
        List<String> programStrings = new ArrayList<>();
        for (IStmt program : availablePrograms) {
            programStrings.add(program.toString());
        }
        return programStrings;
    }

    public void selectProgram(int index) throws MyException {
        this.currentProgramIndex = index;

        if (index < 0 || index >= availablePrograms.size()) {
            throw new MyException("Invalid program index");
        }

        IStmt selectedProgram = availablePrograms.get(index);
        System.out.println("DEBUG: Selected program: " + selectedProgram.toString());

        MyIDictionary<String, IType> typeEnv = new MyDictionary<>();
        selectedProgram.typecheck(typeEnv);
        System.out.println("DEBUG: Type checking passed for program");

        MyIStack<IStmt> stack = new MyStack<>();
        MyIDictionary<String, IValue> symTable = new MyDictionary<>();
        MyIList<IValue> out = new MyList<>();
        MyIDictionary<StringValue, BufferedReader> fileTable = new MyDictionary<>();
        MyIHeap<Integer, IValue> heap = new MyHeap();
        MyISemaphoreTable semaphoreTable = new MySemaphoreTable();

        ProgramState state = new ProgramState(stack, symTable, out, selectedProgram, fileTable, heap,  semaphoreTable);
        System.out.println("DEBUG: Created initial program state with ID: " + state.getId());

        List<ProgramState> programList = new ArrayList<>();
        programList.add(state);
        this.repository = new Repository(programList, "gui_log.txt");
        this.controller = new Controller(repository);
        this.controller.initializeExecutor();
        this.finalOutput.clear();

        System.out.println("DEBUG: Program initialized successfully");
    }

    public void oneStep() throws MyException {
        if (controller == null) {
            throw new MyException("No program selected!");
        }

        List<ProgramState> currentStates = repository.getPrgList();
        System.out.println("DEBUG: Before step - " + currentStates.size() + " program states");

        if (currentStates.isEmpty()) {
            throw new MyException("No more program states to execute!");
        }

        if (!currentStates.isEmpty()) {
            List<IValue> outputBefore = currentStates.getFirst().getOut().getAll();
            System.out.println("DEBUG: Output before step: " + outputBefore);
        }

        controller.oneStepForAllPrg(currentStates);

        List<IValue> currentOutput = new ArrayList<>();
        if (!currentStates.isEmpty()) {
            currentOutput = currentStates.getFirst().getOut().getAll();
        }

        currentStates = controller.removeCompletedPrg(currentStates);
        repository.setPrgList(currentStates);

        System.out.println("DEBUG: After step - " + currentStates.size() + " program states");
        System.out.println("DEBUG: Output produced in this step: " + currentOutput);

        if (currentStates.isEmpty() && !currentOutput.isEmpty()) {
            this.finalOutput = new ArrayList<>(currentOutput);
            System.out.println("DEBUG: Saved final output: " + finalOutput);
        }

        if (currentStates.isEmpty()) {
            controller.shutdownExecutor();
            System.out.println("DEBUG: Execution finished, executor shutdown");
        }
    }

    public int getNumberOfProgramStates() {
        return repository != null ? repository.getPrgList().size() : 0;
    }

    public Map<Integer, IValue> getHeapContent() {
        if (repository == null || repository.getPrgList().isEmpty()) {
            return new HashMap<>();
        }
        return repository.getPrgList().getFirst().getHeap().getContent();
    }

    public List<IValue> getOutput() {
        if (repository == null || repository.getPrgList().isEmpty()) {
            return new ArrayList<>(finalOutput);
        }
        return repository.getPrgList().getFirst().getOut().getAll();
    }

    public List<StringValue> getFileTable() {
        if (repository == null || repository.getPrgList().isEmpty()) {
            return new ArrayList<>();
        }
        return new ArrayList<>(repository.getPrgList().getFirst().getFileTable().getKeySet());
    }

    public List<Integer> getProgramStateIDs() {
        if (repository == null) {
            return new ArrayList<>();
        }
        List<Integer> ids = new ArrayList<>();
        for (ProgramState state : repository.getPrgList()) {
            ids.add(state.getId());
        }
        return ids;
    }

    public Map<String, IValue> getSymbolTableForProgramState(int id) {
        if (repository == null) {
            return new HashMap<>();
        }
        for (ProgramState state : repository.getPrgList()) {
            if (state.getId() == id) {
                return state.getSymTable().getValues();
            }
        }
        return new HashMap<>();
    }

    public List<String> getExecutionStackForProgramState(int id) {
        if (repository == null) {
            return new ArrayList<>();
        }
        for (ProgramState state : repository.getPrgList()) {
            if (state.getId() == id) {
                List<String> stackStrings = new ArrayList<>();
                for (IStmt stmt : state.getExeStack().getReversed()) {
                    stackStrings.add(stmt.toString());
                }
                return stackStrings;
            }
        }
        return new ArrayList<>();
    }

    public boolean isExecutionFinished() {
        return repository != null && repository.getPrgList().isEmpty();
    }

    public boolean isProgramInitialized() {
        return controller != null && repository != null;
    }

    public void cleanup() {
        System.out.println("CLEANUP: Starting cleanup of ProgramExecutorService");

        if (controller != null) {
            controller.shutdownExecutor();
            System.out.println("CLEANUP: Controller executor shutdown");
        }

        closeAllOpenFiles();

        controller = null;
        repository = null;
        finalOutput.clear();

        System.out.println("CLEANUP: Cleanup completed");
    }

    private void closeAllOpenFiles() {
        if (repository == null || repository.getPrgList() == null) {
            return;
        }

        int filesClosed = 0;
        for (ProgramState state : repository.getPrgList()) {
            MyIDictionary<StringValue, BufferedReader> fileTable = state.getFileTable();
            for (BufferedReader reader : fileTable.getValues().values()) {
                try {
                    reader.close();
                    filesClosed++;
                    System.out.println("CLEANUP: Closed file reader");
                } catch (IOException e) {
                    System.out.println("CLEANUP: Error closing file - " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("CLEANUP: Unexpected error - " + e.getMessage());
                }
            }
        }

        if (filesClosed > 0) {
            System.out.println("CLEANUP: Closed " + filesClosed + " open file(s)");
        }
    }

    public boolean hasOpenFiles() {
        if (repository == null || repository.getPrgList() == null) {
            return false;
        }

        for (ProgramState state : repository.getPrgList()) {
            if (!state.getFileTable().getValues().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public Map<Integer, Pair<Integer, List<Integer>>> getSemaphoreContent() {
        if (repository == null || repository.getPrgList().isEmpty()) {
            return new HashMap<>();
        }
        return repository.getPrgList().getFirst().getSemaphoreTable().getContent();
    }
}