package view.commands;

import controller.Controller;
import model.ADT.*;
import model.ProgramState;
import model.Statements.IStmt;
import model.Values.IValue;
import model.Values.StringValue;
import repository.Repository;

import java.io.BufferedReader;
import java.util.Scanner;

public class RunExample extends Command {
    private IStmt program;
    private String logFilePath;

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