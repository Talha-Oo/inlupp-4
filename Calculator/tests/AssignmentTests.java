import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class AssignmentTests {
  @Test
  void testAssignment() {
    Variable variable = new Variable("x");
    Constant constant = new Constant(42.0);

    Assignment assignment = new Assignment(constant, variable);

    assertFalse(assignment.isConstant());
    assertFalse(assignment.isCommand());
    assertFalse(assignment.isNamedConstant());

    assertEquals("=", assignment.getName());

    assertEquals(constant, assignment.getLhs());
    assertEquals(variable, assignment.getRhs());

    assertThrows(RuntimeException.class, () -> {
      assignment.getValue();
    });
  }
}