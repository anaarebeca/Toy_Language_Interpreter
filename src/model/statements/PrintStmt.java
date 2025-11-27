package model.statements;

import exceptions.VisitorException;
import model.ProgramState;
import exceptions.MyException;
import model.expressions.IExpression;
import model.values.IValue;


public class PrintStmt implements IStmt {

    private final IExpression expression;

    public PrintStmt(IExpression expression) {
        this.expression = expression;
    }

    public IExpression getExpression() {
        return expression;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        IValue value = expression.eval(state.getSymTable(),state.getHeap());
        state.getOut().add(value);
        return state;
    }

    @Override
    public IStmt deepCopy() {
        return new PrintStmt(expression.deepCopy());
    }

    @Override
    public String toString() {
        return "print(" + expression.toString() + ")";
    }

    @Override
    public <T> T accept(IStmtVisitor<T> visitor, ProgramState state) throws VisitorException {
        return visitor.visit(this, state);
    }
}
