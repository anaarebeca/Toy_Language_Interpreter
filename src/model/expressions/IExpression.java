package model.expressions;

import exceptions.MyException;
import model.values.IValue;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;

public interface IExpression {
    public IValue eval(MyIDictionary<String, IValue> symbolTable, MyIHeap<Integer, IValue> heap) throws MyException;
    public IExpression deepCopy();
    <T> T accept(IExpressionVisitor<T> visitor, MyIDictionary<String, IValue> symTable, MyIHeap<Integer, IValue> heap) throws MyException;
}