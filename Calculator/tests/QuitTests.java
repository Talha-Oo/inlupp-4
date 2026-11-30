import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class QuitTests {
  @Test
  void testQuit() {
    Quit quit = Quit.instance();

    assertTrue(quit.isCommand());
    assertFalse(quit.isConstant());
    assertFalse(quit.isNamedConstant());

    assertThrows(RuntimeException.class, () -> {
      quit.getValue();
    });

    assertThrows(RuntimeException.class, () -> {
      quit.getName();
    });
  }
}