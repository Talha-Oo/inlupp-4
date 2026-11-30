import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class CosTests {

    @Test
    void testCos() {
        Cos cos = new Cos(new Constant(5.0));

        assertFalse(cos.isConstant());
        assertFalse(cos.isCommand());
        assertEquals(3, cos.getPriority());
        assertEquals("cos", cos.getName());

        assertThrows(RuntimeException.class, () -> {
            cos.getValue();
        });

        assertEquals(new Constant(5.0), cos.getExpr());
    }
}