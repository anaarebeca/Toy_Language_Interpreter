package model.statements;

import exceptions.MyException;
import exceptions.StatementException;
import model.ProgramState;
import model.adt.*;
import model.expressions.IExpression;
import model.types.IType;
import model.types.IntType;
import model.values.IValue;
import model.values.IntValue;

import java.util.ArrayList;
import java.util.List;

public class CreateSemaphoreStmt implements IStmt {
    private final String varName;
    private final IExpression expression;

    public CreateSemaphoreStmt(String varName, IExpression expression) {
        this.varName = varName;
        this.expression = expression;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        IValue expValue = expression.eval(state.getSymTable(), state.getHeap());

        if (!(expValue instanceof IntValue)) {
            throw new StatementException("CreateSemaphoreStmt: Expression must evaluate to integer, got " + expValue.getType());
        }

        int number1 = ((IntValue) expValue).getValue();

        MyISemaphoreTable semaphoreTable = state.getSemaphoreTable();
        int newFreeLocation = semaphoreTable.allocate(number1, new ArrayList<>());

        if (state.getSymTable().containsKey(varName)) {
            IValue varValue = state.getSymTable().getElem(varName);
            if (!(varValue.getType() instanceof IntType)) {
                throw new StatementException("CreateSemaphoreStmt: Variable " + varName + " must be integer type");
            }

            state.getSymTable().add(varName, new IntValue(newFreeLocation));
        } else {
            throw new StatementException("CreateSemaphoreStmt: Variable " + varName + " not declared");
        }

        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new CreateSemaphoreStmt(varName, expression.deepCopy());
    }

    @Override
    public String toString() {
        return "createSemaphore(" + varName + ", " + expression.toString() + ")";
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType varType = typeEnv.getElem(varName);
        IType expType = expression.typecheck(typeEnv);

        if (!varType.equals(new IntType())) {
            throw new StatementException("CreateSemaphoreStmt: Variable " + varName + " must be integer type");
        }

        if (!expType.equals(new IntType())) {
            throw new StatementException("CreateSemaphoreStmt: Expression must be integer type");
        }

        return typeEnv;
    }
}