package model.utilities;

import exceptions.VisitorException;
import model.values.IValueVisitor;
import model.values.IntValue;
import model.values.BoolValue;
import model.values.StringValue;
import model.values.RefValue;

public class ValueFormatterVisitor implements IValueVisitor<String> {

    @Override
    public String visit(IntValue value) throws VisitorException {
        return String.valueOf(value.getValue());
    }

    @Override
    public String visit(BoolValue value) throws VisitorException {
        return String.valueOf(value.getValue());
    }

    @Override
    public String visit(StringValue value) throws VisitorException {
        return "\"" + value.getValue() + "\"";
    }

    @Override
    public String visit(RefValue value) throws VisitorException {
        return "ref(" + value.getAddr() + ", " + value.getLocationType() + ")";
    }
}