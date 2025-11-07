package model.Types;

import model.Values.IValue;
import model.Values.StringValue;

public class StringType implements IType {

    public StringType()  {}

    @Override
    public IValue getDefaultValue()
    {
        return new StringValue("");
    }

    @Override
    public boolean equals(IType other) {
        return (other instanceof StringType);
    }

    @Override
    public String toString() {
        return "String";
    }

}
