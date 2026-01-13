package model.adt;

import exceptions.DictionaryException;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import model.types.IType;
import model.values.IValue;
import model.expressions.IExpression;
import model.statements.IStmt;

public class MyDictionary<K, V> implements MyIDictionary<K, V> {

    private final Map<K, V> map;

    public MyDictionary() {
        this.map = new HashMap<>();
    }

    @Override
    public V getElem(K key) throws DictionaryException {
        if(!map.containsKey(key)) {
            throw new DictionaryException("Key doesn't exist, Can't get element");
        }
        return map.get(key);
    }

    @Override
    public void add(K key, V value) {
        map.put(key, value);
    }

    @Override
    public void remove(K key) throws DictionaryException {
        if(!map.containsKey(key)) {
            throw new DictionaryException("Key doesn't exist, Can't remove");
        }
        map.remove(key);
    }

    @Override
    public boolean containsKey(K key){
        return map.containsKey(key);
    }

    @Override
    public Set<K> getKeySet() {
        return map.keySet();
    }

    @Override
    public Map<K, V> getValues() {
        return new HashMap<>(map);
    }

    @Override
    public MyIDictionary<K, V> deepCopy() throws DictionaryException {
        MyDictionary<K, V> copy = new MyDictionary<>();
        for (K key : this.map.keySet()) {
            V value = this.map.get(key);

            V copiedValue;
            if (value instanceof IStmt) {
                copiedValue = (V) ((IStmt) value).deepCopy();
            }
            else if (value instanceof IExpression) {
                copiedValue = (V) ((IExpression) value).deepCopy();
            }
            else if (value instanceof IValue) {
                copiedValue = (V) ((IValue) value).deepCopy();
            }

            else if (value instanceof IType) {
                copiedValue = value;
            }
            else {
                copiedValue = value;
            }

            copy.add(key, copiedValue);
        }
        return copy;
    }

    @Override
    public int size() {
        return map.size();
    }

    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("{");
        int i = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            result.append(key.toString());
            result.append(": ").append(value.toString());
            if (i < map.size() - 1) {
                result.append(", ");
            }
            i++;
        }
        result.append("}");
        return result.toString();
    }
}
