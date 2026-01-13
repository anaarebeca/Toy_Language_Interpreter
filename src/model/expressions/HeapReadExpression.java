package model.expressions;

import exceptions.ExpressionException;
import exceptions.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.types.IType;
import model.types.RefType;
import model.values.IValue;
import model.values.RefValue;

public class HeapReadExpression implements IExpression {
    private final IExpression expression;

    public HeapReadExpression(IExpression expression) {
        this.expression = expression;
    }

    @Override
    public IValue eval(MyIDictionary<String, IValue> symbolTable, MyIHeap<Integer, IValue> heap) throws MyException {
        IValue evalResult = expression.eval(symbolTable, heap);

        if (!(evalResult instanceof RefValue)) {
            throw new ExpressionException("HeapReadExpression: Expression must evaluate to RefValue, got " + evalResult.getType());
        }

        RefValue refValue = (RefValue) evalResult;
        int address = refValue.getAddr();

        if (address == 0) {
            throw new ExpressionException("HeapReadExpression: Cannot read from null address");
        }

        if (!heap.contains(address)) {
            throw new ExpressionException("HeapReadExpression: Address " + address + " not allocated in heap");
        }

        return heap.get(address);
    }

    @Override
    public IExpression deepCopy() {
        return new HeapReadExpression(expression.deepCopy());
    }

    @Override
    public String toString() {
        return "rH(" + expression.toString() + ")";
    }

    @Override
    public IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType typ = expression.typecheck(typeEnv);

        if (typ instanceof RefType) {
            RefType refType = (RefType) typ;
            return refType.getInner();
        } else {
            throw new ExpressionException("HeapReadExpression: Argument is not a Ref Type");
        }
    }
}