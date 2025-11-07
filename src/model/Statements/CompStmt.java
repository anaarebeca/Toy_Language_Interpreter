package model.Statements;

import model.ProgramState;
import exceptions.MyException;
import exceptions.StatementException;

public class CompStmt implements IStmt {

    private final IStmt first;
    private final IStmt second;

    public CompStmt(IStmt first, IStmt second) {
        this.first = first;
        this.second = second;
    }

    public IStmt getFirst() {
        return first;
    }

    public IStmt getSecond() {
        return second;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        state.getExeStack().push(this.second);
        state.getExeStack().push(this.first);
        return state;
    }

    @Override
    public IStmt deepCopy(){
        return new CompStmt(this.first.deepCopy(), this.second.deepCopy());
    }

    @Override
    public String toString(){
        return "(" + this.first.toString() + "; " + this.second.toString() + ")";
    }
}
