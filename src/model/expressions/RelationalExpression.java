package model.expressions;

import exceptions.ExpressionException;
import exceptions.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.types.BoolType;
import model.types.IType;
import model.types.IntType;
import model.values.BoolValue;
import model.values.IValue;
import model.values.IntValue;

public class RelationalExpression implements IExpression {

    private final IExpression e1, e2;
    private final String operator;

    public RelationalExpression(String op, IExpression e1, IExpression e2) {
        this.operator = op;
        this.e1 = e1;
        this.e2 = e2;
    }

    @Override
    public IValue eval(MyIDictionary<String, IValue> symbolTable, MyIHeap<Integer, IValue> heap) throws MyException {
        IValue v1 = e1.eval(symbolTable, heap);
        IValue v2 = e2.eval(symbolTable, heap);

        if (!(v1.getType() instanceof IntType)) {
            throw new ExpressionException("RelationalExpression: First operand is not integer");
        }
        if (!(v2.getType() instanceof IntType)) {
            throw new ExpressionException("RelationalExpression: Second operand is not integer");
        }

        int n1 = ((IntValue) v1).getValue();
        int n2 = ((IntValue) v2).getValue();

        switch (operator) {
            case "<":
                return new BoolValue(n1 < n2);
            case "<=":
                return new BoolValue(n1 <= n2);
            case "==":
                return new BoolValue(n1 == n2);
            case "!=":
                return new BoolValue(n1 != n2);
            case ">":
                return new BoolValue(n1 > n2);
            case ">=":
                return new BoolValue(n1 >= n2);
            default:
                throw new ExpressionException("RelationalExpression: Invalid operator");
        }
    }

    @Override
    public IExpression deepCopy() {
        return new RelationalExpression(operator, e1.deepCopy(), e2.deepCopy());
    }

    @Override
    public String toString() {
        return "(" + e1.toString() + " " + operator + " " + e2.toString() + ")";
    }

    @Override
    public IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType typ1 = e1.typecheck(typeEnv);
        IType typ2 = e2.typecheck(typeEnv);

        if (!typ1.equals(new IntType())) {
            throw new ExpressionException("RelationalExpression: First operand is not integer");
        }
        if (!typ2.equals(new IntType())) {
            throw new ExpressionException("RelationalExpression: Second operand is not integer");
        }

        return new BoolType();
    }
}