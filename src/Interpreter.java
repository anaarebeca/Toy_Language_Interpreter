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

        TextMenu menu = new TextMenu();

        menu.addCommand(new ExitCommand("0", "exit"));
        menu.addCommand(new RunExample("1", ex1.toString(), ex1, "log1.txt"));
        menu.addCommand(new RunExample("2", ex2.toString(), ex2, "log2.txt"));
        menu.addCommand(new RunExample("3", ex3.toString(), ex3, "log3.txt"));
        menu.addCommand(new RunExample("4", ex4.toString(), ex4, "log4.txt"));

        menu.show();
    }
}