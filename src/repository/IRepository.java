package repository;

import model.ProgramState;
import exceptions.MyException;

import java.util.List;

public interface IRepository {
    public List<ProgramState> getPrgList();
    public void setPrgList(List<ProgramState> programStates);
    public String toString();
    public void logPrgStateExec(ProgramState state) throws MyException;
}
