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

public class NewStmt implements IStmt {
    private final String varName;
    private final IExpression expression;

    public NewStmt(String varName, IExpression expression) {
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
            throw new StatementException("NewStmt: Variable " + varName + " not declared");
        }

        IValue varValue = symTable.getElem(varName);
        if (!(varValue.getType() instanceof RefType)) {
            throw new StatementException("NewStmt: Variable " + varName + " is not of RefType");
        }

        RefType varRefType = (RefType) varValue.getType();
        IType locationType = varRefType.getInner();

        IValue exprValue = expression.eval(symTable, state.getHeap());

        if (!locationType.accept(new TypeComparatorVisitor(exprValue.getType()))) {
            throw new StatementException("NewStmt: Expression type doesn't match location type");
        }

        int address = state.getHeap().allocate(exprValue);
        RefValue newRefValue = new RefValue(address, locationType);
        symTable.add(varName, newRefValue);

        return state;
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
    public <T> T accept(IStmtVisitor<T> visitor, ProgramState state) throws VisitorException {
        return visitor.visit(this, state);
    }
}