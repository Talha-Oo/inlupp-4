import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class CosTests {
  static Environment vars;
  static EvaluationVisitor evaluationVisitor;

  @BeforeEach
  void setUp() {
    vars = new Environment();
    evaluationVisitor = new EvaluationVisitor();
  }

  @Test
  void testCos() {
    Cos cos = new Cos(new Constant(5.0));

    assertFalse(cos.isConstant());
    assertFalse(cos.isCommand());
    assertEquals(3, cos.getPriority());
    assertEquals("Cos", cos.getName());

    assertThrows(RuntimeException.class, () -> {
      cos.getValue();
    });

    assertEquals(new Constant(5.0), cos.getExpr());
  }

  @Test
  void testCosToString() {
    Cos cos = new Cos(new Constant(0.0));

    assertEquals("Cos(0.0)", cos.toString());
  }

  @Test
  void testCosEquals() {
    assertEquals(
        new Cos(new Constant(0.0)),
        new Cos(new Constant(0.0)));

    assertNotEquals(
        new Cos(new Constant(0.0)),
        new Cos(new Constant(1.0)));
  }

  @Test
  void testCosEval() {
    Cos cos = new Cos(new Constant(0.0));

    assertEquals(new Constant(1.0), evaluationVisitor.evaluate(cos, vars));
  }
}