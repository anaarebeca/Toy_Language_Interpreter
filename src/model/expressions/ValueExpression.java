package model.expressions;

import model.adt.MyIHeap;
import model.types.IType;
import model.values.IValue;
import model.adt.MyIDictionary;
import exceptions.ExpressionException;

public class ValueExpression implements IExpression{

    private final IValue value;

    public ValueExpression(IValue value){
        this.value = value;
    }

    @Override
    public IValue eval(MyIDictionary<String, IValue> symbolTable, MyIHeap<Integer, IValue> heap) throws ExpressionException {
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

    @Override
    public IType typecheck(MyIDictionary<String, IType> typeEnv) {
        return value.getType();
    }
}
