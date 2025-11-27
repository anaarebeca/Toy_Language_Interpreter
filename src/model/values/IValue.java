package model.values;

import exceptions.MyException;
import model.types.IType;

public interface IValue {

    IType getType();
    boolean equals(Object other);
    String toString();
    IValue deepCopy();
    <T> T accept(IValueVisitor<T> visitor) throws MyException;
}
