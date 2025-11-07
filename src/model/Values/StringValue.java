package model.Values;


import model.Types.IType;
import model.Types.StringType;

public class StringValue implements IValue {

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
        return new StringType();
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
        if(other instanceof StringValue)
            return this.value.equals(((StringValue)other).getValue());
        return false;
    }

}
