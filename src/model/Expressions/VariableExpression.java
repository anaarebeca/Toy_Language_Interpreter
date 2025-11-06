package model.Expressions;

import model.Values.IValue;
import model.ADT.MyIDictionary;
import exceptions.MyException;
import exceptions.ExpressionException;

public class VariableExpression implements IExpression {

    private final String id;

    public VariableExpression(String id) {
        this.id = id;
    }

    @Override
    public IValue eval(MyIDictionary<String,IValue> symbolTable) throws MyException {
        if(!symbolTable.containsKey(id))
            throw new ExpressionException("Variable " + id + " does not exist");
        return symbolTable.getElem(id);
    }

    @Override
    public IExpression deepCopy() {
        return new VariableExpression(this.id);
    }

    @Override
    public String toString()
    {
        return this.id;
    }

}
