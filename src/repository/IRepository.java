package repository;

import model.ProgramState;
import exceptions.MyException;

public interface IRepository {
    public ProgramState getCrtPrg() throws MyException;
    public void setCrtPrg(ProgramState program);
    public String toString();
    public void logPrgStateExec() throws MyException;
}
