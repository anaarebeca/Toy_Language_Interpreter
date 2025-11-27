package model.expressions;

import exceptions.MyException;
import model.adt.MyIDictionary;
import model.values.IValue;

public interface IExpression {

    public IValue eval(MyIDictionary<String,IValue> symbolTable) throws MyException;
    public IExpression deepCopy();

}
