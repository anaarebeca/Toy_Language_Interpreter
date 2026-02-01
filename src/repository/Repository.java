package repository;
import exceptions.MyException;
import exceptions.RepositoryException;

import model.adt.MyISemaphoreTable;
import model.adt.MyIStack;
import model.ProgramState;
import model.adt.Pair;
import model.statements.CompStmt;
import model.statements.IStmt;
import model.values.IValue;
import model.values.StringValue;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Repository implements IRepository {

    private List<ProgramState> programStates;
    private final String logFilePath;

    public Repository(ProgramState initialProgram, String logFilePath) {
        this.programStates = new ArrayList<>();
        this.programStates.add(initialProgram);
        this.logFilePath = logFilePath;

        try{
            PrintWriter writer = new PrintWriter(this.logFilePath);
            writer.print("");
        } catch (IOException e) {
            System.out.println("Repository !!ERROR!!: Could not clear log file: " + e.getMessage());
        }
    }

    public Repository(List<ProgramState> programStates, String logFilePath) {
        this.programStates = new ArrayList<>(programStates);
        this.logFilePath = logFilePath;

        try{
            PrintWriter writer = new PrintWriter(this.logFilePath);
            writer.print("");
        } catch (IOException e) {
            System.out.println("Repository !!ERROR!!: Could not clear log file: " + e.getMessage());
        }
    }

    @Override
    public List<ProgramState> getPrgList() {
        return new ArrayList<>(this.programStates);
    }

    @Override
    public void setPrgList(List<ProgramState> programStates) {
        this.programStates = new ArrayList<>(programStates);
    }

    @Override
    public String toString() {
        return "Repository: " + this.programStates.size() + " programs, log: " + logFilePath;
    }

    @Override
    public void logPrgStateExec(ProgramState state) throws MyException {
        try (PrintWriter logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)))) {
            logFile.println("<> Thread ID: " + state.getId() + " <>");

            logFile.println("ExeStack:");
            MyIStack<IStmt> stack = state.getExeStack();
            List<IStmt> reversedStack = stack.getReversed();
            for (IStmt stmt : reversedStack) {
                String formattedStmt = formatStatementForLog(stmt);
                logFile.println(formattedStmt);
            }

            logFile.println();

            logFile.println("SymTable:");
            for (String key : state.getSymTable().getKeySet()) {
                IValue value = state.getSymTable().getElem(key);
                logFile.println(key + " --> " + value.toString());
            }

            logFile.println();

            logFile.println("Out:");
            for (IValue value : state.getOut().getAll()) {
                logFile.println(value.toString());
            }

            logFile.println();

            logFile.println("FileTable:");
            for (StringValue key : state.getFileTable().getKeySet()) {
                logFile.println(key.toString());
            }

            logFile.println();

            logFile.println("Heap:");
            for (Integer address : state.getHeap().getContent().keySet()) {
                IValue value = state.getHeap().get(address);
                logFile.println(address + " -> " + value.toString());
            }

            logFile.println();

            logFile.println("SemaphoreTable:");
            MyISemaphoreTable semaphoreTable = state.getSemaphoreTable();
            Map<Integer, Pair<Integer, List<Integer>>> semaphoreContent = semaphoreTable.getContent();
            for (Map.Entry<Integer, Pair<Integer, List<Integer>>> entry : semaphoreContent.entrySet()) {
                logFile.println(entry.getKey() + " -> (" +
                        entry.getValue().getFirst() + ", " +
                        entry.getValue().getSecond().toString() + ")");
            }

            logFile.println();
            logFile.flush();

        } catch(IOException e) {
            throw new MyException("Repository: Cannot write to log file --> " + e.getMessage());
        }
    }

    private String formatStatementForLog(IStmt stmt) {
        if (stmt instanceof CompStmt) {
            CompStmt comp = (CompStmt) stmt;

            return formatStatementForLog(comp.getFirst()) + "\n" + formatStatementForLog(comp.getSecond());
        } else {
            return stmt.toString();
        }
    }
}
