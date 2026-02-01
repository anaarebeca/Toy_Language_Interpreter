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
        // Evaluate the expression exp1 using SymTable1 and Heap1
        IValue expValue = expression.eval(state.getSymTable(), state.getHeap());

        // If number1 is not an integer then print an error and stop the execution
        if (!(expValue instanceof IntValue)) {
            throw new StatementException("CreateSemaphoreStmt: Expression must evaluate to integer, got " + expValue.getType());
        }

        int number1 = ((IntValue) expValue).getValue();

        // Create new semaphore: {newfreelocation -> {number1, empty list}}
        MyISemaphoreTable semaphoreTable = state.getSemaphoreTable();
        int newFreeLocation = semaphoreTable.allocate(number1, new ArrayList<>());

        // If var exists in SymTable1 and has the type int then
        // SymTable2 = update(SymTable1, var, newfreelocation)
        if (state.getSymTable().containsKey(varName)) {
            IValue varValue = state.getSymTable().getElem(varName);
            if (!(varValue.getType() instanceof IntType)) {
                throw new StatementException("CreateSemaphoreStmt: Variable " + varName + " must be integer type");
            }

            // Update the variable with the semaphore address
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
        // Verify if both var and exp1 have the type int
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