package model.statements;

import exceptions.VisitorException;
import model.ProgramState;
import exceptions.MyException;
import model.expressions.IExpression;

public interface IStmt {

    ProgramState execute(ProgramState state) throws MyException;
    IStmt deepCopy();
    String toString();
    <T> T accept(IStmtVisitor<T> visitor, ProgramState state) throws VisitorException;
}
