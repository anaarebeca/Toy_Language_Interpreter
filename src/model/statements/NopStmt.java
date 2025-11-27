package model.statements;

import exceptions.VisitorException;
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

    @Override
    public <T> T accept(IStmtVisitor<T> visitor, ProgramState state) throws VisitorException {
        return visitor.visit(this, state);
    }
}
