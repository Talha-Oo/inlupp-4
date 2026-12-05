import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class AssignmentTests {
  static Environment vars = null;
  static EvaluationVisitor evaluationVisitor = null;

  @BeforeEach
  void setUp()
  {
    vars = new Environment();
    evaluationVisitor = new EvaluationVisitor();
  }

  @Test
  void testAssignment() {
    Variable variable = new Variable("x");
    Constant constant = new Constant(42.0);

    Assignment assignment = new Assignment(constant, variable);

    assertFalse(assignment.isConstant());
    assertFalse(assignment.isCommand());
    assertFalse(assignment.isNamedConstant());

    assertEquals("=", assignment.getName());

    assertEquals(constant, assignment.getLhs());
    assertEquals(variable, assignment.getRhs());

    assertThrows(RuntimeException.class, () -> {
      assignment.getValue();
    });
  }

  @Test
  void testAssignmentToString() {
    Assignment assignment = new Assignment(
        new Constant(42.0),
        new Variable("x"));

    assertEquals("42.0 = x", assignment.toString());
  }

  @Test
  void testAssignmentEquals() {
    assertEquals(
        new Assignment(new Constant(42.0), new Variable("x")),
        new Assignment(new Constant(42.0), new Variable("x")));

    assertNotEquals(
        new Assignment(new Constant(42.0), new Variable("x")),
        new Assignment(new Constant(10.0), new Variable("x")));
  }

  @Test
  void testAssignmentEval() {
    Assignment assignment = new Assignment(
        new Constant(42.0),
        new Variable("x"));

    assertEquals(new Constant(42.0), evaluationVisitor.evaluate(assignment, vars));
    assertEquals(new Constant(42.0), vars.get(new Variable("x")));
  }
}