import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class SubtractionTests {
  static Environment vars;
  static EvaluationVisitor evaluationVisitor;

  @BeforeEach
  void setUp() {
    vars = new Environment();
    evaluationVisitor = new EvaluationVisitor();
  }
  
  @Test
  void testSubtraction() {
    Subtraction subtraction = new Subtraction(
        new Constant(5.0),
        new Constant(2.0));

    assertFalse(subtraction.isConstant());
    assertFalse(subtraction.isCommand());
    assertEquals(1, subtraction.getPriority());
    assertEquals("-", subtraction.getName());

    assertThrows(RuntimeException.class, () -> {
      subtraction.getValue();
    });

    assertEquals(new Constant(5.0), subtraction.getLhs());
    assertEquals(new Constant(2.0), subtraction.getRhs());
  }

  @Test
  void testSubtractionToString() {
    Subtraction subtraction = new Subtraction(
        new Constant(5.0),
        new Constant(3.0));

    assertEquals("5.0 - 3.0", subtraction.toString());
  }

  @Test
  void testSubtractionEquals() {

    Subtraction subtraction = new Subtraction(new Constant(5.0), new Constant(3.0));

    assertEquals(new Subtraction(new Constant(5.0), new Constant(3.0)), subtraction);

    assertNotEquals(subtraction, new Subtraction(new Constant(5.0), new Constant(2.0)));

    assertNotEquals(subtraction, null);
    assertNotEquals(subtraction, new Addition(
        new Constant(5.0),
        new Constant(3.0)));
  }

  @Test
  void testSubtractionEval() {
    Subtraction subtraction = new Subtraction(
        new Constant(5.0),
        new Constant(3.0));

    assertEquals(new Constant(2.0), evaluationVisitor.evaluate(subtraction, vars));
  }
}