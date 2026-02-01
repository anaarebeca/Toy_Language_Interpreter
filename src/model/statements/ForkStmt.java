package model.statements;

import exceptions.MyException;
import model.ProgramState;
import model.adt.*;
import model.types.IType;
import model.values.IValue;
import model.values.StringValue;

import java.io.BufferedReader;

public class ForkStmt implements IStmt {
    private final IStmt statement;

    public ForkStmt(IStmt statement) {
        this.statement = statement;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        MyIDictionary<String, IValue> clonedSymbolTable = state.getSymTable().deepCopy();

        MyIStack<IStmt> newStack = new MyStack<>();

        MyIList<IValue> shrOut = state.getOut();
        MyIDictionary<StringValue, BufferedReader> shrFileTable = state.getFileTable();
        MyIHeap<Integer, IValue> shrHeap = state.getHeap();

        MyISemaphoreTable shrSemaphoreTable = state.getSemaphoreTable();

        return new ProgramState(newStack, clonedSymbolTable, shrOut, this.statement.deepCopy(), shrFileTable, shrHeap, shrSemaphoreTable);
    }

    @Override
    public IStmt deepCopy() {
        return new ForkStmt(this.statement.deepCopy());
    }

    @Override
    public String toString() {
        return "fork(" + this.statement.toString() + ")";
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        this.statement.typecheck(typeEnv.deepCopy());
        return typeEnv;
    }
}
