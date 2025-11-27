package model.statements;

import model.ProgramState;
import exceptions.MyException;


public class NopStmt implements IStmt {

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        return state;
    }

    @Override
    public IStmt deepCopy() {
        return new NopStmt();
    }

    @Override
    public String toString() {
        return "NopStmt";
    }
}
