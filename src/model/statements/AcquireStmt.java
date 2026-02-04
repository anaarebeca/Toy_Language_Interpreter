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

public class AcquireStmt implements IStmt {
    private final String varName;

    public AcquireStmt(String varName) {
        this.varName = varName;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        MyIDictionary<String, IValue> symTable = state.getSymTable();

        if (!symTable.containsKey(varName)) {
            throw new StatementException("AcquireStmt: Variable " + varName + " not declared");
        }

        IValue varValue = symTable.getElem(varName);
        if (!(varValue.getType() instanceof IntType)) {
            throw new StatementException("AcquireStmt: Variable " + varName + " must be integer type");
        }

        int foundIndex = ((IntValue) varValue).getValue();

        MyISemaphoreTable semaphoreTable = state.getSemaphoreTable();
        if (!semaphoreTable.contains(foundIndex)) {
            throw new StatementException("AcquireStmt: Semaphore index " + foundIndex + " not found");
        }

        int N1 = semaphoreTable.getValue(foundIndex);
        List<Integer> List1 = semaphoreTable.getList(foundIndex);
        int NL = List1.size();
        int currentThreadId = state.getId();

        if (N1 > NL) {
            if (List1.contains(currentThreadId)) {
            } else {
                List<Integer> newList = new ArrayList<>(List1);
                newList.add(currentThreadId);
                semaphoreTable.update(foundIndex, N1, newList);
            }
        } else {
            state.getExeStack().push(this);
        }

        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new AcquireStmt(varName);
    }

    @Override
    public String toString() {
        return "acquire(" + varName + ")";
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType varType = typeEnv.getElem(varName);

        if (!varType.equals(new IntType())) {
            throw new StatementException("AcquireStmt: Variable " + varName + " must be integer type");
        }

        return typeEnv;
    }
}