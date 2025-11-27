package model;


import exceptions.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.adt.MyIList;
import model.adt.MyIStack;
import model.values.IValue;
import model.statements.IStmt;
import model.values.StringValue;

import java.io.BufferedReader;

public class ProgramState {
    private final MyIStack<IStmt> exeStack;
    private final MyIDictionary<String, IValue> symbolTable;
    private final MyIList<IValue> out;
    private final IStmt originalProgram;
    private final MyIDictionary<StringValue, BufferedReader> fileTable;
    private final MyIHeap<Integer, IValue> heap;

    public ProgramState(MyIStack<IStmt> stack, MyIDictionary<String, IValue> symTable, MyIList<IValue> out, IStmt program, MyIDictionary<StringValue,BufferedReader> fileTable, MyIHeap<Integer,IValue> heap) throws MyException {
        this.exeStack = stack;
        this.symbolTable = symTable;
        this.out = out;
        this.originalProgram = program;
        this.exeStack.push(program);
        this.fileTable = fileTable;
        this.heap = heap;
    }

    public MyIStack<IStmt> getExeStack() { return exeStack; }
    public MyIDictionary<String, IValue> getSymTable() { return symbolTable; }
    public MyIList<IValue> getOut() { return out; }
    public IStmt getOriginalProgram() { return originalProgram; }
    public MyIDictionary<StringValue, BufferedReader> getFileTable() { return fileTable; }
    public MyIHeap<Integer, IValue> getHeap() { return heap; }

    @Override
    public String toString() {
        return "Execution Stack:\n" + exeStack.toString() + "\n" +
                "Symbol Table:\n" + symbolTable.toString() + "\n" +
                "Output:\n" + out.toString() + "\n" +
                "File Table:\n" + fileTable.toString() + "\n" +
                "Heap:\n" + heap.toString() + "\n";
    }

}
