package model.statements;

import exceptions.MyException;
import exceptions.StatementException;
import exceptions.VisitorException;
import model.expressions.IExpression;
import model.ProgramState;
import model.types.IntType;
import model.utilities.TypeComparatorVisitor;
import model.values.IValue;
import model.values.IntValue;
import model.values.StringValue;

import java.io.BufferedReader;
import java.io.IOException;

public class ReadFileStmt implements IStmt{

    private final IExpression fileExpression;
    private final String variableName;

    public  ReadFileStmt(IExpression fileExpression, String variableName) {
        this.fileExpression = fileExpression;
        this.variableName = variableName;
    }

    public IExpression getExpression() {
        return fileExpression;
    }

    public String getVariableName() {
        return variableName;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        if(!state.getSymTable().containsKey(this.variableName)) {
            throw new MyException("ReadFileStmt: variable " + this.variableName + " not declared");
        }

        IValue variableValue = state.getSymTable().getElem(this.variableName);

        if (!variableValue.getType().accept(new TypeComparatorVisitor(new IntType()))) {
            throw new StatementException("ReadFileStmt: variable is not an integer");
        }

        IValue fileExpressionValue = this.fileExpression.eval(state.getSymTable(),state.getHeap());
        if(!(fileExpressionValue instanceof StringValue)) {
            throw new StatementException("ReadFileStmt: file expression doesn't evaluate to string, should");
        }

        StringValue fileNameValue = (StringValue) fileExpressionValue;

        if(!state.getFileTable().containsKey(fileNameValue)) {
            throw new StatementException("ReadFileStmt: file " + fileNameValue.getValue() + " not open");
        }

        BufferedReader reader = state.getFileTable().getElem(fileNameValue);
        try{
            String line = reader.readLine();
            int readValue;

            if(line == null) {
                readValue = 0;
            }
            else {
                readValue = Integer.parseInt(line);
            }

            state.getSymTable().add(this.variableName, new IntValue(readValue));
        } catch (IOException e) {
            throw new StatementException("ReadFileStmt: error reading from file --> " + e.getMessage());
        } catch(NumberFormatException e){
            throw new StatementException("ReadFileStmt: nonInt value in file");
        }

        return state;
    }

    @Override
    public IStmt deepCopy() {
        return new ReadFileStmt(this.fileExpression.deepCopy(), this.variableName);
    }

    @Override
    public String toString() {
        return "readFile(" + this.fileExpression.toString() + ","  + this.variableName + ")";
    }

    @Override
    public <T> T accept(IStmtVisitor<T> visitor, ProgramState state) throws VisitorException {
        return visitor.visit(this, state);
    }
}
