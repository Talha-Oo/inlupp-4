package org.ioopm.calculator.ast;

public class NamedConstantChecker implements Visitor {

  public boolean check(SymbolicExpression topLevel) {
    try {
      topLevel.accept(this);
      return true;
    } catch (IllegalAssignmentException e) {
      System.out.println("Error, assignments to named constants:");
      System.out.println("  "  + e.getMessage());
      System.out.println("  ");
      return false;
    }
  }

  @Override
  public SymbolicExpression visitAddition(Addition n) {
    n.getLhs().accept(this);
    n.getRhs().accept(this);
    return null; // We never read the result, so we can return whatever
  }

  // When we hit an assignment, make sure to check!
  @Override
  public SymbolicExpression visitAssignment(Assignment a) {
    a.getLhs().accept(this);
    a.getRhs().accept(this);
    if (a.getRhs().isNamedConstant()) { // or maybe you used just isConstant
      throw new IllegalAssignmentException(a.toString());
    }
    return null;
  }

  @Override
  public SymbolicExpression visitClear(Clear n) {
    return null;
  }

  @Override
  public SymbolicExpression visitConstant(Constant n) {
    return null;
  }

  @Override
  public SymbolicExpression visitCos(Cos n) {
    n.getExpr().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitDivision(Division n) {
    n.getLhs().accept(this);
    n.getRhs().accept(this);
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
  public SymbolicExpression visitMultiplication(Multiplication n) {
    n.getLhs().accept(this);
    n.getRhs().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitNegation(Negation n) {
    n.getExpr().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitQuit(Quit n) {
    return null;
  }

  @Override
  public SymbolicExpression visitSin(Sin n) {
    n.getExpr().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitSubtraction(Subtraction n) {
    n.getLhs().accept(this);
    n.getRhs().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitVariable(Variable n) {
    return null;
  }

  @Override
  public SymbolicExpression visitVars(Vars n) {
    return null;
  }

  // Check the expression inside the scope for assignments to named constants.
  @Override
  public SymbolicExpression visitScope(Scope n) {
    n.getExpression().accept(this);
    return null;
  }

  @Override
  public SymbolicExpression visitConditional(Conditional n) {
    n.getTrueScope().accept(this);
    n.getFalseScope().accept(this);
    
    return null;
  }

  @Override
  public SymbolicExpression visitSequence(Sequence n) {
    for (SymbolicExpression expression : n.getExpressions()) {
        expression.accept(this);
    }

    return n;
  }

  @Override
  public SymbolicExpression visitFunctionDeclaration(FunctionDeclaration n) {
    n.getBody().accept(this);
    return n;
  }

  @Override
  public SymbolicExpression visitFunctionCall(FunctionCall n) {
    return n;
  }

  @Override
  public SymbolicExpression visitEnd(End n) {
    return n;
  }
}
