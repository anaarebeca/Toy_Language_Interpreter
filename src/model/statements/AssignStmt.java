package model.statements;

import exceptions.StatementException;
import exceptions.VisitorException;
import model.ProgramState;
import model.expressions.IExpression;
import model.utilities.TypeComparatorVisitor;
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

    public String getId() {
        return id;
    }

    public IExpression getExpression() {
        return expression;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        if(!state.getSymTable().containsKey(id)) {
            throw new StatementException("AssignStmt: variable " + id + " doesn't exist");
        }

        IValue value = this.expression.eval(state.getSymTable(),state.getHeap());
        IType varType = state.getSymTable().getElem(id).getType();

        if (!varType.accept(new TypeComparatorVisitor(value.getType()))) {
            throw new StatementException("AssignStmt: type mismatch " + id);
        }

        state.getSymTable().add(id, value);
        return state;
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
    public <T> T accept(IStmtVisitor<T> visitor, ProgramState state) throws VisitorException {
        return visitor.visit(this, state);
    }
}
