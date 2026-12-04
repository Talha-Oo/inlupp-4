import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class IntegrationTests {
  static Environment vars;
  static EvaluationVisitor evaluationVisitor;

  @BeforeEach
  void setUp() {
    vars = new Environment();
    evaluationVisitor = new EvaluationVisitor();
  }
  
  @Test
  void testNestedAddition() {
    SymbolicExpression expression = new Addition(
        new Addition(new Constant(2.0), new Constant(3.0)),
        new Constant(4.0));

    assertEquals(new Constant(9.0), evaluationVisitor.evaluate(expression, vars));
  }

  @Test
  void testNestedArithmetic() {
    SymbolicExpression expression = new Multiplication(
        new Addition(new Constant(2.0), new Constant(3.0)),
        new Constant(4.0));

    assertEquals(new Constant(20.0), evaluationVisitor.evaluate(expression, vars));
  }

  @Test
  void testVariableInExpression() {
    Environment vars = new Environment();
    vars.put(new Variable("x"), new Constant(10.0));

    SymbolicExpression expression = new Addition(new Variable("x"), new Constant(5.0));
    assertEquals(new Constant(15.0), evaluationVisitor.evaluate(expression, vars));
  }

  @Test
  void testNestedUnaryAndBinary() {
    SymbolicExpression expression = new Sin(new Addition(new Constant(0.0), new Constant(0.0)));
    assertEquals(new Constant(0.0), evaluationVisitor.evaluate(expression, vars));
  }

  @Test
  void testNestedExpressionEquals() {
    SymbolicExpression first = new Addition(
        new Multiplication(new Constant(2.0), new Constant(3.0)),
        new Constant(4.0));

    SymbolicExpression second = new Addition(
        new Multiplication(new Constant(2.0), new Constant(3.0)),
        new Constant(4.0));

    assertEquals(first, second);
  }

  @Test
  void testDifferentExpressionTreesNotEqual() {
    SymbolicExpression first = new Addition(
        new Addition(new Constant(1.0), new Constant(2.0)),
        new Constant(3.0));

    SymbolicExpression second = new Addition(
        new Constant(1.0),
        new Addition(new Constant(2.0), new Constant(3.0)));

    assertNotEquals(first, second);
  }

  @Test
  void testAssignmentThenUseVariable() {
    Environment vars = new Environment();

    Assignment assignment = new Assignment(new Constant(10.0), new Variable("x"));
    evaluationVisitor.evaluate(assignment, vars);

    SymbolicExpression expression = new Addition(new Variable("x"), new Constant(5.0));
    assertEquals(new Constant(15.0), evaluationVisitor.evaluate(expression, vars));
  }

  @Test
  void testAssignmentCannotRedefineNamedConstant() {
    Environment vars = new Environment();

    Assignment assignment = new Assignment(
        new Constant(10.0), 
        new NamedConstant("pi", Math.PI));

    assertThrows(IllegalAssignmentException.class, () -> {
      evaluationVisitor.evaluate(assignment, vars);
    });
  }

  @Test
  void testAssignmentWithInvalidRightHandSide() {
    Assignment assignment = new Assignment(new Constant(10.0), new Constant(5.0));

    assertThrows(ClassCastException.class, () -> {
      evaluationVisitor.evaluate(assignment, vars);
    });
  }
}