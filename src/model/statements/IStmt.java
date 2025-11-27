package model.statements;

import model.ProgramState;
import exceptions.MyException;

public interface IStmt {

    ProgramState execute(ProgramState state) throws MyException;
    IStmt deepCopy();
    String toString();

}
