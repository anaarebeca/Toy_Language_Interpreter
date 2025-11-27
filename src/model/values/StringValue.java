package model.values;


import exceptions.VisitorException;
import model.types.IType;
import model.types.StringType;

public class StringValue implements IValue {
    private static final StringType STRING_TYPE = new StringType();

    private final String value;

    public StringValue() {
        this.value = "";
    }

    public StringValue(String value) {
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public IType getType() {
        return STRING_TYPE;
    }

    @Override
    public IValue deepCopy() {
        return new StringValue(this.value);
    }

    @Override
    public String toString() {
        return this.value;
    }

    @Override
    public boolean equals(Object other) {
        if(other instanceof StringValue) {
            return this.value.equals(((StringValue) other).getValue());
        }
        return false;
    }

    @Override
    public <T> T accept(IValueVisitor<T> visitor) throws VisitorException {
        return visitor.visit(this);
    }
}
