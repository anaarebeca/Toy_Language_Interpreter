package controller;

import model.ProgramState;
import repository.IRepository;
import exceptions.MyException;
import model.utilities.GarbageCollector;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class Controller implements IController {

    private IRepository repo;
    private boolean displayFlag;
    private boolean useSafeGC;
    private ExecutorService executor;

    public Controller(IRepository repo) {
        this.repo = repo;
        this.displayFlag = false;
        this.useSafeGC = false;
        this.executor = null;
    }

    @Override
    public List<ProgramState> removeCompletedPrg(List<ProgramState> iPrgList) {
        return iPrgList.stream()
                .filter(ProgramState::isNotCompleted)
                .collect(Collectors.toList());
    }

    @Override
    public void oneStepForAllPrg(List<ProgramState> prgList) throws MyException {
        System.out.println("DEBUG: oneStepForAllPrg with " + prgList.size() + " states");

        if (executor == null || executor.isShutdown()) {
            executor = Executors.newFixedThreadPool(2);
        }

        for (ProgramState state : prgList) {
            System.out.println("DEBUG: State " + state.getId() + " - Stack empty? " + state.getExeStack().isEmpty());
        }

        prgList.forEach(prg -> {
            try {
                repo.logPrgStateExec(prg);
            } catch (MyException e) {
                System.out.println("Controller: logging error: " + e.getMessage());
            }
        });

        List<Callable<ProgramState>> callableList = prgList.stream()
                .map((ProgramState p) -> (Callable<ProgramState>)(() -> p.oneStep()))
                .collect(Collectors.toList());

        List<ProgramState> newPrograms = new ArrayList<>();
        List<Integer> indicesToRemove = new ArrayList<>();

        try {
            List<Future<ProgramState>> futures = this.executor.invokeAll(callableList);

            for (int i = 0; i < futures.size(); i++) {
                try {
                    ProgramState result = futures.get(i).get();
                    if (result != null) {
                        newPrograms.add(result);
                    }
                } catch (ExecutionException e) {
                    System.out.println("Thread " + prgList.get(i).getId() + " failed: " + e.getCause().getMessage());
                    indicesToRemove.add(i);
                } catch (CancellationException e) {
                    System.out.println("Thread " + prgList.get(i).getId() + " was cancelled");
                    indicesToRemove.add(i);
                } catch (InterruptedException e) {
                    System.out.println("Thread " + prgList.get(i).getId() + " was interrupted");
                    indicesToRemove.add(i);
                    Thread.currentThread().interrupt();
                }
            }
        } catch (InterruptedException e) {
            throw new MyException("invokeAll interrupted: " + e.getMessage());
        }

        Collections.reverse(indicesToRemove);
        for (int index : indicesToRemove) {
            prgList.remove(index);
        }

        prgList.addAll(newPrograms);

        prgList.forEach(prg -> {
            try {
                this.repo.logPrgStateExec(prg);
            } catch (MyException e) {
                System.out.println("Logging error: " + e.getMessage());
            }
        });

        this.repo.setPrgList(prgList);

        for (ProgramState state : prgList) {
            System.out.println("DEBUG: State " + state.getId() + " - Output size: " + state.getOut().getAll().size());
        }
    }

    @Override
    public void allSteps() throws MyException {
        executor = Executors.newFixedThreadPool(2);

        List<ProgramState> prgList = removeCompletedPrg(repo.getPrgList());

        while (!prgList.isEmpty()) {
            conservativeGarbageCollector(prgList);

            oneStepForAllPrg(prgList);

            prgList = removeCompletedPrg(repo.getPrgList());
        }

        executor.shutdownNow();

        repo.setPrgList(prgList);

        if (displayFlag) {
            displayState();
        }
    }

    @Override
    public void displayState() {
        try {
            List<ProgramState> programs = repo.getPrgList();
            if (programs.isEmpty()) {
                System.out.println("No active programs.");
                return;
            }

            System.out.println("<> Active Threads <>");
            for (ProgramState program : programs) {
                System.out.println(program.toString());
            }

            ProgramState first = programs.getFirst();
            System.out.println("<> Shared Heap <>");
            System.out.println(first.getHeap().toString());
            System.out.println("<> Shared Out <>");
            System.out.println(first.getOut().toString());

        } catch (Exception e) {
            System.out.println("Controller: Error displaying state: " + e.getMessage());
        }
    }

    public void setDisplayFlag(boolean flag) {
        this.displayFlag = flag;
    }

    public void setUseSafeGC(boolean useSafeGC) {
        this.useSafeGC = useSafeGC;
    }

    private void conservativeGarbageCollector(List<ProgramState> programStates) {
        if (programStates.isEmpty()) {
            return;
        }

        List<Integer> allAddresses = new ArrayList<>();
        for (ProgramState state : programStates) {
            List<Integer> addresses = GarbageCollector.getAddrFromSymTable(state.getSymTable().getValues().values());
            allAddresses.addAll(addresses);
        }

        ProgramState firstState = programStates.getFirst();

        if (useSafeGC) {
            firstState.getHeap().setContent(GarbageCollector.safeGarbageCollector(allAddresses, firstState.getHeap().getContent()));
        } else {
            firstState.getHeap().setContent(GarbageCollector.unsafeGarbageCollector(allAddresses, firstState.getHeap().getContent()));
        }

    }

    public void initializeExecutor() {
        if (executor == null || executor.isShutdown()) {
            executor = Executors.newFixedThreadPool(2);
            System.out.println("CONTROLLER DEBUG: Executor initialized");
        }
    }

    public void shutdownExecutor() {
        if (executor != null && !executor.isShutdown()) {
            executor.shutdownNow();
            System.out.println("CONTROLLER DEBUG: Executor shutdown");
        }
    }
}

