package repository;
//TODO: VISITOR PATTERN
import exceptions.MyException;
import exceptions.RepositoryException;

import exceptions.VisitorException;
import model.adt.MyIStack;
import model.ProgramState;
import model.statements.CompStmt;
import model.statements.IStmt;
import model.utilities.StatementFormatterVisitor;
import model.utilities.ValueFormatterVisitor;
import model.values.IValue;
import model.values.StringValue;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Repository implements IRepository {

    private final List<ProgramState> programs;
    private int currentIndex;
    private final String logFilePath;

    public Repository(ProgramState initialProgram, String logFilePath) {
        this.programs = new ArrayList<>();
        this.programs.add(initialProgram);
        this.currentIndex = 0;
        this.logFilePath = logFilePath;

        try{
            PrintWriter writer = new PrintWriter(this.logFilePath);
            writer.print("");
        } catch (IOException e) {
            System.out.println("Repository !!ERROR!!: Could not clear log file: " + e.getMessage());
        }
    }

    @Override
    public ProgramState getCrtPrg() throws MyException {
        if(this.currentIndex >= programs.size())
            throw new RepositoryException("Repository: No such program");
        return programs.get(this.currentIndex);
    }

    @Override
    public void setCrtPrg(ProgramState program) {
        if(currentIndex < programs.size()){
            this.programs.set(this.currentIndex, program);
        } else {
            this.programs.add(program);
        }
    }

    @Override
    public String toString() {
        return "Repository: " + this.programs.size() + " programs, current: " + this.currentIndex + ", log: " + logFilePath;
    }

    @Override
    public void logPrgStateExec() throws MyException {
        ProgramState currentState = this.getCrtPrg();

        try (PrintWriter logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)))) {
            StatementFormatterVisitor stmtFormatter = new StatementFormatterVisitor();
            ValueFormatterVisitor valueFormatter = new ValueFormatterVisitor();

            logFile.println("**ExeStack:**");
            MyIStack<IStmt> stack = currentState.getExeStack();
            List<IStmt> reversedStack = stack.getReversed();
            for (IStmt stmt : reversedStack) {
                String formattedStmt = stmt.accept(stmtFormatter, currentState);
                logFile.println(formattedStmt);
            }

            logFile.println();

            logFile.println("SymTable:");
            for (String key : currentState.getSymTable().getKeySet()) {
                IValue value = currentState.getSymTable().getElem(key);
                String formattedValue = value.accept(valueFormatter);
                logFile.println(key + " --> " + formattedValue);
            }

            logFile.println();

            logFile.println("Out:");
            for (IValue value : currentState.getOut().getAll()) {
                String formattedValue = value.accept(valueFormatter);
                logFile.println(formattedValue);
            }

            logFile.println();

            logFile.println("FileTable:");
            for (StringValue key : currentState.getFileTable().getKeySet()) {
                logFile.println(key.accept(valueFormatter));
            }

            logFile.println();

            logFile.println("Heap:");
            for (Integer address : currentState.getHeap().getContent().keySet()) {
                IValue value = currentState.getHeap().getContent().get(address);
                String formattedValue = value.accept(valueFormatter);
                logFile.println(address + " -> " + formattedValue);
            }

            logFile.println();

        } catch(IOException | VisitorException e) {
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
