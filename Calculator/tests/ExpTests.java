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
}