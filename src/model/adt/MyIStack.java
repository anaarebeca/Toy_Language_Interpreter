package model.adt;

import exceptions.MyException;
import java.util.List;

public interface MyIStack<T> {

    public T pop() throws MyException;
    public void push(T elem) throws MyException;
    public boolean isEmpty();
    public int size();
    public List<T> getReversed();
    public MyIStack<T> deepCopy() throws MyException;
    public String toString();
}
