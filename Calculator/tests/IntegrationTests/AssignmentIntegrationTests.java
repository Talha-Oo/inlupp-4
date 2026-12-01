import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class AssignmentIntegrationTests {

  @Test
  void testAssignmentAndEvaluation() {
    Environment vars = new Environment();
    Variable variable = new Variable("x");

    Assignment assignment = new Assignment(
        new Addition(new Constant(5.0), new Constant(3.0)),
        variable
    );

    assertEquals(new Constant(8.0), assignment.eval(vars));
    assertEquals(new Constant(8.0), variable.eval(vars));
  }

  @Test
  void testAssignmentWithNestedExpression() {
    Environment vars = new Environment();
    Variable x = new Variable("x");
    Variable y = new Variable("y");

    new Assignment(new Constant(4.0), x).eval(vars);

    Assignment assignment = new Assignment(
        new Multiplication(x, new Addition(new Constant(2.0), new Constant(3.0))),
        y
    );

    assertEquals(new Constant(20.0), assignment.eval(vars));
    assertEquals(new Constant(20.0), y.eval(vars));
  }
}
