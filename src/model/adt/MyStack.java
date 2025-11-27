package model.adt;

import exceptions.StackException;

import java.util.ArrayList;
import java.util.Stack;
import java.util.List;
import java.util.Collections;
import model.statements.IStmt;
import model.expressions.IExpression;
import model.values.IValue;

public class MyStack<T> implements MyIStack<T> {

    private final Stack<T> stack;

    public MyStack() {
        this.stack = new Stack<>();
    }

    @Override
    public T pop() throws StackException {
        if(stack.isEmpty()) {
            throw new StackException("Empty stack, nothing to pop");
        }
        return stack.pop();
    }

    @Override
    public void push(T elem) {
        stack.push(elem);
    }

    @Override
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    @Override
    public int size() {
        return stack.size();
    }

    @Override
    public List<T> getReversed() {
        List<T> list = new ArrayList<>(stack);
        Collections.reverse(list);
        return list;
    }

    @Override
    public MyIStack<T> deepCopy() throws StackException {
        MyStack<T> copy = new MyStack<>();
        List<T> originalOrder = getReversed();
        for (int i = originalOrder.size() - 1; i >= 0; i--) {
            T item = originalOrder.get(i);

            if (item instanceof IStmt) {
                IStmt stmtCopy = ((IStmt) item).deepCopy();
                copy.push((T) stmtCopy);
            }
            else if (item instanceof IExpression) {
                IExpression exprCopy = ((IExpression) item).deepCopy();
                copy.push((T) exprCopy);
            }
            else if (item instanceof IValue) {
                IValue valCopy = ((IValue) item).deepCopy();
                copy.push((T) valCopy);
            }
            else {
                copy.push(item);
            }
        }
        return copy;
    }

    @Override
    public String toString() {
        return "Stack: " + getReversed().toString();
    }
}
