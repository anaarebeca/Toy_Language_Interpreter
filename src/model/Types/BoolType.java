package model.Types;

import model.Values.BoolValue;
import model.Values.IValue;

public class BoolType implements IType {

    public BoolType() {}

    @Override
    public IValue getDefaultValue() {
        return new BoolValue(false);
    }

    @Override
    public boolean equals(IType other) {
        return (other instanceof BoolType);
    }

    @Override
    public String toString() {
        return "Boolean";
    }
}
