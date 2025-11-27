package model.adt;

import exceptions.ListException;
import java.util.ArrayList;
import java.util.List;
import model.expressions.IExpression;
import model.values.IValue;
import model.statements.IStmt;

public class MyList<T> implements MyIList<T> {

    private final List<T> list;

    public MyList() {
        this.list = new ArrayList<>();
    }

    @Override
    public void add(T elem) {
        list.add(elem);
    }

    @Override
    public T getElem(int index) throws ListException {
        if( index < 0 || index >= list.size()) {
            throw new ListException("Index out of bounds.");
        }
        return list.get(index);
    }

    @Override
    public int size() {
        return list.size();
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public List<T> getAll() {
        return new  ArrayList<>(list);
    }

    @Override
    public void clear() {
        list.clear();
    }

    @Override
    public MyIList<T> deepCopy() throws ListException {
        MyList<T> copy = new MyList<>();
        for (T item : this.list) {
            if (item instanceof IStmt) {
                IStmt stmtCopy = ((IStmt) item).deepCopy();
                copy.add((T) stmtCopy);
            }
            else if (item instanceof IExpression) {
                IExpression exprCopy = ((IExpression) item).deepCopy();
                copy.add((T) exprCopy);
            }
            else if (item instanceof IValue) {
                IValue valCopy = ((IValue) item).deepCopy();
                copy.add((T) valCopy);
            }
            else {
                copy.add(item);
            }
        }
        return copy;
    }

    @Override
    public String toString() {
        StringBuilder elemsInString = new StringBuilder();
        elemsInString.append("[");
        for (int i = 0; i < this.list.size(); i++) {
            elemsInString.append(this.list.get(i).toString());
            if (i < this.list.size() - 1) {
                elemsInString.append(", ");
            }
        }
        elemsInString.append("]");
        return elemsInString.toString();
    }

}
