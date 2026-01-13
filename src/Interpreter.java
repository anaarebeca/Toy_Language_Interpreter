import view.TextMenu;
import view.commands.ExitCommand;
import view.commands.RunExample;
import model.statements.*;
import model.expressions.*;
import model.values.*;
import model.types.*;
import examples.ExamplePrograms;

public class Interpreter {
    public static void main(String[] args) {
        IStmt ex1 = ExamplePrograms.createExample1();
        IStmt ex2 = ExamplePrograms.createExample2();
        IStmt ex3 = ExamplePrograms.createExample3();
        IStmt ex4 = ExamplePrograms.createExample4();

        IStmt heapEx1 = ExamplePrograms.createHeapExample1();
        IStmt heapEx2 = ExamplePrograms.createHeapExample2();
        IStmt heapEx3 = ExamplePrograms.createHeapExample3();
        IStmt whileEx = ExamplePrograms.createWhileExample();

        IStmt forkAssignmentEx = ExamplePrograms.createForkAssignmentExample();
        IStmt wrongtypecheck =  ExamplePrograms.createWrongExample();

        TextMenu menu = new TextMenu();

        menu.addCommand(new ExitCommand("0", "exit"));
        menu.addCommand(new RunExample("1", ex1.toString(), ex1, "log1.txt"));
        menu.addCommand(new RunExample("2", ex2.toString(), ex2, "log2.txt"));
        menu.addCommand(new RunExample("3", ex3.toString(), ex3, "log3.txt"));
        menu.addCommand(new RunExample("4", ex4.toString(), ex4, "log4.txt"));

        menu.addCommand(new RunExample("5", "Heap Example 1: Basic allocation and read", heapEx1, "log_heap1.txt"));
        menu.addCommand(new RunExample("6", "Heap Example 2: Nested references", heapEx2, "log_heap2.txt"));
        menu.addCommand(new RunExample("7", "Heap Example 3: Heap writing", heapEx3, "log_heap3.txt"));
        menu.addCommand(new RunExample("8", "While Example", whileEx, "log_while.txt"));

        menu.addCommand(new RunExample("9", "Assignment Fork Example", forkAssignmentEx, "log_fork1.txt"));
        menu.addCommand(new RunExample("10", "Wrong Type checker check", wrongtypecheck, "log_wrongtype.txt"));

        menu.show();
    }
}