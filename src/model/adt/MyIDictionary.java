package model.adt;

import exceptions.MyException;
import java.util.Map;
import java.util.Set;

public interface MyIDictionary<K,V> {

    public void add(K key, V value); //GfG said to 'silently overwrite'
    public void remove(K key) throws MyException;
    public V getElem(K key) throws MyException;
    public boolean containsKey(K key);
    public Set<K> getKeySet();
    public Map<K,V> getValues();
    public MyIDictionary<K,V> deepCopy() throws MyException;
    public int size();
    public boolean isEmpty();
    public String toString();
}
