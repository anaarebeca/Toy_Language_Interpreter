package model.types;

import exceptions.MyException;

public interface ITypeVisitor<T> {
    T visit(IntType type);
    T visit(BoolType type);
    T visit(StringType type);
    T visit(RefType type);
}