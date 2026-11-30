import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class NamedConstantTests {

  @Test
  void testNamedConstant() {
    NamedConstant constant = new NamedConstant("pi", 3.14159);

    assertFalse(constant.isConstant());
    assertTrue(constant.isNamedConstant());
    assertFalse(constant.isCommand());
    assertEquals(4, constant.getPriority());
    assertEquals(3.14159, constant.getValue());

    assertThrows(RuntimeException.class, () -> {
      constant.getName();
    });
  }
}