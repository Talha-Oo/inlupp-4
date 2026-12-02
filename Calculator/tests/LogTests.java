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

    @Test
    void testLogToString() {
        Log log = new Log(new Constant(1.0));

        assertEquals("log(1.0)", log.toString());
    }

    @Test
    void testLogEquals() {
        assertEquals(
                new Log(new Constant(1.0)),
                new Log(new Constant(1.0)));

        assertNotEquals(
                new Log(new Constant(1.0)),
                new Log(new Constant(2.0)));
    }

    @Test
    void testLogEval() {
        Log log = new Log(new Constant(1.0));

        assertEquals(new Constant(0.0), log.eval(new Environment()));
    }
}