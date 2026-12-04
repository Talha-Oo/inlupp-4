package org.ioopm.calculator.ast;

public class EvaluationVisitor implements Visitor {
  private Environment env = null;

  public SymbolicExpression evaluate(SymbolicExpression topLevel, Environment env) {
    this.env = env;
    return topLevel.accept(this);
  }

  public SymbolicExpression visitAddition(Addition n) {
    SymbolicExpression lhs = n.getLhs().accept(this);
    SymbolicExpression rhs = n.getRhs().accept(this);

    if (lhs.isConstant() && rhs.isConstant()) {
      return new Constant(lhs.getValue() + rhs.getValue());
    } else {
      return new Addition(lhs, rhs);
    }
  }

  public SymbolicExpression visitAssignment(Assignment n) {
    SymbolicExpression lhs = n.getLhs().accept(this);
    SymbolicExpression rhs = n.getRhs();

    if (rhs.isNamedConstant()) {
      throw new IllegalAssignmentException("Error: cannot redefine named constant '" + rhs.toString() + "'");
    }

    Variable var = (Variable) rhs;

    this.env.put(var, lhs);
    return lhs;
  }

  public SymbolicExpression visitClear(Clear n) {
    return n;
  }

  public SymbolicExpression visitConstant(Constant n) {
    return n;
  }

  public SymbolicExpression visitCos(Cos n) {
    SymbolicExpression expr = n.getExpr().accept(this);

    if (expr.isConstant()) {
      return new Constant(Math.cos(expr.getValue()));
    } else {
      return new Cos(expr);
    }
  }

  public SymbolicExpression visitDivision(Division n) {
    SymbolicExpression lhs = n.getLhs().accept(this);
    SymbolicExpression rhs = n.getRhs().accept(this);

    if (lhs.isConstant() && rhs.isConstant()) {
      return new Constant(lhs.getValue() / rhs.getValue());
    } else {
      return new Division(lhs, rhs);
    }
  }

  public SymbolicExpression visitExp(Exp n) {

    SymbolicExpression expr = n.getExpr().accept(this);

    if (expr.isConstant()) {
      return new Constant(Math.exp(expr.getValue()));
    } else {
      return new Exp(expr);
    }

  }

  public SymbolicExpression visitLog(Log n) {
    SymbolicExpression expr = n.getExpr().accept(this);

    if (expr.isConstant()) {
      return new Constant(Math.log(expr.getValue()));
    } else {
      return new Log(expr);
    }
  }

  public SymbolicExpression visitMultiplication(Multiplication n) {
    SymbolicExpression lhs = n.getLhs().accept(this);
    SymbolicExpression rhs = n.getRhs().accept(this);

    if (lhs.isConstant() && rhs.isConstant()) {
      return new Constant(lhs.getValue() * rhs.getValue());
    } else {
      return new Multiplication(lhs, rhs);
    }
  }

  public SymbolicExpression visitNegation(Negation n) {
    SymbolicExpression expr = n.getExpr().accept(this);

    if (expr.isConstant()) {
      return new Constant(-(expr.getValue()));
    } else {
      return new Negation(expr);
    }
  }

  public SymbolicExpression visitQuit(Quit n) {
    return n;
  }

  public SymbolicExpression visitSin(Sin n) {
    SymbolicExpression expr = n.getExpr().accept(this);

    if (expr.isConstant()) {
      return new Constant(Math.sin(expr.getValue()));
    } else {
      return new Sin(expr);
    }
  }

  public SymbolicExpression visitSubtraction(Subtraction n) {
    SymbolicExpression lhs = n.getLhs().accept(this);
    SymbolicExpression rhs = n.getRhs().accept(this);

    if (lhs.isConstant() && rhs.isConstant()) {
      return new Constant(lhs.getValue() - rhs.getValue());
    } else {
      return new Subtraction(lhs, rhs);
    }
  }

  public SymbolicExpression visitVariable(Variable n) {
    SymbolicExpression value = this.env.get(n);
    if (value != null) {
      return value;
    }

    return n;
  }

  public SymbolicExpression visitVars(Vars n) {
    return n;
  }
}
