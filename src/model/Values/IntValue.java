package model.Values;

import model.Types.IType;
import model.Types.IntType;

public class IntValue implements IValue {

    private final int value;

    public IntValue(){
        this.value = 0;
    }

    public IntValue(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    @Override
    public IType getType() {
        return new IntType();
    }

    @Override
    public IValue deepCopy() {
        return new IntValue(this.value);
    }

    @Override
    public String toString() {
        return Integer.toString(this.value);
    }

    @Override
    public boolean equals(Object other) {
        if( other instanceof IntValue ) {
            return this.value == ((IntValue)other).getValue();
        }
        return false;
    }

}
