package model.expressions;

import exceptions.VisitorException;
import model.adt.MyIHeap;
import model.utilities.TypeComparatorVisitor;
import model.values.IValue;
import model.values.BoolValue;
import model.types.BoolType;
import model.adt.MyIDictionary;
import exceptions.MyException;
import exceptions.ExpressionException;

public class LogicalExpression implements IExpression {

    private final IExpression e1, e2;
    private final String operator;

    public LogicalExpression(String op, IExpression e1, IExpression e2) {
        this.operator = op;
        this.e1 = e1;
        this.e2 = e2;
    }

    public IExpression getE1() {
        return e1;
    }

    public IExpression getE2() {
        return e2;
    }

    public String getOperator() {
        return operator;
    }

    @Override
    public IValue eval(MyIDictionary<String, IValue> symbolTable, MyIHeap<Integer, IValue> heap) throws MyException {
        IValue v1 = e1.eval(symbolTable, heap);
        IValue v2 = e2.eval(symbolTable, heap);

        if (!v1.getType().accept(new TypeComparatorVisitor(new BoolType()))) {
            throw new ExpressionException("First argument is not boolean");
        }
        if (!v2.getType().accept(new TypeComparatorVisitor(new BoolType()))) {
            throw new ExpressionException("Second argument is not boolean");
        }

        boolean b1 = ((BoolValue)v1).getValue();
        boolean b2 = ((BoolValue)v2).getValue();

        switch (operator) {
            case "and":
                return new BoolValue(b1 && b2);
                case "or":
                    return new BoolValue(b1 || b2);
                    default:
                        throw new ExpressionException("LogicalExpression: invalid operator");
        }
    }

    @Override
    public IExpression deepCopy() {
        return new LogicalExpression(operator, e1.deepCopy(), e2.deepCopy());
    }

    @Override
    public String toString() {
        return "(" + e1.toString() + " " + operator + " " + e2.toString() + ")";
    }

    @Override
    public <T> T accept(IExpressionVisitor<T> visitor, MyIDictionary<String, IValue> symTable, MyIHeap<Integer, IValue> heap) throws VisitorException {
        return visitor.visit(this, symTable, heap);
    }
}
