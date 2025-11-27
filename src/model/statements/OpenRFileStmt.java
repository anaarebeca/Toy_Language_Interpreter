package model.statements;

import exceptions.MyException;
import exceptions.StatementException;
import exceptions.VisitorException;
import model.expressions.IExpression;
import model.ProgramState;
import model.types.StringType;
import model.utilities.TypeComparatorVisitor;
import model.values.IValue;
import model.values.StringValue;

import java.io.*;

public class OpenRFileStmt implements IStmt{

    private final IExpression expression;

    public OpenRFileStmt(IExpression expression){
        this.expression = expression;
    }

    public IExpression getExpression() {
        return expression;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        IValue evalResult = expression.eval(state.getSymTable(),state.getHeap());

        if (!evalResult.getType().accept(new TypeComparatorVisitor(new StringType()))) {
            throw new StatementException("Expression does not evaluate to string");
        }

        StringValue fileNameValue = (StringValue) evalResult;
        String fileName = fileNameValue.getValue();

        if(state.getFileTable().containsKey(fileNameValue)) {
            throw new StatementException("OpenRFile: file " + fileName + " is already open");
        }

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

    @Override
    public <T> T accept(IStmtVisitor<T> visitor, ProgramState state) throws VisitorException {
        return visitor.visit(this, state);
    }
}
