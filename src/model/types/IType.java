package model.types;

import model.values.IValue;

public interface IType {

    IValue getDefaultValue();
    boolean equals(IType other);
    String toString();
    <T> T accept(ITypeVisitor<T> visitor);
}
