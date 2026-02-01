package model.statements;

import exceptions.MyException;
import exceptions.StatementException;
import model.ProgramState;
import model.adt.MyIDictionary;
import model.expressions.IExpression;
import model.expressions.RelationalExpression;
import model.types.IType;

public class SwitchStmt implements IStmt{
    private final IExpression exp;
    private final IExpression exp1;
    private final IExpression exp2;
    private final IStmt stmt1;
    private final IStmt stmt2;
    private final IStmt stmt3;

    public SwitchStmt(IExpression exp, IExpression exp1, IStmt stmt1,
                      IExpression exp2, IStmt stmt2, IStmt stmt3) {
        this.exp = exp;
        this.exp1 = exp1;
        this.stmt1 = stmt1;
        this.exp2 = exp2;
        this.stmt2 = stmt2;
        this.stmt3 = stmt3;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        IStmt equivalentIf = new IfStmt(
                new RelationalExpression("==", exp, exp1),
                stmt1,
                new IfStmt(
                        new RelationalExpression("==", exp, exp2),
                        stmt2,
                        stmt3
                )
        );

        state.getExeStack().push(equivalentIf);
        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new SwitchStmt(
                exp.deepCopy(),
                exp1.deepCopy(),
                stmt1.deepCopy(),
                exp2.deepCopy(),
                stmt2.deepCopy(),
                stmt3.deepCopy()
        );
    }

    @Override
    public String toString() {
        return "switch(" + exp.toString() + ") " +
                "(case " + exp1.toString() + ": " + stmt1.toString() + ") " +
                "(case " + exp2.toString() + ": " + stmt2.toString() + ") " +
                "(default: " + stmt3.toString() + ")";
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType expType = exp.typecheck(typeEnv);
        IType exp1Type = exp1.typecheck(typeEnv);
        IType exp2Type = exp2.typecheck(typeEnv);

        if (!expType.equals(exp1Type)) {
            throw new StatementException("SwitchStmt: Expression and first case expression have different types");
        }

        if (!expType.equals(exp2Type)) {
            throw new StatementException("SwitchStmt: Expression and second case expression have different types");
        }

        stmt1.typecheck(typeEnv.deepCopy());
        stmt2.typecheck(typeEnv.deepCopy());
        stmt3.typecheck(typeEnv.deepCopy());

        return typeEnv;
    }
}
