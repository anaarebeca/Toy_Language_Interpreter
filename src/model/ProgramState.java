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
    private final int id;
    private static int nextID = 1;

    private static synchronized int generateID(){
        return nextID++;
    }

    public ProgramState(MyIStack<IStmt> stack, MyIDictionary<String, IValue> symTable, MyIList<IValue> out, IStmt program, MyIDictionary<StringValue,BufferedReader> fileTable, MyIHeap<Integer,IValue> heap) throws MyException {
        this.exeStack = stack;
        this.symbolTable = symTable;
        this.out = out;
        this.originalProgram = program;
        this.fileTable = fileTable;
        this.heap = heap;
        this.id = generateID();
        this.exeStack.push(program);
    }

    public ProgramState(MyIStack<IStmt> stack, MyIDictionary<String, IValue> symTable, MyIList<IValue> out, IStmt program, MyIDictionary<StringValue,BufferedReader> fileTable, MyIHeap<Integer,IValue> heap, int id) throws MyException {
        this.exeStack = stack;
        this.symbolTable = symTable;
        this.out = out;
        this.originalProgram = program;
        this.fileTable = fileTable;
        this.heap = heap;
        this.id = id;
        this.exeStack.push(program);
    }

    public MyIStack<IStmt> getExeStack() { return exeStack; }
    public MyIDictionary<String, IValue> getSymTable() { return symbolTable; }
    public MyIList<IValue> getOut() { return out; }
    public IStmt getOriginalProgram() { return originalProgram; }
    public MyIDictionary<StringValue, BufferedReader> getFileTable() { return fileTable; }
    public MyIHeap<Integer, IValue> getHeap() { return heap; }
    public int getId() { return id; }

    @Override
    public String toString() {
        return "Thread ID: " + id + "\n" +
                "Execution Stack:\n" + exeStack.toString() + "\n" +
                "Symbol Table:\n" + symbolTable.toString() + "\n" +
                "Output:\n" + out.toString() + "\n" +
                "File Table:\n" + fileTable.toString() + "\n" +
                "Heap:\n" + heap.toString() + "\n";
    }

    public boolean isNotCompleted(){
        return !exeStack.isEmpty();
    }

    public ProgramState oneStep() throws MyException {
        if (exeStack.isEmpty()) {
            throw new MyException("ProgramState: stack is empty");
        }

        IStmt currentStmt = exeStack.pop();
        return currentStmt.execute(this);
    }

}
