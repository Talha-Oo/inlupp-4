import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class ScopeTests {

    static Environment vars;
    static EvaluationVisitor evaluationVisitor;

    @BeforeEach
    void setUp() {
        vars = new Environment();
        evaluationVisitor = new EvaluationVisitor();
    }

    // Check that variables assigned inside a scope are not stored globally.
    @Test
    public void testScope() {
        Scope scope = new Scope(
            new Assignment(new Constant(10.0), new Variable("x")));

        evaluationVisitor.evaluate(scope, vars);

        assertNull(vars.get(new Variable("x")));
    }

    // Check that variables from the global environment can be accessed inside a scope.
    @Test
    public void testAccessGlobalVariable() {
        vars.put(new Variable("x"), new Constant(5.0));

        Scope scope = new Scope(new Variable("x"));

        assertEquals(new Constant(5.0), evaluationVisitor.evaluate(scope, vars));
    }

    // Check that assigning to a local variable does not change the global variable.
    @Test
    public void testLocalVariableDoesNotChangeGlobal() {
        vars.put(new Variable("x"), new Constant(5.0));

        Scope scope = new Scope(
            new Assignment(new Constant(10.0), new Variable("x")));

        evaluationVisitor.evaluate(scope, vars);

        assertEquals(new Constant(5.0), vars.get(new Variable("x")));
    }
}