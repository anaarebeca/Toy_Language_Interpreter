package model.types;

import model.values.IValue;
import model.values.IntValue;

public class IntType implements IType {
    private static final IntValue DEFAULT_INT = new IntValue(0);

    public IntType() {}

    @Override
    public IValue getDefaultValue() {
        return DEFAULT_INT;
    }

    @Override
    public boolean equals(IType other) {
        return (other instanceof IntType);
    }

    @Override
    public String toString() {
        return "Integer";
    }

    @Override
    public <T> T accept(ITypeVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
