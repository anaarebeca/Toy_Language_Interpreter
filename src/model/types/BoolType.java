package model.types;

import model.values.BoolValue;
import model.values.IValue;

public class BoolType implements IType {
    private static final BoolValue DEFAULT_BOOL = new BoolValue(false);

    public BoolType() {}

    @Override
    public IValue getDefaultValue() {
        return DEFAULT_BOOL;
    }

    @Override
    public boolean equals(IType other) {
        return (other instanceof BoolType);
    }

    @Override
    public String toString() {
        return "Boolean";
    }

    @Override
    public <T> T accept(ITypeVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
