package model.ADT;

import exceptions.MyException;
import java.util.List;

public interface MyIList<T> {

    public void add(T item);
    public T getElem(int index) throws MyException;
    public boolean isEmpty();
    public int size();
    public List<T> getAll();
    public void clear(); //resetting the output easy :>
    public MyIList<T> deepCopy() throws MyException;
    public String toString();
}
