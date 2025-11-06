package controller;

import exceptions.MyException;

public interface IController {
    public void oneStep() throws MyException;
    public void allSteps() throws MyException;
    public void displayState();
    public void setDisplayFlag(boolean flag);
}
