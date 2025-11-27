package model.values;

import exceptions.VisitorException;

public interface IValueVisitor<T> {
    T visit(IntValue value) throws VisitorException;
    T visit(BoolValue value) throws VisitorException;
    T visit(StringValue value) throws VisitorException;
    T visit(RefValue value) throws VisitorException;
}