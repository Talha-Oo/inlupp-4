
package org.ioopm.calculator.ast;

public class FunctionBodyChecker implements Visitor {

  private EnvironmentStack env;

  public boolean check(FunctionDeclaration function, Environment global) {
    this.env = new EnvironmentStack(global);

    // Add function parameters
    for (String parameter : function.getParameters()) {
      env.put(new Variable(parameter), new Constant(0));
    }

    try {
      function.getBody().accept(this);
      return true;
    } catch (IllegalAssignmentException e) {
      System.out.println(e.getMessage());
      return false;
    }
  }

  private void rejectCommand() {
    throw new IllegalAssignmentException(
        "Commands are not allowed inside function bodies.");
  }

  @Override
  public SymbolicExpression visitClear(Clear n) {
    rejectCommand();
    return null;
  }

  @Override
  public SymbolicExpression visitQuit(Quit n) {
    rejectCommand();
    return null;
  }

  @Override
  public SymbolicExpression visitVars(Vars n) {
    rejectCommand();
    return null;
  }

  @Override
  public SymbolicExpression visitAddition(Addition n) {
    n.getLhs().accept(this);
    n.getRhs().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitSubtraction(Subtraction n) {
    n.getLhs().accept(this);
    n.getRhs().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitMultiplication(Multiplication n) {
    n.getLhs().accept(this);
    n.getRhs().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitDivision(Division n) {
    n.getLhs().accept(this);
    n.getRhs().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitAssignment(Assignment n) {
    n.getLhs().accept(this);

    Variable variable = (Variable) n.getRhs();
    env.put(variable, new Constant(0));

    return null;
  }

  @Override
  public SymbolicExpression visitScope(Scope n) {
    env.pushEnvironment();

    try {
      n.getExpression().accept(this);
    } finally {
      env.popEnvironment();
    }

    return null;
  }

  @Override
  public SymbolicExpression visitConditional(Conditional n) {
    if (n.getIdentifier1() instanceof Variable
        && env.get(n.getIdentifier1()) == null) {
      throw new IllegalAssignmentException(
          "Undefined variable in function conditional.");
    }

    if (n.getIdentifier2() instanceof Variable
        && env.get(n.getIdentifier2()) == null) {
      throw new IllegalAssignmentException(
          "Undefined variable in function conditional.");
    }

    n.getTrueScope().accept(this);
    n.getFalseScope().accept(this);

    return null;
  }

  @Override
  public SymbolicExpression visitSequence(Sequence n) {
    for (SymbolicExpression expression : n.getExpressions()) {
      expression.accept(this);
    }

    return null;
  }

  @Override
  public SymbolicExpression visitCos(Cos n) {
    n.getExpr().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitSin(Sin n) {
    n.getExpr().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitExp(Exp n) {
    n.getExpr().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitLog(Log n) {
    n.getExpr().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitNegation(Negation n) {
    n.getExpr().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitConstant(Constant n) {
    return null;
  }

  @Override
  public SymbolicExpression visitVariable(Variable n) {
    return null;
  }

  @Override
  public SymbolicExpression visitFunctionDeclaration(FunctionDeclaration n) {
    n.getBody().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitFunctionCall(FunctionCall n) {
    return null;
  }

  @Override
  public SymbolicExpression visitEnd(End n) {
    return null;
  }
}
