import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class MultiplicationTests {

  @Test
  void testMultiplication() {
    Multiplication multiplication = new Multiplication(
        new Constant(2.0),
        new Constant(3.0));

    assertFalse(multiplication.isConstant());
    assertFalse(multiplication.isCommand());
    assertEquals(2, multiplication.getPriority());
    assertEquals("*", multiplication.getName());

    assertThrows(RuntimeException.class, () -> {
      multiplication.getValue();
    });

    assertEquals(new Constant(2.0), multiplication.getLhs());
    assertEquals(new Constant(3.0), multiplication.getRhs());
  }
}