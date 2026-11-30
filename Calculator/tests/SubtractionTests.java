import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class SubtractionTests {

  @Test
  void testSubtraction() {
    Subtraction subtraction = new Subtraction(
        new Constant(5.0),
        new Constant(2.0));

    assertFalse(subtraction.isConstant());
    assertFalse(subtraction.isCommand());
    assertEquals(1, subtraction.getPriority());
    assertEquals("-", subtraction.getName());

    assertThrows(RuntimeException.class, () -> {
      subtraction.getValue();
    });

    assertEquals(new Constant(5.0), subtraction.getLhs());
    assertEquals(new Constant(2.0), subtraction.getRhs());
  }
}