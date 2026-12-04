
import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.CalculatorParser;
import org.junit.jupiter.api.*;

public class ReassignmentCheckerTests {
  private ReassignmentChecker checker;

  @BeforeEach
  void setUp() {
    checker = new ReassignmentChecker();
  }

  @Test
  void testDifferentVariablesAllowed() {
    SymbolicExpression expression = new Addition(
        new Assignment(new Constant(2), new Variable("x")),
        new Assignment(new Constant(9), new Variable("y")));

    assertTrue(checker.check(expression));
  }

  @Test
  void testReassignmentRejected() {
    SymbolicExpression expression = new Addition(
        new Assignment(new Constant(1), new Variable("x")),
        new Assignment(new Constant(2), new Variable("x")));

    assertFalse(checker.check(expression));
  }

  @Test
  void testSameValueReassignmentRejected() {
    SymbolicExpression expression = new Addition(
        new Assignment(new Constant(1), new Variable("x")),
        new Assignment(new Constant(1), new Variable("x")));

    assertFalse(checker.check(expression));
  }

  @Test
  void testNestedReassignmentRejected() {
    SymbolicExpression expression = new Assignment(
        new Addition(
            new Assignment(new Constant(2), new Variable("x")),
            new Constant(2)),
        new Variable("x"));

    assertFalse(checker.check(expression));
  }

  @Test
  void testCheckerResetsBetweenExpressions() {
    SymbolicExpression first = new Assignment(new Constant(2), new Variable("x"));

    SymbolicExpression second = new Assignment(new Constant(5), new Variable("x"));

    assertTrue(checker.check(first));
    assertTrue(checker.check(second));
  }
}
