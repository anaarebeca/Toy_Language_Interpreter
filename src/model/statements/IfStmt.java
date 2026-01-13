package model.statements;

import exceptions.StatementException;
import model.ProgramState;
import model.adt.MyIDictionary;
import model.expressions.IExpression;
import model.types.IType;
import model.values.BoolValue;
import model.types.BoolType;
import exceptions.MyException;
import model.values.IValue;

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
        IValue condValue = condition.eval(state.getSymTable(),state.getHeap());

        if(!(condValue.getType() instanceof BoolType)) {
            throw new StatementException("IfStmt: Condition is not boolean, should be");
        }

        boolean condBool=((BoolValue)condValue).getValue();

        if(condBool){
            state.getExeStack().push(this.thenStmt);
        } else {
            state.getExeStack().push(this.elseStmt);
        }

        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new IfStmt(condition.deepCopy(), thenStmt.deepCopy(), elseStmt.deepCopy());
    }

    @Override
    public String toString(){
        return "if (" + condition.toString() + ") then " + thenStmt.toString() + " else " + elseStmt.toString();
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType typeExp = condition.typecheck(typeEnv);

        if (!typeExp.equals(new BoolType())) {
            throw new StatementException("IfStmt: Condition is not bool, should be");
        }

        this.thenStmt.typecheck(typeEnv.deepCopy());
        this.elseStmt.typecheck(typeEnv.deepCopy());

        return typeEnv;
    }
}
