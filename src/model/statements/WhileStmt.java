package model.statements;

import exceptions.MyException;
import exceptions.StatementException;
import model.ProgramState;
import model.adt.MyIDictionary;
import model.expressions.IExpression;
import model.types.BoolType;
import model.types.IType;
import model.values.BoolValue;
import model.values.IValue;

public class WhileStmt implements IStmt {
    private final IExpression condition;
    private final IStmt body;

    public WhileStmt(IExpression condition, IStmt body) {
        this.condition = condition;
        this.body = body;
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

        return null;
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
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType typeExp = condition.typecheck(typeEnv);

        if (!typeExp.equals(new BoolType())) {
            throw new StatementException("WhileStmt: Condition must be boolean");
        }

        body.typecheck(typeEnv.deepCopy());

        return typeEnv;
    }
}