package model;


import exceptions.MyException;
import model.ADT.MyIDictionary;
import model.ADT.MyIList;
import model.ADT.MyIStack;
import model.Values.IValue;
import model.Statements.IStmt;
import model.Values.StringValue;

import java.io.BufferedReader;

public class ProgramState {
    private final MyIStack<IStmt> exeStack;
    private final MyIDictionary<String, IValue> symbolTable;
    private final MyIList<IValue> out;
    private final IStmt originalProgram;
    private final MyIDictionary<StringValue, BufferedReader> fileTable;

    public ProgramState(MyIStack<IStmt> stack, MyIDictionary<String, IValue> symTable, MyIList<IValue> out, IStmt program, MyIDictionary<StringValue,BufferedReader> fileTable) throws MyException {
        this.exeStack = stack;
        this.symbolTable = symTable;
        this.out = out;
        this.originalProgram = program;
        this.exeStack.push(program);
        this.fileTable = fileTable;
    }

    public MyIStack<IStmt> getExeStack() { return exeStack; }
    public MyIDictionary<String, IValue> getSymTable() { return symbolTable; }
    public MyIList<IValue> getOut() { return out; }
    public IStmt getOriginalProgram() { return originalProgram; }
    public MyIDictionary<StringValue, BufferedReader> getFileTable() { return fileTable; }

    @Override
    public String toString() {
        return "Execution Stack:\n" + exeStack.toString() + "\n" +
                "Symbol Table:\n" + symbolTable.toString() + "\n" +
                "Output:\n" + out.toString() + "\n" +
                "File Table:\n" + fileTable.toString() + "\n";
    }

}
