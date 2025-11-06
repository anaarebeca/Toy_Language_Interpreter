package view;

import controller.Controller;
import controller.IController;
import model.*;
import model.ADT.*;
import model.Expressions.*;
import model.Statements.*;
import model.Values.*;
import model.Types.*;
import repository.*;

import java.util.Scanner;

public class View {
    private IController controller;

    public View(IController controller) {
        this.controller = controller;
    }

    private IStmt createExample1() {
        return new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExpression(new IntValue(2))),
                        new PrintStmt(new VariableExpression("v"))
                )
        );
    }

    private IStmt createExample2() {
        return new CompStmt(
                new VarDeclStmt("a", new IntType()),
                new CompStmt(
                        new AssignStmt("a", new ArithmeticExpression('+',
                                new ValueExpression(new IntValue(2)),
                                new ArithmeticExpression('*',
                                        new ValueExpression(new IntValue(3)),
                                        new ValueExpression(new IntValue(5))
                                )
                        )),
                        new CompStmt(
                                new VarDeclStmt("b", new IntType()),
                                new CompStmt(
                                        new AssignStmt("b", new ArithmeticExpression('+',
                                                new ArithmeticExpression('-',
                                                        new VariableExpression("a"),
                                                        new ArithmeticExpression('/',
                                                                new ValueExpression(new IntValue(4)),
                                                                new ValueExpression(new IntValue(2))
                                                        )
                                                ),
                                                new ValueExpression(new IntValue(7))
                                        )),
                                        new PrintStmt(new VariableExpression("b"))
                                )
                        )
                )
        );
    }

    private IStmt createExample3() {
        return new CompStmt(
                new VarDeclStmt("a", new BoolType()),
                new CompStmt(
                        new AssignStmt("a", new ValueExpression(new BoolValue(false))),
                        new CompStmt(
                                new VarDeclStmt("v", new IntType()),
                                new CompStmt(
                                        new IfStmt(
                                                new VariableExpression("a"),
                                                new AssignStmt("v", new ValueExpression(new IntValue(2))),
                                                new AssignStmt("v", new ValueExpression(new IntValue(3)))
                                        ),
                                        new PrintStmt(new VariableExpression("v"))
                                )
                        )
                )
        );
    }

    public void runMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n<> Toy Language Interpreter <>");
            System.out.println("1. Run example 1: int v; v=2; Print(v)");
            System.out.println("2. Run example 2: int a; a=2+3*5; int b; b=a-4/2+7; Print(b)");
            System.out.println("3. Run example 3: bool a; a=false; int v; If a Then v=2 Else v=3; Print(v)");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            String choice = scanner.nextLine();
            try {
                switch (choice) {
                    case "1":
                        runProgram(createExample1(), "Example 1");
                        break;
                    case "2":
                        runProgram(createExample2(), "Example 2");
                        break;
                    case "3":
                        runProgram(createExample3(), "Example 3");
                        break;
                    case "4":
                        System.out.println("I'M FREE!");
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void runProgram(IStmt program, String name) throws Exception {
        MyIStack<IStmt> stack = new MyStack<>();
        MyIDictionary<String, IValue> symTable = new MyDictionary<>();
        MyIList<IValue> out = new MyList<>();

        ProgramState state = new ProgramState(stack, symTable, out, program);
        IRepository repo = new Repository(state);
        IController controller = new Controller(repo);
        controller.setDisplayFlag(true);

        System.out.println("\n<> Running " + name + " <>");
        controller.allSteps();
    }
}
