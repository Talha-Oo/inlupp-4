import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class LogTests {

    @Test
    void testLog() {
        Log log = new Log(new Constant(5.0));

        assertFalse(log.isConstant());
        assertFalse(log.isCommand());
        assertEquals(3, log.getPriority());
        assertEquals("log", log.getName());

        assertThrows(RuntimeException.class, () -> {
            log.getValue();
        });

        assertEquals(new Constant(5.0), log.getExpr());
    }
}