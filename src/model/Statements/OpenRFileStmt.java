package model.Statements;

import exceptions.MyException;
import exceptions.StatementException;
import model.Expressions.IExpression;
import model.ProgramState;
import model.Values.IValue;
import model.Values.StringValue;

import java.io.*;

public class OpenRFileStmt implements IStmt{

    private final IExpression expression;

    public OpenRFileStmt(IExpression expression){
        this.expression = expression;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        IValue evalResult = expression.eval(state.getSymTable());

        if(!(evalResult instanceof StringValue))
            throw new StatementException("OpenRFileStmt: expression does not evaluate to string");

        StringValue fileNameValue = (StringValue) evalResult;
        String fileName = fileNameValue.getValue();

        if(state.getFileTable().containsKey(fileNameValue))
            throw new StatementException("OpenRFile: file " + fileName + " is already open");

        try{
            BufferedReader fileDescriptor = new BufferedReader(new FileReader(fileName));
            state.getFileTable().add(fileNameValue, fileDescriptor);
        } catch (IOException e) {
            throw new StatementException("OpenRFileStmt: Can't open file " + fileName + " --> " + e.getMessage(), e);
        }

        return state;
    }

    @Override
    public IStmt deepCopy() {
        return new OpenRFileStmt(this.expression.deepCopy());
    }

    @Override
    public String toString() {
        return "openRFile(" + expression.toString() + ")";
    }
}
