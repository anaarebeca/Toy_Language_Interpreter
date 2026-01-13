package controller;

import exceptions.MyException;
import model.ProgramState;
import java.util.List;

public interface IController {
    public List<ProgramState> removeCompletedPrg(List<ProgramState> iPrgList);
    public void oneStepForAllPrg(List<ProgramState> PrgList) throws MyException;
    public void allSteps() throws MyException;
    public void displayState();
    public void setDisplayFlag(boolean flag);
}
