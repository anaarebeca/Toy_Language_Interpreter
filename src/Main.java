
import exceptions.MyException;
import model.*;
import model.ADT.*;
import model.Expressions.*;
import model.Statements.*;
import model.Values.*;
import model.Types.*;
import repository.*;
import controller.*;
import view.*;

//testing commit on branch a3-inprogress

public class Main {
    public static void main(String[] args) throws MyException {
        //testDeepCopy();

        View view = new View(null);
        view.runMenu();
    }

    public static void testDeepCopy() throws MyException {
        System.out.println("=== Stack DeepCopy Tests ===");

        // Test 1: Stack of Statements
        MyIStack<IStmt> stmtStack = new MyStack<>();
        stmtStack.push(new VarDeclStmt("x", new IntType()));
        stmtStack.push(new AssignStmt("x", new ValueExpression(new IntValue(5))));

        MyIStack<IStmt> copiedStmtStack = stmtStack.deepCopy();

        // Modify original
        stmtStack.push(new PrintStmt(new VariableExpression("x")));

        System.out.println("Test 1 - Statement Stack: " +
                (stmtStack.size() == 3 && copiedStmtStack.size() == 2 ? "PASS" : "FAIL"));

        // Test 2: Verify statement objects are different
        IStmt origStmt = stmtStack.pop();
        IStmt copiedStmt = copiedStmtStack.pop();
        System.out.println("Test 2 - Different Stmt Instances: " + (origStmt != copiedStmt ? "PASS" : "FAIL"));


        System.out.println("=== List DeepCopy Tests ===");

        // Test 1: Output List with Values (your actual use case)
        MyIList<IValue> out1 = new MyList<>();
        out1.add(new IntValue(10));
        out1.add(new BoolValue(true));
        out1.add(new IntValue(20));

        MyIList<IValue> out2 = out1.deepCopy();

        // Modify original list
        out1.add(new IntValue(999));

        System.out.println("Test 1 - Output List: " +
                (out1.size() == 4 && out2.size() == 3 ? "PASS" : "FAIL"));

        // Test 2: Verify value objects are different instances
        IValue origVal = out1.getElem(0); // Should be IntValue(10)
        IValue copyVal = out2.getElem(0); // Should be IntValue(10) but different object
        System.out.println("Test 2 - Different Value Instances: " + (origVal != copyVal ? "PASS" : "FAIL"));

        // Test 3: Verify values are equal by checking their string representation
        System.out.println("Test 3 - Equal Values: " +
                (origVal.toString().equals(copyVal.toString()) ? "PASS" : "FAIL"));

        // Test 4: Mixed value types
        MyIList<IValue> mixedOut = new MyList<>();
        mixedOut.add(new IntValue(5));
        mixedOut.add(new BoolValue(false));
        MyIList<IValue> copiedMixedOut = mixedOut.deepCopy();

        boolean mixedPass = true;
        for (int i = 0; i < mixedOut.size(); i++) {
            if (mixedOut.getElem(i) == copiedMixedOut.getElem(i)) {
                mixedPass = false;
                break;
            }
        }
        System.out.println("Test 4 - Mixed Value Types: " + (mixedPass ? "PASS" : "FAIL"));

        System.out.println("=== LIST TESTS COMPLETE ===");


        System.out.println("=== Dictionary DeepCopy Tests ===");

        // Test 1: Symbol Table with Values
        MyIDictionary<String, IValue> originalSymTable = new MyDictionary<>();
        originalSymTable.add("var1", new IntValue(5));
        originalSymTable.add("var2", new BoolValue(true));
        originalSymTable.add("var3", new IntValue(10));

        MyIDictionary<String, IValue> copiedSymTable = originalSymTable.deepCopy();

        // Modify original dictionary
        originalSymTable.add("var4", new IntValue(999));

        System.out.println("Test 1 - Symbol Table: " +
                (originalSymTable.size() == 4 && copiedSymTable.size() == 3 ? "PASS" : "FAIL"));

        // Test 2: Verify value objects are different instances
        IValue originalValue = originalSymTable.getElem("var1");
        IValue copiedValue = copiedSymTable.getElem("var1");
        System.out.println("Test 2 - Different Value Instances: " + (originalValue != copiedValue ? "PASS" : "FAIL"));

        // Test 3: Verify values are equal
        System.out.println("Test 3 - Equal Values: " +
                (originalValue.toString().equals(copiedValue.toString()) ? "PASS" : "FAIL"));

        // Test 4: Modify a value in original
        originalSymTable.add("var3", new IntValue(777));
        System.out.println("Test 4 - Independent Modifications: " +
                (!originalSymTable.getElem("var3").toString().equals(copiedSymTable.getElem("var3").toString()) ? "PASS" : "FAIL"));

        // Test 5: Mixed value types
        MyIDictionary<String, IValue> mixedSymbolTable = new MyDictionary<>();
        mixedSymbolTable.add("numVar", new IntValue(42));
        mixedSymbolTable.add("boolVar", new BoolValue(false));
        MyIDictionary<String, IValue> copiedMixedSymbolTable = mixedSymbolTable.deepCopy();

        mixedPass = true;
        for (String keyName : mixedSymbolTable.getKeySet()) {
            if (mixedSymbolTable.getElem(keyName) == copiedMixedSymbolTable.getElem(keyName)) {
                mixedPass = false;
                break;
            }
        }
        System.out.println("Test 5 - Mixed Value Types: " + (mixedPass ? "PASS" : "FAIL"));

        // Test 6: Keys are still the same
        System.out.println("Test 6 - Keys Preserved: " +
                (originalSymTable.getKeySet().containsAll(copiedSymTable.getKeySet()) ? "PASS" : "FAIL"));

        System.out.println("=== DICTIONARY TESTS COMPLETE ===");
    }
}