package model.Expressions;

import exceptions.ExpressionException;
import exceptions.MyException;
import model.ADT.MyDictionary;
import model.ADT.MyIDictionary;
import model.Values.IValue;

public interface IExpression {

    public IValue eval(MyIDictionary<String,IValue> symbolTable) throws MyException;
    public IExpression deepCopy();

}
