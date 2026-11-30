import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class AdditionTests {

  @Test
  void testAddition() {
    Addition addition = new Addition(
        new Constant(2.0),
        new Constant(3.0));

    assertFalse(addition.isConstant());
    assertFalse(addition.isCommand());
    assertEquals(1, addition.getPriority());
    assertEquals("+", addition.getName());

    assertThrows(RuntimeException.class, () -> {
      addition.getValue();
    });

    assertEquals(new Constant(2.0), addition.getLhs());
    assertEquals(new Constant(3.0), addition.getRhs());
  }
}