package model.types;

import model.values.IValue;
import model.values.StringValue;

public class StringType implements IType {
    private static final StringValue DEFAULT_STRING = new StringValue("");

    public StringType()  {}

    @Override
    public IValue getDefaultValue() {
        return DEFAULT_STRING;
    }

    @Override
    public boolean equals(IType other) {
        return (other instanceof StringType);
    }

    @Override
    public String toString() {
        return "String";
    }

    @Override
    public <T> T accept(ITypeVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
