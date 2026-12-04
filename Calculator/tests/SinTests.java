import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class SinTests {
  static Environment vars;
  static EvaluationVisitor evaluationVisitor;

  @BeforeEach
  void setUp() {
    vars = new Environment();
    evaluationVisitor = new EvaluationVisitor();
  }
  
  @Test
  void testSin() {
    Sin sin = new Sin(new Constant(5.0));

    assertFalse(sin.isConstant());
    assertFalse(sin.isCommand());
    assertEquals(3, sin.getPriority());
    assertEquals("Sin", sin.getName());

    assertThrows(RuntimeException.class, () -> {
      sin.getValue();
    });

    assertEquals(new Constant(5.0), sin.getExpr());
  }

  @Test
  void testSinToString() {
    Sin sin = new Sin(new Constant(0.0));

    assertEquals("Sin(0.0)", sin.toString());
  }

  @Test
  void testSinEquals() {
    assertEquals(
        new Sin(new Constant(0.0)),
        new Sin(new Constant(0.0)));

    assertNotEquals(
        new Sin(new Constant(0.0)),
        new Sin(new Constant(1.0)));
  }

  @Test
  void testSinEval() {
    Sin sin = new Sin(new Constant(0.0));

    assertEquals(new Constant(0.0), evaluationVisitor.evaluate(sin, vars));
  }
}