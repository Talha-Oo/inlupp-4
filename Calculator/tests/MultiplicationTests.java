import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class MultiplicationTests {
  static Environment vars;
  static EvaluationVisitor evaluationVisitor;

  @BeforeEach
  void setUp() {
    vars = new Environment();
    evaluationVisitor = new EvaluationVisitor();
  }
  
  @Test
  void testMultiplication() {
    Multiplication multiplication = new Multiplication(
        new Constant(2.0),
        new Constant(3.0));

    assertFalse(multiplication.isConstant());
    assertFalse(multiplication.isCommand());
    assertEquals(2, multiplication.getPriority());
    assertEquals("*", multiplication.getName());

    assertThrows(RuntimeException.class, () -> {
      multiplication.getValue();
    });

    assertEquals(new Constant(2.0), multiplication.getLhs());
    assertEquals(new Constant(3.0), multiplication.getRhs());
  }

  @Test
  void testMultiplicationToString() {
    Multiplication multiplication = new Multiplication(
        new Constant(2.0),
        new Constant(3.0));

    assertEquals("2.0 * 3.0", multiplication.toString());
  }

  @Test
  void testMultiplicationEquals() {

    Multiplication multiplication = new Multiplication(new Constant(2.0), new Constant(3.0));

    assertEquals(new Multiplication(new Constant(2.0), new Constant(3.0)), multiplication);

    assertNotEquals(multiplication, new Multiplication(new Constant(2.0), new Constant(4.0)));

    assertNotEquals(multiplication, null);
    assertNotEquals(multiplication, new Division(
        new Constant(2.0),
        new Constant(3.0)));
  }

  @Test
  void testMultiplicationEval() {
    Multiplication multiplication = new Multiplication(
        new Constant(2.0),
        new Constant(3.0));

    assertEquals(new Constant(6.0), evaluationVisitor.evaluate(multiplication, vars));
  }
}