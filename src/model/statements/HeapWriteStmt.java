package model.statements;

import exceptions.MyException;
import exceptions.StatementException;
import exceptions.VisitorException;
import model.ProgramState;
import model.expressions.IExpression;
import model.types.IType;
import model.types.RefType;
import model.utilities.TypeComparatorVisitor;
import model.values.IValue;
import model.values.RefValue;
import model.adt.MyIDictionary;

public class HeapWriteStmt implements IStmt {
    private final String varName;
    private final IExpression expression;

    public HeapWriteStmt(String varName, IExpression expression) {
        this.varName = varName;
        this.expression = expression;
    }

    public String getVarName() {
        return varName;
    }

    public IExpression getExpression() {
        return expression;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        MyIDictionary<String, IValue> symTable = state.getSymTable();

        if (!symTable.containsKey(varName)) {
            throw new StatementException("HeapWriteStmt: Variable " + varName + " not declared");
        }

        IValue varValue = symTable.getElem(varName);
        if (!(varValue.getType() instanceof RefType)) {
            throw new StatementException("HeapWriteStmt: Variable " + varName + " is not of RefType");
        }

        RefValue refValue = (RefValue) varValue;
        int address = refValue.getAddr();
        IType locationType = refValue.getLocationType();

        if (address == 0) {
            throw new StatementException("HeapWriteStmt: Cannot write to null address");
        }

        if (!state.getHeap().contains(address)) {
            throw new StatementException("HeapWriteStmt: Address " + address + " not allocated in heap");
        }

        IValue exprValue = expression.eval(symTable, state.getHeap());

        if (!locationType.accept(new TypeComparatorVisitor(exprValue.getType()))) {
            throw new StatementException("HeapWriteStmt: Expression type doesn't match location type");
        }

        state.getHeap().update(address, exprValue);

        return state;
    }

    @Override
    public IStmt deepCopy() {
        return new HeapWriteStmt(varName, expression.deepCopy());
    }

    @Override
    public String toString() {
        return "wH(" + varName + ", " + expression.toString() + ")";
    }

    @Override
    public <T> T accept(IStmtVisitor<T> visitor, ProgramState state) throws VisitorException {
        return visitor.visit(this, state);
    }

}