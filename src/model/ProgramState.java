package model;


import exceptions.MyException;
import model.ADT.MyIDictionary;
import model.ADT.MyIList;
import model.ADT.MyIStack;
import model.Values.IValue;
import model.Statements.IStmt;

public class ProgramState {
    private final MyIStack<IStmt> exeStack;
    private final MyIDictionary<String, IValue> symbolTable;
    private final MyIList<IValue> out;
    private final IStmt originalProgram;

    public ProgramState(MyIStack<IStmt> stack, MyIDictionary<String, IValue> symTable, MyIList<IValue> out, IStmt program) throws MyException {
        this.exeStack = stack;
        this.symbolTable = symTable;
        this.out = out;
        this.originalProgram = program;
        this.exeStack.push(program);
    }

    public MyIStack<IStmt> getExeStack() { return exeStack; }
    public MyIDictionary<String, IValue> getSymTable() { return symbolTable; }
    public MyIList<IValue> getOut() { return out; }
    public IStmt getOriginalProgram() { return originalProgram; }

    @Override
    public String toString() {
        return "Execution Stack:\n" + exeStack.toString() + "\n" +
                "Symbol Table:\n" + symbolTable.toString() + "\n" +
                "Output:\n" + out.toString() + "\n";
    }

}
