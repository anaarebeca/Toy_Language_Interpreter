package model.expressions;

import exceptions.VisitorException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.values.IValue;

public interface IExpressionVisitor<T> {
    T visit(ArithmeticExpression expr, MyIDictionary<String, IValue> symTable, MyIHeap<Integer, IValue> heap) throws VisitorException;
    T visit(LogicalExpression expr, MyIDictionary<String, IValue> symTable, MyIHeap<Integer, IValue> heap) throws VisitorException;
    T visit(RelationalExpression expr, MyIDictionary<String, IValue> symTable, MyIHeap<Integer, IValue> heap) throws VisitorException;
    T visit(ValueExpression expr, MyIDictionary<String, IValue> symTable, MyIHeap<Integer, IValue> heap) throws VisitorException;
    T visit(VariableExpression expr, MyIDictionary<String, IValue> symTable, MyIHeap<Integer, IValue> heap) throws VisitorException;
    T visit(HeapReadExpression expr, MyIDictionary<String, IValue> symTable, MyIHeap<Integer, IValue> heap) throws VisitorException;
}