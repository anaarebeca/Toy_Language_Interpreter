package model.values;

import exceptions.VisitorException;
import model.types.IType;
import model.types.BoolType;

public class BoolValue implements IValue {
    private static final BoolType BOOL_TYPE = new BoolType();

    private final boolean value;

    public BoolValue() {
        this.value = false;
    }

    public BoolValue(boolean value) {
        this.value = value;
    }

    public boolean getValue() {
        return this.value;
    }

    @Override
    public IType getType() {
        return BOOL_TYPE;
    }

    @Override
    public IValue deepCopy() {
        return new BoolValue(this.value);
    }

    @Override
    public String toString() {
        return Boolean.toString(this.value);
    }

    @Override
    public boolean equals(Object other) {
        if( other instanceof BoolValue ) {
            return this.value == ((BoolValue)other).getValue();
        }
        return false;
    }

    @Override
    public <T> T accept(IValueVisitor<T> visitor) throws VisitorException {
        return visitor.visit(this);
    }
}
