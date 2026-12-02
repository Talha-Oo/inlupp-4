import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class IntegrationTests {
  @Test
  void testNestedAddition() {
    SymbolicExpression expression = new Addition(
        new Addition(new Constant(2.0), new Constant(3.0)),
        new Constant(4.0));

    assertEquals(new Constant(9.0), expression.eval(new Environment()));
  }

  @Test
  void testNestedArithmetic() {
    SymbolicExpression expression = new Multiplication(
        new Addition(new Constant(2.0), new Constant(3.0)),
        new Constant(4.0));

    assertEquals(new Constant(20.0), expression.eval(new Environment()));
  }

  @Test
  void testVariableInExpression() {
    Environment vars = new Environment();
    vars.put(new Variable("x"), new Constant(10.0));

    SymbolicExpression expression = new Addition(new Variable("x"), new Constant(5.0));
    assertEquals(new Constant(15.0), expression.eval(vars));
  }

  @Test
  void testNestedUnaryAndBinary() {
    SymbolicExpression expression = new Sin(new Addition(new Constant(0.0), new Constant(0.0)));
    assertEquals(new Constant(0.0), expression.eval(new Environment()));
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
    assignment.eval(vars);

    SymbolicExpression expression = new Addition(new Variable("x"), new Constant(5.0));
    assertEquals(new Constant(15.0), expression.eval(vars));
  }

  @Test
  void testAssignmentCannotRedefineNamedConstant() {
    Environment vars = new Environment();

    Assignment assignment = new Assignment(
        new Constant(10.0), 
        new NamedConstant("pi", Math.PI));

    assertThrows(IllegalAssignmentException.class, () -> {
      assignment.eval(vars);
    });
  }

  @Test
  void testAssignmentWithInvalidRightHandSide() {
    Assignment assignment = new Assignment(new Constant(10.0), new Constant(5.0));

    assertThrows(ClassCastException.class, () -> {
      assignment.eval(new Environment());
    });
  }
}