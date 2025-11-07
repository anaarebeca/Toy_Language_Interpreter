package model.Types;

import model.Values.IValue;

public interface IType {

    IValue getDefaultValue();
    boolean equals(IType other);
    String toString();

}
