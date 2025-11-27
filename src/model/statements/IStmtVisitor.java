package model.statements;

import exceptions.VisitorException;
import model.ProgramState;

public interface IStmtVisitor<T> {
    T visit(AssignStmt stmt, ProgramState state) throws VisitorException;
    T visit(CompStmt stmt, ProgramState state) throws VisitorException;
    T visit(IfStmt stmt, ProgramState state) throws VisitorException;
    T visit(PrintStmt stmt, ProgramState state) throws VisitorException;
    T visit(VarDeclStmt stmt, ProgramState state) throws VisitorException;
    T visit(NopStmt stmt, ProgramState state) throws VisitorException;
    T visit(OpenRFileStmt stmt, ProgramState state) throws VisitorException;
    T visit(CloseRFileStmt stmt, ProgramState state) throws VisitorException;
    T visit(ReadFileStmt stmt, ProgramState state) throws VisitorException;
    T visit(NewStmt stmt, ProgramState state) throws VisitorException;
    T visit(HeapWriteStmt stmt, ProgramState state) throws VisitorException;
    T visit(WhileStmt stmt, ProgramState state) throws VisitorException;
}