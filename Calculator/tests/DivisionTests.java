import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class DivisionTests {
  static Environment vars;
  static EvaluationVisitor evaluationVisitor;

  @BeforeEach
  void setUp() {
    vars = new Environment();
    evaluationVisitor = new EvaluationVisitor();
  }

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

  @Test
  void testDivisionToString() {
    Division division = new Division(
        new Constant(6.0),
        new Constant(2.0));

    assertEquals("6.0 / 2.0", division.toString());
  }

  @Test
  void testDivisionEquals() {
    Division division = new Division(new Constant(6.0), new Constant(2.0));

    assertEquals(new Division(new Constant(6.0), new Constant(2.0)), division);
    assertNotEquals(division, new Division(new Constant(6.0), new Constant(3.0)));
    assertNotEquals(division, null);
  }

  @Test
  void testDivisionEval() {
    Division division = new Division(
        new Constant(6.0),
        new Constant(2.0));

    assertEquals(new Constant(3.0), evaluationVisitor.evaluate(division, vars));
  }
}