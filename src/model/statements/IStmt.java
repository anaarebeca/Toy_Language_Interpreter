package model.statements;

import model.ProgramState;
import exceptions.MyException;
import model.adt.MyIDictionary;
import model.types.IType;

public interface IStmt {

    ProgramState execute(ProgramState state) throws MyException;
    IStmt deepCopy();
    String toString();
    MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException;
}
