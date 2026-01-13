package model.expressions;

import exceptions.MyException;
import model.types.IType;
import model.values.IValue;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;

public interface IExpression {
    public IValue eval(MyIDictionary<String, IValue> symbolTable, MyIHeap<Integer, IValue> heap) throws MyException;
    public IExpression deepCopy();
    public IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException;
}