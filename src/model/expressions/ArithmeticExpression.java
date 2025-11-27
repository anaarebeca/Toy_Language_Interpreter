package model.expressions;

import exceptions.MyException;
import exceptions.VisitorException;
import model.adt.MyIHeap;
import model.utilities.TypeComparatorVisitor;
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

    public IExpression getE1() {
        return e1;
    }

    public IExpression getE2() {
        return e2;
    }

    public char getOperator() {
        return operator;
    }

    @Override
    public IValue eval(MyIDictionary<String, IValue> symbolTable, MyIHeap<Integer, IValue> heap) throws MyException {
        IValue v1 = e1.eval(symbolTable, heap);
        IValue v2 = e2.eval(symbolTable, heap);

        if (!v1.getType().accept(new TypeComparatorVisitor(new IntType()))) {
            throw new ExpressionException("First argument is not integer");
        }
        if (!v2.getType().accept(new TypeComparatorVisitor(new IntType()))) {
            throw new ExpressionException("Second argument is not integer");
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
    public <T> T accept(IExpressionVisitor<T> visitor, MyIDictionary<String, IValue> symTable, MyIHeap<Integer, IValue> heap) throws VisitorException {
        return visitor.visit(this, symTable, heap);
    }
}
