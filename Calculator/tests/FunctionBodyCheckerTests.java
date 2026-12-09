
package org.ioopm.calculator.ast;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FunctionBodyCheckerTests {

  private final FunctionBodyChecker checker = new FunctionBodyChecker();
  private final Environment global = new Environment();

  @Test
  public void testValidFunction() {
    FunctionDeclaration function = new FunctionDeclaration(
        "test",
        java.util.List.of("x"),
        new Sequence(java.util.List.of(new Variable("x"))));

    assertTrue(checker.check(function, global));
  }

  @Test
  public void testUndefinedVariableInConditional() {
    Conditional conditional = new Conditional(
        new Variable("unknown"),
        new Variable("x"),
        ">",
        new Scope(new Constant(1)),
        new Scope(new Constant(0)));

    FunctionDeclaration function = new FunctionDeclaration(
        "test",
        java.util.List.of("x"),
        new Sequence(java.util.List.of(conditional)));

    assertFalse(checker.check(function, global));
  }

  @Test
  public void testGlobalVariableInConditional() {
    global.put(new Variable("global"), new Constant(10));

    Conditional conditional = new Conditional(
        new Variable("global"),
        new Variable("x"),
        ">",
        new Scope(new Constant(1)),
        new Scope(new Constant(0)));

    FunctionDeclaration function = new FunctionDeclaration(
        "test",
        java.util.List.of("x"),
        new Sequence(java.util.List.of(conditional)));

    assertTrue(checker.check(function, global));
  }
}
