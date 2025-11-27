package model.statements;

import exceptions.StatementException;
import exceptions.VisitorException;
import model.ProgramState;
import model.expressions.IExpression;
import model.types.ITypeVisitor;
import model.utilities.TypeComparatorVisitor;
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

    public IExpression getCondition() {
        return condition;
    }

    public IStmt getThenStmt() {
        return thenStmt;
    }

    public  IStmt getElseStmt() {
        return elseStmt;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        IValue condValue = condition.eval(state.getSymTable(),state.getHeap());

        if (!condValue.getType().accept(new TypeComparatorVisitor(new BoolType()))) {
            throw new StatementException("IfStmt: Condition is not boolean");
        }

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

    @Override
    public <T> T accept(IStmtVisitor<T> visitor, ProgramState state) throws VisitorException {
        return visitor.visit(this, state);
    }

}
