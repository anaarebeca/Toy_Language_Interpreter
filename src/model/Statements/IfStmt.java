package model.Statements;

import exceptions.StatementException;
import model.ProgramState;
import model.Expressions.IExpression;
import model.Values.BoolValue;
import model.Types.BoolType;
import exceptions.MyException;
import model.Values.IValue;

public class IfStmt implements IStmt {

    private final IExpression condition;
    private final IStmt thenStmt;
    private final IStmt elseStmt;

    public IfStmt(IExpression condition, IStmt thenStmt, IStmt elseStmt) {
        this.condition = condition;
        this.thenStmt = thenStmt;
        this.elseStmt = elseStmt;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        IValue condValue = condition.eval(state.getSymTable());

        if(!(condValue.getType() instanceof BoolType))
            throw new StatementException("IfStmt: Condition is not boolean, should be");

        boolean condBool=((BoolValue)condValue).getValue();

        if(condBool){
            state.getExeStack().push(this.thenStmt);
        } else {
            state.getExeStack().push(this.elseStmt);
        }

        return state;
    }

    @Override
    public IStmt deepCopy() {
        return new IfStmt(condition.deepCopy(), thenStmt.deepCopy(), elseStmt.deepCopy());
    }

    @Override
    public String toString(){
        return "if (" + condition.toString() + ") then " + thenStmt.toString() + " else " + elseStmt.toString();
    }

}
