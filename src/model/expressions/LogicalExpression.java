package model.expressions;

import model.adt.MyIHeap;
import model.values.IValue;
import model.values.BoolValue;
import model.types.BoolType;
import model.adt.MyIDictionary;
import exceptions.MyException;
import exceptions.ExpressionException;
import model.types.IType;

public class LogicalExpression implements IExpression {

    private final IExpression e1, e2;
    private final String operator;

    public LogicalExpression(String op, IExpression e1, IExpression e2) {
        this.operator = op;
        this.e1 = e1;
        this.e2 = e2;
    }

    @Override
    public IValue eval(MyIDictionary<String, IValue> symbolTable, MyIHeap<Integer, IValue> heap) throws MyException {
        IValue v1 = e1.eval(symbolTable, heap);
        IValue v2 = e2.eval(symbolTable, heap);

        if(!(v1.getType() instanceof BoolType)) {
            throw new ExpressionException("LogicalExpression: first argument is not bool");
        }
        if(!(v2.getType() instanceof BoolType)) {
            throw new ExpressionException("LogicalExpression: second argument is not bool");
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
    public IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType typ1 = e1.typecheck(typeEnv);
        IType typ2 = e2.typecheck(typeEnv);

        if (!typ1.equals(new BoolType())) {
            throw new ExpressionException("LogicalExpression: First argument is not bool");
        }
        if (!typ2.equals(new BoolType())) {
            throw new ExpressionException("LogicalExpression: Second argument is not bool");
        }

        return new BoolType();
    }
}
