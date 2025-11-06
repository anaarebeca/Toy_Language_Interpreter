package model.Types;

import model.Values.IValue;

public interface IType {

    public IValue getDefaultValue();
    public boolean equals(IType other);
    public String toString();

}
