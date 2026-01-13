package model.statements;

import model.ProgramState;
import exceptions.MyException;
import model.adt.MyIDictionary;
import model.expressions.IExpression;
import model.types.IType;
import model.values.IValue;


public class PrintStmt implements IStmt {

    private final IExpression expression;

    public PrintStmt(IExpression expression) {
        this.expression = expression;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        IValue value = expression.eval(state.getSymTable(),state.getHeap());
        state.getOut().add(value);
        return null;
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
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        this.expression.typecheck(typeEnv);
        return typeEnv;
    }
}
