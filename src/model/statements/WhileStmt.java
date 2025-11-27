package model.statements;

import exceptions.MyException;
import exceptions.StatementException;
import exceptions.VisitorException;
import model.ProgramState;
import model.expressions.IExpression;
import model.types.BoolType;
import model.values.BoolValue;
import model.values.IValue;

public class WhileStmt implements IStmt {
    private final IExpression condition;
    private final IStmt body;

    public WhileStmt(IExpression condition, IStmt body) {
        this.condition = condition;
        this.body = body;
    }

    public IExpression getCondition() {
        return condition;
    }

    public IStmt getBody() {
        return body;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        IValue condValue = condition.eval(state.getSymTable(), state.getHeap());

        if (!(condValue.getType() instanceof BoolType)) {
            throw new StatementException("WhileStmt: Condition must be boolean, got " + condValue.getType());
        }

        boolean condBool = ((BoolValue) condValue).getValue();

        if (condBool) {
            state.getExeStack().push(new WhileStmt(condition, body));
            state.getExeStack().push(body);
        }

        return state;
    }

    @Override
    public IStmt deepCopy() {
        return new WhileStmt(condition.deepCopy(), body.deepCopy());
    }

    @Override
    public String toString() {
        return "while (" + condition.toString() + ") " + body.toString();
    }

    @Override
    public <T> T accept(IStmtVisitor<T> visitor, ProgramState state) throws VisitorException {
        return visitor.visit(this, state);
    }
}