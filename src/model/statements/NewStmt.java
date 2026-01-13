package model.statements;

import exceptions.MyException;
import exceptions.StatementException;
import model.ProgramState;
import model.expressions.IExpression;
import model.types.IType;
import model.types.RefType;
import model.values.IValue;
import model.values.RefValue;
import model.adt.MyIDictionary;

public class NewStmt implements IStmt {
    private final String varName;
    private final IExpression expression;

    public NewStmt(String varName, IExpression expression) {
        this.varName = varName;
        this.expression = expression;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        MyIDictionary<String, IValue> symTable = state.getSymTable();

        if (!symTable.containsKey(varName)) {
            throw new StatementException("NewStmt: Variable " + varName + " not declared");
        }

        IValue varValue = symTable.getElem(varName);
        if (!(varValue.getType() instanceof RefType)) {
            throw new StatementException("NewStmt: Variable " + varName + " is not of RefType");
        }

        RefType varRefType = (RefType) varValue.getType();
        IType locationType = varRefType.getInner();

        IValue exprValue = expression.eval(symTable, state.getHeap());
        if (!exprValue.getType().equals(locationType)) {
            throw new StatementException("NewStmt: Expression type " + exprValue.getType() + " doesn't match location type " + locationType);
        }

        int address = state.getHeap().allocate(exprValue);
        RefValue newRefValue = new RefValue(address, locationType);
        symTable.add(varName, newRefValue);

        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new NewStmt(varName, expression.deepCopy());
    }

    @Override
    public String toString() {
        return "new(" + varName + ", " + expression.toString() + ")";
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType typeVar = typeEnv.getElem(this.varName);
        IType typeExp = this.expression.typecheck(typeEnv);

        if (!typeVar.equals(new RefType(typeExp))) {
            throw new StatementException("NEW stmt: type mismatch");
        }

        return typeEnv;
    }
}