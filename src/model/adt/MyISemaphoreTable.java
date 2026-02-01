package model.adt;

import exceptions.MyException;
import java.util.HashMap;
import java.util.List;

public interface MyISemaphoreTable {
    // Allocate a new semaphore and return its address
    int allocate(int value, List<Integer> list);

    // Update an existing semaphore
    void update(int address, int value, List<Integer> list) throws MyException;

    // Get the integer value (N1) of a semaphore
    int getValue(int address) throws MyException;

    // Get the list of integers of a semaphore
    List<Integer> getList(int address) throws MyException;

    // Check if address exists
    boolean contains(int address);

    // Remove a semaphore
    void deallocate(int address) throws MyException;

    // Get the entire content
    HashMap<Integer, Pair<Integer, List<Integer>>> getContent();

    // Replace the entire content
    void setContent(HashMap<Integer, Pair<Integer, List<Integer>>> newContent);

    // Get the next free address
    int getFreeAddress();

    // String representation
    String toString();
}