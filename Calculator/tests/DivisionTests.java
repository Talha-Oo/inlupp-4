import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class DivisionTests {

  @Test
  void testDivision() {
    Division division = new Division(
        new Constant(6.0),
        new Constant(2.0));

    assertFalse(division.isConstant());
    assertFalse(division.isCommand());
    assertEquals(2, division.getPriority());
    assertEquals("/", division.getName());

    assertThrows(RuntimeException.class, () -> {
      division.getValue();
    });

    assertEquals(new Constant(6.0), division.getLhs());
    assertEquals(new Constant(2.0), division.getRhs());
  }
}