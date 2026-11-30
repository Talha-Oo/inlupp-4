import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class ConstantTests {

    @Test
    void testConstant() {
        Constant constant = new Constant(42.2);

        assertEquals(42.2, constant.getValue());
        assertEquals(4, constant.getPriority());

        assertTrue(constant.isConstant());
        assertFalse(constant.isCommand());
        assertFalse(constant.isNamedConstant());

        assertThrows(RuntimeException.class, () -> {
            constant.getName();
        });
    }
}