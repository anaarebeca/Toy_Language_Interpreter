package model.Values;

import model.Types.IType;
import model.Types.BoolType;

public class BoolValue implements IValue {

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
        return new BoolType();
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

}
