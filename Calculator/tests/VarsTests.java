import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class VarsTests {
  @Test
  void testVars() {
    Vars vars = Vars.instance();

    assertTrue(vars.isCommand());
    assertFalse(vars.isConstant());
    assertFalse(vars.isNamedConstant());

    assertThrows(RuntimeException.class, () -> {
      vars.getValue();
    });

    assertThrows(RuntimeException.class, () -> {
      vars.getName();
    });
  }
}