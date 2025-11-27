package model.values;

import exceptions.VisitorException;
import model.types.IType;
import model.types.IntType;

public class IntValue implements IValue {
    private static final IntType INT_TYPE = new IntType();

    private final int value;

    public IntValue(){
        this.value = 0;
    }

    public IntValue(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    @Override
    public IType getType() {
        return INT_TYPE;
    }

    @Override
    public IValue deepCopy() {
        return new IntValue(this.value);
    }

    @Override
    public String toString() {
        return Integer.toString(this.value);
    }

    @Override
    public boolean equals(Object other) {
        if( other instanceof IntValue ) {
            return this.value == ((IntValue)other).getValue();
        }
        return false;
    }

    @Override
    public <T> T accept(IValueVisitor<T> visitor) throws VisitorException {
        return visitor.visit(this);
    }

}
