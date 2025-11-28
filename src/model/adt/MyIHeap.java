package model.adt;
//TODO: reuse addresses, deep copy locally, instanceof check to add for ref types
import exceptions.MyException;
import java.util.HashMap;

public interface MyIHeap<K, V> {
    public K allocate(V value);
    public V get(K address) throws MyException;
    public void put(K address, V value) throws MyException;
    public void deallocate(K address) throws MyException;
    public boolean contains(K address);
    public HashMap<K, V> getContent();
    public void setContent(HashMap<K, V> newContent);
    public K getFreeAddress();
    public void update(K address, V value) throws MyException;
    public String toString();
}