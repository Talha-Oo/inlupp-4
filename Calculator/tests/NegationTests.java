import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class NegationTests {
  static Environment vars;
  static EvaluationVisitor evaluationVisitor;

  @BeforeEach
  void setUp() {
    vars = new Environment();
    evaluationVisitor = new EvaluationVisitor();
  }
  
  @Test
  void testNegation() {
    Negation negation = new Negation(new Constant(5.0));

    assertFalse(negation.isConstant());
    assertFalse(negation.isCommand());
    assertEquals(3, negation.getPriority());
    assertEquals("-", negation.getName());

    assertThrows(RuntimeException.class, () -> {
      negation.getValue();
    });

    assertEquals(new Constant(5.0), negation.getExpr());
  }

  @Test
  void testNegationToString() {
    Negation negation = new Negation(new Constant(5.0));

    assertEquals("-(5.0)", negation.toString());
  }

  @Test
  void testNegationEquals() {
    assertEquals(
        new Negation(new Constant(5.0)),
        new Negation(new Constant(5.0)));

    assertNotEquals(
        new Negation(new Constant(5.0)),
        new Negation(new Constant(3.0)));
  }

  @Test
  void testNegationEval() {
    Negation negation = new Negation(new Constant(5.0));

    assertEquals(new Constant(-5.0), evaluationVisitor.evaluate(negation, vars));
  }
}