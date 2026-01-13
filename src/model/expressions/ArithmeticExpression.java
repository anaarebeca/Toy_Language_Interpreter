package model.expressions;

import exceptions.MyException;
import model.adt.MyIHeap;
import model.types.IType;
import model.values.IValue;
import model.values.IntValue;
import model.types.IntType;
import model.adt.MyIDictionary;
import exceptions.ExpressionException;

public class ArithmeticExpression implements IExpression {

    private final IExpression e1, e2;
    private final char operator;

    public ArithmeticExpression(char op, IExpression e1, IExpression e2) {
        this.operator = op;
        this.e1 = e1;
        this.e2 = e2;
    }

    @Override
    public IValue eval(MyIDictionary<String, IValue> symbolTable, MyIHeap<Integer, IValue> heap) throws MyException {
        IValue v1 = e1.eval(symbolTable, heap);
        IValue v2 = e2.eval(symbolTable, heap);

        if(!(v1.getType() instanceof IntType)) {
            throw new ExpressionException("ArithmeticExpression: First argument is not integer");
        }
        if(!(v2.getType() instanceof IntType)) {
            throw new ExpressionException("ArithmeticExpression: Second argument is not integer");
        }

        int n1 = ((IntValue)v1).getValue();
        int n2 = ((IntValue)v2).getValue();

        switch (operator) {
            case '+':
                return new IntValue(n1 + n2);
                case '-':
                    return new IntValue(n1 - n2);
                    case '*':
                        return new IntValue(n1 * n2);
                        case '/':
                            if(n2==0){
                                throw new ExpressionException("ArithmeticExpression: Division by zero");
                            }
                            return new IntValue(n1 / n2);
                            default:
                                throw new ExpressionException("ArithmeticExpression: Invalid operator");
        }
    }

    @Override
    public IExpression deepCopy() {
        return new ArithmeticExpression(operator, e1.deepCopy(), e2.deepCopy());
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
            throw new ExpressionException("ArithmeticExpression: First argument is not integer");
        }
        if (!typ2.equals(new IntType())) {
            throw new ExpressionException("ArithmeticExpression: Second argument is not integer");
        }

        return new IntType();
    }
}
