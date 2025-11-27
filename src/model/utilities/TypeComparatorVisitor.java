package model.utilities;

import model.types.IType;
import model.types.*;

public class TypeComparatorVisitor implements ITypeVisitor<Boolean> {
    private final IType otherType;

    public TypeComparatorVisitor(IType otherType) {
        this.otherType = otherType;
    }

    @Override
    public Boolean visit(IntType type) {
        return otherType instanceof IntType;
    }

    @Override
    public Boolean visit(BoolType type) {
        return otherType instanceof BoolType;
    }

    @Override
    public Boolean visit(StringType type) {
        return otherType instanceof StringType;
    }

    @Override
    public Boolean visit(RefType type) {
        if (otherType instanceof RefType) {
            RefType otherRef = (RefType) otherType;
            return type.getInner().accept(new TypeComparatorVisitor(otherRef.getInner()));
        }
        return false;
    }
}