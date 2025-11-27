package model.expressions;

import exceptions.VisitorException;
import model.adt.MyIHeap;
import model.values.IValue;
import model.adt.MyIDictionary;
import exceptions.ExpressionException;

public class ValueExpression implements IExpression{

    private final IValue value;

    public ValueExpression(IValue value){
        this.value = value;
    }

    public IValue getValue(){
        return value;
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
    public <T> T accept(IExpressionVisitor<T> visitor, MyIDictionary<String, IValue> symTable, MyIHeap<Integer, IValue> heap) throws VisitorException {
        return visitor.visit(this, symTable, heap);
    }
}
