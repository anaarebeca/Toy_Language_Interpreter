package model.Statements;

import model.ProgramState;
import exceptions.MyException;

public interface IStmt {

    public ProgramState execute(ProgramState state) throws MyException;
    public IStmt deepCopy();
    public String toString();

}
