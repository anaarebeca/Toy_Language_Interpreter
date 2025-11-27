package model.utilities;

import exceptions.VisitorException;
import model.statements.IStmtVisitor;
import model.statements.*;
import model.ProgramState;

public class StatementFormatterVisitor implements IStmtVisitor<String> {

    @Override
    public String visit(AssignStmt stmt, ProgramState state) throws VisitorException {
        return stmt.getId() + " = " + stmt.getExpression().toString();
    }

    @Override
    public String visit(CompStmt stmt, ProgramState state) throws VisitorException {
        return stmt.getFirst().accept(this, state) + ";\n" + stmt.getSecond().accept(this, state);
    }

    @Override
    public String visit(IfStmt stmt, ProgramState state) throws VisitorException {
        return "if (" + stmt.getCondition()
                + ") then {\n  "
                + stmt.getThenStmt().accept(this, state)
                + "\n} else {\n  "
                + stmt.getElseStmt().accept(this, state) + "\n}";
    }

    @Override
    public String visit(PrintStmt stmt, ProgramState state) throws VisitorException {
        return "print(" + stmt.getExpression() + ")";
    }

    @Override
    public String visit(VarDeclStmt stmt, ProgramState state) throws VisitorException {
        return stmt.getType() + " " + stmt.getName();
    }

    @Override
    public String visit(NopStmt stmt, ProgramState state) throws VisitorException {
        return "nop";
    }

    @Override
    public String visit(OpenRFileStmt stmt, ProgramState state) throws VisitorException {
        return "openRFile(" + stmt.getExpression() + ")";
    }

    @Override
    public String visit(CloseRFileStmt stmt, ProgramState state) throws VisitorException {
        return "closeRFile(" + stmt.getExpression() + ")";
    }

    @Override
    public String visit(ReadFileStmt stmt, ProgramState state) throws VisitorException {
        return "readFile(" + stmt.getExpression() + ", " + stmt.getVariableName() + ")";
    }

    @Override
    public String visit(NewStmt stmt, ProgramState state) throws VisitorException {
        return "new(" + stmt.getVarName() + ", " + stmt.getExpression() + ")";
    }

    @Override
    public String visit(HeapWriteStmt stmt, ProgramState state) throws VisitorException {
        return "wH(" + stmt.getVarName() + ", " + stmt.getExpression() + ")";
    }

    @Override
    public String visit(WhileStmt stmt, ProgramState state) throws VisitorException {
        return "while (" + stmt.getCondition() + ") {\n  " +
                stmt.getBody().accept(this, state) + "\n}";
    }
}