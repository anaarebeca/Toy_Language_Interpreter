package model.Expressions;

import model.Values.IValue;
import model.ADT.MyIDictionary;
import exceptions.ExpressionException;

public class ValueExpression implements IExpression{

    private final IValue value;

    public ValueExpression(IValue value){
        this.value = value;
    }

    @Override
    public IValue eval(MyIDictionary<String,IValue> symbolTable) throws ExpressionException {
        return value;
    }

    @Override
    public IExpression deepCopy() {
        return new ValueExpression(value.deepCopy());
    }

    @Override
    public String toString(){
        return value.toString();
    }

}
