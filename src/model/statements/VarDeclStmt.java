package model.statements;

import exceptions.StatementException;
import exceptions.VisitorException;
import model.ProgramState;
import model.types.IType;
import model.values.IValue;
import exceptions.MyException;

public class VarDeclStmt implements IStmt {

    private final String name;
    private final IType type;

    public VarDeclStmt(String name, IType type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public IType getType() {
        return type;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        if(state.getSymTable().containsKey(name)) {
            throw new StatementException("VarDeclStmt: variable " + name + " already exists");
        }
        IValue defaultValue = type.getDefaultValue();
        state.getSymTable().add(name, defaultValue);
        return state;
    }

    @Override
    public IStmt deepCopy() {
        return new VarDeclStmt(name, type);
    }

    @Override
    public String toString() {
        return type.toString() + " " + name;
    }

    @Override
    public <T> T accept(IStmtVisitor<T> visitor, ProgramState state) throws VisitorException {
        return visitor.visit(this, state);
    }
}
