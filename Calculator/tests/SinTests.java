import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class SinTests {

    @Test
    void testSin() {
        Sin sin = new Sin(new Constant(5.0));

        assertFalse(sin.isConstant());
        assertFalse(sin.isCommand());
        assertEquals(3, sin.getPriority());
        assertEquals("sin", sin.getName());

        assertThrows(RuntimeException.class, () -> {
            sin.getValue();
        });

        assertEquals(new Constant(5.0), sin.getExpr());
    }
}