package model.expressions;

import exceptions.VisitorException;
import model.adt.MyIHeap;
import model.values.IValue;
import model.adt.MyIDictionary;
import exceptions.MyException;
import exceptions.ExpressionException;

public class VariableExpression implements IExpression {

    private final String id;

    public VariableExpression(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Override
    public IValue eval(MyIDictionary<String,IValue> symbolTable, MyIHeap<Integer, IValue> heap) throws MyException {
        if(!symbolTable.containsKey(id)) {
            throw new ExpressionException("Variable " + id + " does not exist");
        }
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

    @Override
    public <T> T accept(IExpressionVisitor<T> visitor, MyIDictionary<String, IValue> symTable, MyIHeap<Integer, IValue> heap) throws VisitorException {
        return visitor.visit(this, symTable, heap);
    }
}
