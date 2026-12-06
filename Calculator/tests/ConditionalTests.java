
import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class ConditionalTests {

  static Environment vars;
  static EvaluationVisitor evaluationVisitor;

  @BeforeEach
  void setUp() {
    vars = new Environment();
    evaluationVisitor = new EvaluationVisitor();
  }

  @Test
  public void testLessThanTrue() {
    vars.put(new Variable("x"), new Constant(2.0));
    vars.put(new Variable("y"), new Constant(5.0));

    Conditional conditional = new Conditional(
        new Variable("x"),
        new Variable("y"),
        "<",
        new Scope(new Constant(10.0)),
        new Scope(new Constant(20.0)));

    assertEquals(new Constant(10.0), evaluationVisitor.evaluate(conditional, vars));
  }

  @Test
  public void testLessThanFalse() {
    vars.put(new Variable("x"), new Constant(5.0));
    vars.put(new Variable("y"), new Constant(2.0));

    Conditional conditional = new Conditional(
        new Variable("x"),
        new Variable("y"),
        "<",
        new Scope(new Constant(10.0)),
        new Scope(new Constant(20.0)));

    assertEquals(new Constant(20.0), evaluationVisitor.evaluate(conditional, vars));
  }

  @Test
  public void testGreaterThan() {
    vars.put(new Variable("x"), new Constant(5.0));
    vars.put(new Variable("y"), new Constant(2.0));

    Conditional conditional = new Conditional(
        new Variable("x"),
        new Variable("y"),
        ">",
        new Scope(new Constant(10.0)),
        new Scope(new Constant(20.0)));

    assertEquals(new Constant(10.0), evaluationVisitor.evaluate(conditional, vars));
  }

  @Test
  public void testLessThanOrEqual() {
    vars.put(new Variable("x"), new Constant(5.0));
    vars.put(new Variable("y"), new Constant(5.0));

    Conditional conditional = new Conditional(
        new Variable("x"),
        new Variable("y"),
        "<=",
        new Scope(new Constant(10.0)),
        new Scope(new Constant(20.0)));

    assertEquals(new Constant(10.0), evaluationVisitor.evaluate(conditional, vars));
  }

  @Test
  public void testGreaterThanOrEqual() {
    vars.put(new Variable("x"), new Constant(5.0));
    vars.put(new Variable("y"), new Constant(5.0));

    Conditional conditional = new Conditional(
        new Variable("x"),
        new Variable("y"),
        ">=",
        new Scope(new Constant(10.0)),
        new Scope(new Constant(20.0)));

    assertEquals(new Constant(10.0), evaluationVisitor.evaluate(conditional, vars));
  }

  @Test
  public void testEqual() {
    vars.put(new Variable("x"), new Constant(5.0));
    vars.put(new Variable("y"), new Constant(5.0));

    Conditional conditional = new Conditional(
        new Variable("x"),
        new Variable("y"),
        "==",
        new Scope(new Constant(10.0)),
        new Scope(new Constant(20.0)));

    assertEquals(new Constant(10.0), evaluationVisitor.evaluate(conditional, vars));
  }

  @Test
  public void testUndefinedVariableThrowsException() {
    vars.put(new Variable("x"), new Constant(5.0));

    Conditional conditional = new Conditional(
        new Variable("x"),
        new Variable("y"),
        "<",
        new Scope(new Constant(10.0)),
        new Scope(new Constant(20.0)));

    assertThrows(FreeVariableException.class, () -> {
      evaluationVisitor.evaluate(conditional, vars);
    });
  }
}
