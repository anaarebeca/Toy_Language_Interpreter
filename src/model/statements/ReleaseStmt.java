package model.statements;

import exceptions.MyException;
import exceptions.StatementException;
import model.ProgramState;
import model.adt.*;
import model.types.IType;
import model.types.IntType;
import model.values.IValue;
import model.values.IntValue;

import java.util.ArrayList;
import java.util.List;

public class ReleaseStmt implements IStmt {
    private final String varName;

    public ReleaseStmt(String varName) {
        this.varName = varName;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        // foundIndex = lookup(SymTable, var)
        MyIDictionary<String, IValue> symTable = state.getSymTable();

        // If var is not in SymTable or has not int type then print an error message and terminate the execution
        if (!symTable.containsKey(varName)) {
            throw new StatementException("ReleaseStmt: Variable " + varName + " not declared");
        }

        IValue varValue = symTable.getElem(varName);
        if (!(varValue.getType() instanceof IntType)) {
            throw new StatementException("ReleaseStmt: Variable " + varName + " must be integer type");
        }

        int foundIndex = ((IntValue) varValue).getValue();

        // if foundIndex is not an index in the SemaphoreTable then print an error message and terminate the execution
        MyISemaphoreTable semaphoreTable = state.getSemaphoreTable();
        if (!semaphoreTable.contains(foundIndex)) {
            throw new StatementException("ReleaseStmt: Semaphore index " + foundIndex + " not found");
        }

        // retrieve the entry for that foundIndex, as SemaphoreTable[foundIndex]== (N1,List1)
        int N1 = semaphoreTable.getValue(foundIndex);
        List<Integer> List1 = semaphoreTable.getList(foundIndex);

        int currentThreadId = state.getId();

        // if (the identifier of the current PrgState is in List1) then
        if (List1.contains(currentThreadId)) {
            // remove the identifier of the current PrgState from List1
            List<Integer> newList = new ArrayList<>(List1);
            newList.remove(Integer.valueOf(currentThreadId)); // Remove by value, not index
            semaphoreTable.update(foundIndex, N1, newList);
        } else {
            // do nothing
            // (thread doesn't hold the semaphore, nothing to release)
        }

        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new ReleaseStmt(varName);
    }

    @Override
    public String toString() {
        return "release(" + varName + ")";
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        // Verify if var has the type int
        IType varType = typeEnv.getElem(varName);

        if (!varType.equals(new IntType())) {
            throw new StatementException("ReleaseStmt: Variable " + varName + " must be integer type");
        }

        return typeEnv;
    }
}