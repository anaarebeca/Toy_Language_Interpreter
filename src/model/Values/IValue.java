package model.Values;

import model.Types.IType;

public interface IValue {

    public IType getType();
    public boolean equals(Object other);
    public String toString();
    public IValue deepCopy();

}
