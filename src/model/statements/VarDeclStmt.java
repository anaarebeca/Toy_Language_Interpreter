package model.statements;

import exceptions.StatementException;
import model.ProgramState;
import model.adt.MyIDictionary;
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

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        if(state.getSymTable().containsKey(name)) {
            throw new StatementException("VarDeclStmt: variable " + name + " already exists");
        }
        IValue defaultValue = type.getDefaultValue();
        state.getSymTable().add(name, defaultValue);
        return null;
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
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        if (typeEnv.containsKey(name)) {
            throw new StatementException("VarDeclStmt: variable " + name + " already exists");
        }

        typeEnv.add(name, type);

        return typeEnv;
    }
}
