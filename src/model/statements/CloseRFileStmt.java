package model.statements;

import exceptions.MyException;
import model.expressions.IExpression;
import model.ProgramState;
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

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        IValue fileExpressionValue = this.fileExpression.eval(state.getSymTable(),state.getHeap());

        if(!(fileExpressionValue instanceof IValue)) {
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
}
