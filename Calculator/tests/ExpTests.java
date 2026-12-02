import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class ExpTests {

    @Test
    void testExp() {
        Exp exp = new Exp(new Constant(5.0));

        assertFalse(exp.isConstant());
        assertFalse(exp.isCommand());
        assertEquals(3, exp.getPriority());
        assertEquals("exp", exp.getName());

        assertThrows(RuntimeException.class, () -> {
            exp.getValue();
        });

        assertEquals(new Constant(5.0), exp.getExpr());
    }

    @Test
    void testExpToString() {
        Exp exp = new Exp(new Constant(1.0));

        assertEquals("exp(1.0)", exp.toString());
    }

    @Test
    void testExpEquals() {
        assertEquals(
                new Exp(new Constant(1.0)),
                new Exp(new Constant(1.0)));

        assertNotEquals(
                new Exp(new Constant(1.0)),
                new Exp(new Constant(2.0)));
    }

    @Test
    void testExpEval() {
        Exp exp = new Exp(new Constant(0.0));

        assertEquals(new Constant(1.0), exp.eval(new Environment()));
    }
}