package org.ioopm.calculator.ast;

import java.util.ArrayList;

public class ReassignmentChecker implements Visitor {

  final ArrayList<Variable> assignedVars = new ArrayList<>();

  public boolean check(SymbolicExpression topLevel) {
    try {
      topLevel.accept(this);

      assignedVars.clear();
      return true;
    } catch (IllegalAssignmentException e) {
      System.out.println("Error, trying to reassign the variable " + e.getMessage() +
          " twice in the same expression");

      System.out.println("  ");

      assignedVars.clear();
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
    SymbolicExpression lhs = a.getLhs();
    SymbolicExpression rhs = a.getRhs();

    lhs.accept(this);
    rhs.accept(this);

    Variable var = (Variable) rhs;
    for (Variable curr : assignedVars) {
      if (var.equals(curr)) {
        throw new IllegalAssignmentException(var.toString());
      }
    }

    assignedVars.add(var);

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

  // When entering a scope, save the current assignments.
  // Restore them when leaving the scope so assignments inside it
  // do not affect the surrounding scope.
  @Override
  public SymbolicExpression visitScope(Scope n) {
    ArrayList<Variable> previousAssignedVars = new ArrayList<>(assignedVars);

    assignedVars.clear();
    
    try {
      n.getExpression().accept(this);
    } finally {
      assignedVars.clear();
      assignedVars.addAll(previousAssignedVars);
    }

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
