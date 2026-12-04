import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.CalculatorParser;
import org.junit.jupiter.api.*;

public class AdditionTests {
  static Environment vars;
  static EvaluationVisitor evaluationVisitor;

  @BeforeEach
  void setUp() {
    vars = new Environment();
    evaluationVisitor = new EvaluationVisitor();
  }

  @Test
  void testAddition() {
    Addition addition = new Addition(new Constant(2.0), new Constant(3.0));

    assertFalse(addition.isConstant());
    assertFalse(addition.isCommand());
    assertEquals(1, addition.getPriority());
    assertEquals("+", addition.getName());

    assertThrows(RuntimeException.class, () -> {
      addition.getValue();
    });

    assertEquals(new Constant(2.0), addition.getLhs());
    assertEquals(new Constant(3.0), addition.getRhs());
  }

  @Test
  void testAdditionToString() {
    Addition addition = new Addition(
        new Constant(2.0),
        new Constant(3.0));

    assertEquals("2.0 + 3.0", addition.toString());
  }

  @Test
  void testAdditionEquals() {

    Addition addition = new Addition(
        new Constant(2.0),
        new Constant(3.0));

    assertEquals(new Addition(new Constant(2.0), new Constant(3.0)), addition);

    assertNotEquals(addition, new Addition(new Constant(2.0), new Constant(4.0)));

    assertNotEquals(addition, new Subtraction(new Constant(2.0), new Constant(3.0)));


    assertThrows(RuntimeException.class, () -> {
      addition.getValue();
    });
  }

  @Test
  void testAdditionEval() {
    Addition addition = new Addition(
        new Constant(2.0),
        new Constant(3.0));

    assertEquals(new Constant(5.0), evaluationVisitor.evaluate(addition, vars));
  }
}