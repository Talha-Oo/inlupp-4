
import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class NullAssignment {

  @Test
  void testAssignmentWithNullExpressions() {
    Assignment assignment = new Assignment(null, null);

    assertNull(assignment.getLhs());
    assertNull(assignment.getRhs());
  }

  @Test
  void testEvaluateAssignmentWithNullExpressions() {
    Assignment assignment = new Assignment(null, null);

    assertThrows(NullPointerException.class, () -> {
      assignment.eval(new Environment());
    });
  }

  @Test
  void testEqualsWithNullExpressions() {
    Assignment assignment1 = new Assignment(null, null);
    Assignment assignment2 = new Assignment(null, null);

    assertThrows(NullPointerException.class, () -> {
      assignment1.equals(assignment2);
    });
  }

  @Test
  void testEqualsWithOneNullExpression() {
    Assignment assignment1 = new Assignment(null, null);
    Assignment assignment2 = new Assignment(
        new Constant(5.0),
        new Variable("x")
    );

    assertThrows(NullPointerException.class, () -> {
      assignment1.equals(assignment2);
    });
  }
}
