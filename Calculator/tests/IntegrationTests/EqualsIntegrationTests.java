
import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class EqualsIntegrationTests {

  @Test
  void testEqualExpressions() {
    SymbolicExpression expression1 = new Addition(
        new Constant(2.0),
        new Multiplication(new Constant(3.0), new Constant(4.0))
    );

    SymbolicExpression expression2 = new Addition(
        new Constant(2.0),
        new Multiplication(new Constant(3.0), new Constant(4.0))
    );

    assertEquals(expression1, expression2);
  }

  @Test
  void testDifferentExpressions() {
    SymbolicExpression expression1 = new Addition(
        new Constant(2.0),
        new Constant(3.0)
    );

    SymbolicExpression expression2 = new Addition(
        new Constant(2.0),
        new Constant(4.0)
    );

    assertNotEquals(expression1, expression2);
  }

  @Test
  void testDifferentTreeStructures() {
    SymbolicExpression expression1 = new Addition(
        new Constant(2.0),
        new Multiplication(new Constant(3.0), new Constant(4.0))
    );

    SymbolicExpression expression2 = new Multiplication(
        new Addition(new Constant(2.0), new Constant(3.0)),
        new Constant(4.0)
    );

    assertNotEquals(expression1, expression2);
  }
}
