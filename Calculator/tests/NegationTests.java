import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class NegationTests {

  @Test
  void testNegation() {
    Negation negation = new Negation(new Constant(5.0));

    assertFalse(negation.isConstant());
    assertFalse(negation.isCommand());
    assertEquals(3, negation.getPriority());
    assertEquals("-", negation.getName());

    assertThrows(RuntimeException.class, () -> {
      negation.getValue();
    });

    assertEquals(new Constant(5.0), negation.getExpr());
  }
}