import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class ClearTests {
  @Test
  void testClear() {
    Clear clear = Clear.instance();

    assertTrue(clear.isCommand());
    assertFalse(clear.isConstant());
    assertFalse(clear.isNamedConstant());

    assertThrows(RuntimeException.class, () -> {
      clear.getValue();
    });

    assertThrows(RuntimeException.class, () -> {
      clear.getName();
    });
  }
}