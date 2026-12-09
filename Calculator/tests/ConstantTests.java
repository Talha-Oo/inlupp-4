import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class ConstantTests {
  static Environment vars = null;
  static EvaluationVisitor evaluationVisitor = null;

  @BeforeEach
  void setUp()
  {
    vars = new Environment();
    evaluationVisitor = new EvaluationVisitor();
  }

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

    @Test
    void testConstantToString() {
        Constant constant = new Constant(42.0);

        assertEquals("42.0", constant.toString());
    }

    @Test
    void testConstantEquals() {
        Constant first = new Constant(42.0);
        Constant second = new Constant(42.0);
        Constant third = new Constant(10.0);

        assertEquals(first, second);
        assertNotEquals(first, third);

        assertNotEquals(first, null);
        assertNotEquals(first, new Variable("x"));
        assertNotEquals(first, new Constant(43.0));
    }

    @Test
    void testConstantEval() {
        Constant constant = new Constant(42.0);
        assertEquals(constant, evaluationVisitor.evaluate(constant, vars));
    }

    @Test
    void testEquals() {
        Constant a = new Constant(2.0);
        Constant b = new Constant(2.0);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertFalse(b == a);
    }
}