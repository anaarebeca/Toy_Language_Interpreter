package model.Values;

import model.Types.IType;

public interface IValue {

    IType getType();
    boolean equals(Object other);
    String toString();
    IValue deepCopy();

}
