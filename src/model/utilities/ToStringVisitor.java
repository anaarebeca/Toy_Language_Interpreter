package model.utilities;

import exceptions.VisitorException;
import model.types.ITypeVisitor;
import model.types.IntType;
import model.types.BoolType;
import model.types.StringType;
import model.types.RefType;

public class ToStringVisitor implements ITypeVisitor<String> {

    @Override
    public String visit(IntType type) {
        return "int";
    }

    @Override
    public String visit(BoolType type) {
        return "bool";
    }

    @Override
    public String visit(StringType type) {
        return "string";
    }

    @Override
    public String visit(RefType type) {
        return "Ref(" + type.getInner().accept(this) + ")";
    }
}