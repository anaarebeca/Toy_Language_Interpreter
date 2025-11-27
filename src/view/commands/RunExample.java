package view.commands;

import controller.Controller;
import model.adt.*;
import model.ProgramState;
import model.statements.IStmt;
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

            MyIStack<IStmt> stack = new MyStack<>();
            MyIDictionary<String, IValue> symTable = new MyDictionary<>();
            MyIList<IValue> out = new MyList<>();
            MyIDictionary<StringValue, BufferedReader> fileTable = new MyDictionary<>();

            ProgramState state = new ProgramState(stack, symTable, out, program, fileTable);
            Repository repo = new Repository(state, userLogPath);
            Controller ctr = new Controller(repo);

            ctr.allSteps();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}