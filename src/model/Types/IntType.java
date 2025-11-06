package model.Types;

import model.Values.IValue;
import model.Values.IntValue;

public class IntType implements IType {

    public IntType() {}

    @Override
    public IValue getDefaultValue() {
        return new IntValue(0);
    }

    @Override
    public boolean equals(IType other) {
        return (other instanceof IntType);
    }

    @Override
    public String toString() {
        return "Integer";
    }
}
