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

  @Test
  void testNamedConstantToString() {
    NamedConstant constant = new NamedConstant("pi", 3.14159);

    assertEquals("pi", constant.toString());
  }

  @Test
  void testNamedConstantEquals() {
    assertEquals(
        new NamedConstant("pi", 3.14159),
        new NamedConstant("pi", 3.14159));

    assertNotEquals(
        new NamedConstant("pi", 3.14159),
        new NamedConstant("e", 2.71828));
  }

  @Test
  void testNamedConstantEval() {
    NamedConstant constant = new NamedConstant("pi", 3.14159);
    Environment vars = new Environment();

    assertEquals(new Constant(3.14159), constant.eval(vars));
  }
}