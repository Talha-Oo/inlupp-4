import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.*;

public class VariableTests {
  static Environment vars;
  static EvaluationVisitor evaluationVisitor;

  @BeforeEach
  void setUp() {
    vars = new Environment();
    evaluationVisitor = new EvaluationVisitor();
  }
  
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

  @Test
  void testVariableToString() {
    Variable variable = new Variable("x");

    assertEquals("x", variable.toString());
  }

  @Test
  void testVariableEquals() {
    assertEquals(new Variable("x"), new Variable("x"));
    assertNotEquals(new Variable("x"), new Variable("y"));
  }

  @Test
  void testVariableEval() {
    Environment vars = new Environment();z
    
    Variable variable = new Variable("x");
    vars.put(variable, new Constant(42.0));
    assertEquals(new Constant(42.0), evaluationVisitor.evaluate(variable, vars));

    Variable missing = new Variable("missing");
    assertEquals(missing, evaluationVisitor.evaluate(missing, vars));
  }
}
