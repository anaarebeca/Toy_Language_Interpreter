package view.commands;

import controller.Controller;
import model.adt.*;
import model.ProgramState;
import model.statements.IStmt;
import model.types.IType;
import model.values.IValue;
import model.values.StringValue;
import repository.Repository;

import java.io.BufferedReader;
import java.util.Scanner;

public class RunExample extends Command {
    private final IStmt program;
    private final String logFilePath;

    public RunExample(String key, String description, IStmt program, String logFilePath) {
        super(key, description);
        this.program = program;
        this.logFilePath = logFilePath;
    }

    @Override
    public void execute() {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter log file path for this execution: ");
            String userLogPath = scanner.nextLine();

            System.out.print("Use safe garbage collector? (true/false): ");
            boolean useSafeGC = scanner.nextBoolean();
            scanner.nextLine();

            System.out.println("Type checking program...");
            MyIDictionary<String, IType> typeEnv = new MyDictionary<>();
            program.typecheck(typeEnv);
            System.out.println("Type checking passed!");

            MyIStack<IStmt> stack = new MyStack<IStmt>();
            MyIDictionary<String, IValue> symTable = new MyDictionary<String, IValue>();
            MyIList<IValue> out = new MyList<IValue>();
            MyIDictionary<StringValue, BufferedReader> fileTable = new MyDictionary<StringValue, BufferedReader>();
            MyIHeap<Integer, IValue> heap = new MyHeap();
            MyISemaphoreTable semaphoreTable = new MySemaphoreTable();

            ProgramState state = new ProgramState(stack, symTable, out, program, fileTable, heap, semaphoreTable);
            Repository repo = new Repository(state, userLogPath);
            Controller ctr = new Controller(repo);

            ctr.setUseSafeGC(useSafeGC);
            ctr.allSteps();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}