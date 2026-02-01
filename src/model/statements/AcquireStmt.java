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
        // foundIndex = lookup(SymTable, var)
        MyIDictionary<String, IValue> symTable = state.getSymTable();

        // If var is not in SymTable or has not the type int then print an error message and terminate the execution
        if (!symTable.containsKey(varName)) {
            throw new StatementException("AcquireStmt: Variable " + varName + " not declared");
        }

        IValue varValue = symTable.getElem(varName);
        if (!(varValue.getType() instanceof IntType)) {
            throw new StatementException("AcquireStmt: Variable " + varName + " must be integer type");
        }

        int foundIndex = ((IntValue) varValue).getValue();

        // if foundIndex is not an index in the SemaphoreTable then print an error message and terminate the execution
        MyISemaphoreTable semaphoreTable = state.getSemaphoreTable();
        if (!semaphoreTable.contains(foundIndex)) {
            throw new StatementException("AcquireStmt: Semaphore index " + foundIndex + " not found");
        }

        // retrieve the entry for that foundIndex, as SemaphoreTable[foundIndex]== (N1,List1)
        int N1 = semaphoreTable.getValue(foundIndex);
        List<Integer> List1 = semaphoreTable.getList(foundIndex);

        // compute the length of that list List1 as NL=length(List1)
        int NL = List1.size();

        int currentThreadId = state.getId();

        // if (N1>NL) then
        if (N1 > NL) {
            // if (the identifier of the current PrgState is in List1) then
            if (List1.contains(currentThreadId)) {
                // do nothing
                // (thread already in the list, just continue)
            } else {
                // add the id of the current PrgState to List1
                List<Integer> newList = new ArrayList<>(List1);
                newList.add(currentThreadId);
                semaphoreTable.update(foundIndex, N1, newList);
            }
        } else {
            // else - push back acquire(var) on the ExeStack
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
        // Verify if var has the type int
        IType varType = typeEnv.getElem(varName);

        if (!varType.equals(new IntType())) {
            throw new StatementException("AcquireStmt: Variable " + varName + " must be integer type");
        }

        return typeEnv;
    }
}