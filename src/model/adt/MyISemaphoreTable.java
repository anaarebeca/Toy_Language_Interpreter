package model.adt;

import exceptions.MyException;
import java.util.HashMap;
import java.util.List;

public interface MyISemaphoreTable {
    int allocate(int value, List<Integer> list);
    void update(int address, int value, List<Integer> list) throws MyException;
    int getValue(int address) throws MyException;
    List<Integer> getList(int address) throws MyException;
    boolean contains(int address);
    void deallocate(int address) throws MyException;
    HashMap<Integer, Pair<Integer, List<Integer>>> getContent();
    void setContent(HashMap<Integer, Pair<Integer, List<Integer>>> newContent);
    int getFreeAddress();
    String toString();
}