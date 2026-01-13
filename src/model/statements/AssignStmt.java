package model.statements;

import exceptions.StatementException;
import model.ProgramState;
import model.adt.MyIDictionary;
import model.expressions.IExpression;
import model.values.IValue;
import model.types.IType;
import exceptions.MyException;

public class AssignStmt implements IStmt {

    private final String id;
    private final IExpression expression;

    public  AssignStmt(String id, IExpression expression) {
        this.id = id;
        this.expression = expression;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        if(!state.getSymTable().containsKey(id)) {
            throw new StatementException("AssignStmt: variable " + id + " doesn't exist");
        }

        IValue value = this.expression.eval(state.getSymTable(),state.getHeap());
        IType varType = state.getSymTable().getElem(id).getType();

        if(!value.getType().equals(varType)) {
            throw new StatementException("AssignStmt: type mismatch " + id);
        }

        state.getSymTable().add(id, value);
        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new AssignStmt(this.id, this.expression.deepCopy());
    }

    @Override
    public String toString() {
        return id + " = " + this.expression.toString();
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType typeVar = typeEnv.getElem(this.id);
        IType typeExp = this.expression.typecheck(typeEnv);

        if (!typeVar.equals(typeExp)) {
            throw new MyException("Assignment: type mismatch ");
        }

        return typeEnv;
    }
}
