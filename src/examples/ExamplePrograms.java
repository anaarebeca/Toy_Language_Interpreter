package examples;

import model.statements.*;
import model.expressions.*;
import model.values.*;
import model.types.*;

public class ExamplePrograms {

    public static IStmt createExample1() {
        return new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExpression(new IntValue(2))),
                        new PrintStmt(new VariableExpression("v"))
                )
        );
    }

    public static IStmt createExample2() {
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

    public static IStmt createExample3() {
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

    public static IStmt createExample4() {
        return new CompStmt(
                new VarDeclStmt("varf", new StringType()),
                new CompStmt(
                        new AssignStmt("varf", new ValueExpression(new StringValue("test.in"))),
                        new CompStmt(
                                new OpenRFileStmt(new VariableExpression("varf")),
                                new CompStmt(
                                        new VarDeclStmt("varc", new IntType()),
                                        new CompStmt(
                                                new ReadFileStmt(new VariableExpression("varf"), "varc"),
                                                new CompStmt(
                                                        new PrintStmt(new VariableExpression("varc")),
                                                        new CompStmt(
                                                                new ReadFileStmt(new VariableExpression("varf"), "varc"),
                                                                new CompStmt(
                                                                        new PrintStmt(new VariableExpression("varc")),
                                                                        new CloseRFileStmt(new VariableExpression("varf"))
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )
                )
        );
    }

    public static IStmt createHeapExample1() {
        return new CompStmt(
                new VarDeclStmt("v", new RefType(new IntType())),
                new CompStmt(
                        new NewStmt("v", new ValueExpression(new IntValue(20))),
                        new PrintStmt(new HeapReadExpression(new VariableExpression("v")))
                )
        );
    }

    public static IStmt createHeapExample2() {
        return new CompStmt(
                new VarDeclStmt("v", new RefType(new IntType())),
                new CompStmt(
                        new NewStmt("v", new ValueExpression(new IntValue(20))),
                        new CompStmt(
                                new VarDeclStmt("a", new RefType(new RefType(new IntType()))),
                                new CompStmt(
                                        new NewStmt("a", new VariableExpression("v")),
                                        new CompStmt(
                                                new NewStmt("v", new ValueExpression(new IntValue(30))),
                                                new PrintStmt(new HeapReadExpression(new HeapReadExpression(new VariableExpression("a"))))
                                        )
                                )
                        )
                )
        );
    }

    public static IStmt createHeapExample3() {
        return new CompStmt(
                new VarDeclStmt("v", new RefType(new IntType())),
                new CompStmt(
                        new NewStmt("v", new ValueExpression(new IntValue(20))),
                        new CompStmt(
                                new PrintStmt(new HeapReadExpression(new VariableExpression("v"))),
                                new CompStmt(
                                        new HeapWriteStmt("v", new ValueExpression(new IntValue(30))),
                                        new PrintStmt(new ArithmeticExpression('+',
                                                new HeapReadExpression(new VariableExpression("v")),
                                                new ValueExpression(new IntValue(5))
                                        ))
                                )
                        )
                )
        );
    }

    public static IStmt createWhileExample() {
        return new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExpression(new IntValue(4))),
                        new CompStmt(
                                new WhileStmt(
                                        new RelationalExpression(">", new VariableExpression("v"), new ValueExpression(new IntValue(0))),
                                        new CompStmt(
                                                new PrintStmt(new VariableExpression("v")),
                                                new AssignStmt("v", new ArithmeticExpression('-',
                                                        new VariableExpression("v"),
                                                        new ValueExpression(new IntValue(1))
                                                ))
                                        )
                                ),
                                new PrintStmt(new VariableExpression("v"))
                        )
                )
        );
    }

    public static IStmt createForkAssignmentExample() {
        return new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new VarDeclStmt("a", new RefType(new IntType())),
                        new CompStmt(
                                new AssignStmt("v", new ValueExpression(new IntValue(10))),
                                new CompStmt(
                                        new NewStmt("a", new ValueExpression(new IntValue(22))),
                                        new CompStmt(
                                                new ForkStmt(
                                                        new CompStmt(
                                                                new HeapWriteStmt("a", new ValueExpression(new IntValue(30))),
                                                                new CompStmt(
                                                                        new AssignStmt("v", new ValueExpression(new IntValue(32))),
                                                                        new CompStmt(
                                                                                new PrintStmt(new VariableExpression("v")),
                                                                                new PrintStmt(new HeapReadExpression(new VariableExpression("a")))
                                                                        )
                                                                )
                                                        )
                                                ),
                                                new CompStmt(
                                                        new PrintStmt(new VariableExpression("v")),
                                                        new PrintStmt(new HeapReadExpression(new VariableExpression("a")))
                                                )
                                        )
                                )
                        )
                )
        );
    }

    public static IStmt createWrongExample() {
        return new CompStmt(
                new VarDeclStmt("v", new RefType(new IntType())),
                new NewStmt("v", new ValueExpression(new BoolValue(false)))  // ERROR: bool in int ref
        );
    }

    public static IStmt createSwitchExample() {
        return new CompStmt(
                new VarDeclStmt("a", new IntType()),
                new CompStmt(
                        new VarDeclStmt("b", new IntType()),
                        new CompStmt(
                                new VarDeclStmt("c", new IntType()),
                                new CompStmt(
                                        new AssignStmt("a", new ValueExpression(new IntValue(1))),
                                        new CompStmt(
                                                new AssignStmt("b", new ValueExpression(new IntValue(2))),
                                                new CompStmt(
                                                        new AssignStmt("c", new ValueExpression(new IntValue(5))),
                                                        new CompStmt(
                                                                // Main switch statement:
                                                                // switch(a*10)
                                                                //   (case (b*c): print(a);print(b))
                                                                //   (case (10): print(100);print(200))
                                                                //   (default: print(300))
                                                                new SwitchStmt(
                                                                        new ArithmeticExpression('*',
                                                                                new VariableExpression("a"),
                                                                                new ValueExpression(new IntValue(10))),
                                                                        new ArithmeticExpression('*',
                                                                                new VariableExpression("b"),
                                                                                new VariableExpression("c")),
                                                                        new CompStmt(
                                                                                new PrintStmt(new VariableExpression("a")),
                                                                                new PrintStmt(new VariableExpression("b"))),

                                                                        new ValueExpression(new IntValue(10)),

                                                                        //case 2
                                                                        new CompStmt(
                                                                                new PrintStmt(new ValueExpression(new IntValue(100))),
                                                                                new PrintStmt(new ValueExpression(new IntValue(200)))
                                                                        ),

                                                                        new PrintStmt(new ValueExpression(new IntValue(300)))
                                                                ),

                                                                //extra last print
                                                                new PrintStmt(new ValueExpression(new IntValue(300)))
                                                        )
                                                )
                                        )
                                )
                        )
                )
        );
    }

    public static IStmt createSemaphoreExample() {
        return new CompStmt(
                new VarDeclStmt("v1", new RefType(new IntType())),
                new CompStmt(
                        new VarDeclStmt("cnt", new IntType()),
                        new CompStmt(
                                new NewStmt("v1", new ValueExpression(new IntValue(1))),
                                new CompStmt(
                                        new CreateSemaphoreStmt("cnt", new HeapReadExpression(new VariableExpression("v1"))),
                                        new CompStmt(
                                                new ForkStmt(
                                                        new CompStmt(
                                                                new AcquireStmt("cnt"),
                                                                new CompStmt(
                                                                        new HeapWriteStmt("v1",
                                                                                new ArithmeticExpression('*',
                                                                                        new HeapReadExpression(new VariableExpression("v1")),
                                                                                        new ValueExpression(new IntValue(10))
                                                                                )
                                                                        ),
                                                                        new CompStmt(
                                                                                new PrintStmt(new HeapReadExpression(new VariableExpression("v1"))),
                                                                                new ReleaseStmt("cnt")
                                                                        )
                                                                )
                                                        )
                                                ),
                                                new CompStmt(
                                                        new ForkStmt(
                                                                new CompStmt(
                                                                        new AcquireStmt("cnt"),
                                                                        new CompStmt(
                                                                                new HeapWriteStmt("v1",
                                                                                        new ArithmeticExpression('*',
                                                                                                new HeapReadExpression(new VariableExpression("v1")),
                                                                                                new ValueExpression(new IntValue(10))
                                                                                        )
                                                                                ),
                                                                                new CompStmt(
                                                                                        new HeapWriteStmt("v1",
                                                                                                new ArithmeticExpression('*',
                                                                                                        new HeapReadExpression(new VariableExpression("v1")),
                                                                                                        new ValueExpression(new IntValue(2))
                                                                                                )
                                                                                        ),
                                                                                        new CompStmt(
                                                                                                new PrintStmt(new HeapReadExpression(new VariableExpression("v1"))),
                                                                                                new ReleaseStmt("cnt")
                                                                                        )
                                                                                )
                                                                        )
                                                                )
                                                        ),
                                                        new CompStmt(
                                                                new AcquireStmt("cnt"),
                                                                new CompStmt(
                                                                        new PrintStmt(
                                                                                new ArithmeticExpression('-',
                                                                                        new HeapReadExpression(new VariableExpression("v1")),
                                                                                        new ValueExpression(new IntValue(1))
                                                                                )
                                                                        ),
                                                                        new ReleaseStmt("cnt")
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )
                )
        );
    }

}