package model.statements;

import exceptions.MyException;
import exceptions.VisitorException;
import model.expressions.IExpression;
import model.ProgramState;
import model.types.StringType;
import model.utilities.TypeComparatorVisitor;
import model.values.IValue;
import model.values.StringValue;

import java.io.BufferedReader;
import java.io.IOException;

public class CloseRFileStmt implements IStmt {

    private final IExpression fileExpression;

    public CloseRFileStmt(IExpression fileExpression)
    {
        this.fileExpression = fileExpression;
    }

    public IExpression getExpression() {
        return fileExpression;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        IValue fileExpressionValue = this.fileExpression.eval(state.getSymTable(),state.getHeap());

        if (!fileExpressionValue.getType().accept(new TypeComparatorVisitor(new StringType()))) {
            throw new MyException("CloseRFile: file expression must evaluate to string");
        }

        StringValue fileNameValue = (StringValue) fileExpressionValue;

        if (!state.getFileTable().containsKey(fileNameValue)) {
            throw new MyException("CloseRFile: File " + fileNameValue.getValue() + " is not open");
        }

        BufferedReader reader = state.getFileTable().getElem(fileNameValue);
        try {
            reader.close();
        } catch (IOException e) {
            throw new MyException("CloseRFile: Error closing file --> " + e.getMessage());
        }

        state.getFileTable().remove(fileNameValue);

        return state;
    }

    @Override
    public IStmt deepCopy() {
        return new CloseRFileStmt(this.fileExpression.deepCopy());
    }

    @Override
    public String toString() {
        return "CloseRFileStmt(" + this.fileExpression.toString() + ")";
    }

    @Override
    public <T> T accept(IStmtVisitor<T> visitor, ProgramState state) throws VisitorException {
        return visitor.visit(this, state);
    }
}
