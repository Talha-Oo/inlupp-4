import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class VariableTests {
  @Test 
  void testVariable() {
    Variable variable = new Variable("x");

    assertFalse(variable.isConstant());
    assertFalse(variable.isCommand());
    assertFalse(variable.isNamedConstant());
    assertEquals(4, variable.getPriority());

    assertThrows(RuntimeException.class, () -> {
      variable.getValue();
    });

    assertThrows(RuntimeException.class, () -> {
      variable.getName();
    });
  }
}
