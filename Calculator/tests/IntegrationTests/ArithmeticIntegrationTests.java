
import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class ArithmeticIntegrationTests {

  @Test
  void testNestedArithmetic() {
    SymbolicExpression expression = new Multiplication(
        new Addition(new Constant(2.0), new Constant(3.0)),
        new Subtraction(new Constant(10.0), new Constant(4.0))
    );

    assertEquals(new Constant(30.0), expression.eval(new Environment()));
  }

  @Test
  void testNestedDivision() {
    SymbolicExpression expression = new Division(
        new Multiplication(new Constant(6.0), new Constant(4.0)),
        new Addition(new Constant(2.0), new Constant(2.0))
    );

    assertEquals(new Constant(6.0), expression.eval(new Environment()));
  }
}
