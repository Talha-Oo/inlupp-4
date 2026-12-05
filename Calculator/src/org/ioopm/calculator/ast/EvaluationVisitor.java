package org.ioopm.calculator.ast;

public class EvaluationVisitor implements Visitor {
  private EnvironmentStack env = null;

  public SymbolicExpression evaluate(SymbolicExpression topLevel, Environment env) {
    this.env = new EnvironmentStack(env);
    return topLevel.accept(this);
  }

  @Override
  public SymbolicExpression visitAddition(Addition n) {
    SymbolicExpression lhs = n.getLhs().accept(this);
    SymbolicExpression rhs = n.getRhs().accept(this);

    if (lhs.isConstant() && rhs.isConstant()) {
      return new Constant(lhs.getValue() + rhs.getValue());
    } else {
      return new Addition(lhs, rhs);
    }
  }

  @Override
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

  @Override
  public SymbolicExpression visitClear(Clear n) {
    return n;
  }

  @Override
  public SymbolicExpression visitConstant(Constant n) {
    return n;
  }

  @Override
  public SymbolicExpression visitCos(Cos n) {
    SymbolicExpression expr = n.getExpr().accept(this);

    if (expr.isConstant()) {
      return new Constant(Math.cos(expr.getValue()));
    } else {
      return new Cos(expr);
    }
  }

  @Override
  public SymbolicExpression visitDivision(Division n) {
    SymbolicExpression lhs = n.getLhs().accept(this);
    SymbolicExpression rhs = n.getRhs().accept(this);

    if (lhs.isConstant() && rhs.isConstant()) {
      return new Constant(lhs.getValue() / rhs.getValue());
    } else {
      return new Division(lhs, rhs);
    }
  }

  @Override
  public SymbolicExpression visitExp(Exp n) {

    SymbolicExpression expr = n.getExpr().accept(this);

    if (expr.isConstant()) {
      return new Constant(Math.exp(expr.getValue()));
    } else {
      return new Exp(expr);
    }

  }

  @Override
  public SymbolicExpression visitLog(Log n) {
    SymbolicExpression expr = n.getExpr().accept(this);

    if (expr.isConstant()) {
      return new Constant(Math.log(expr.getValue()));
    } else {
      return new Log(expr);
    }
  }

  @Override
  public SymbolicExpression visitMultiplication(Multiplication n) {
    SymbolicExpression lhs = n.getLhs().accept(this);
    SymbolicExpression rhs = n.getRhs().accept(this);

    if (lhs.isConstant() && rhs.isConstant()) {
      return new Constant(lhs.getValue() * rhs.getValue());
    } else {
      return new Multiplication(lhs, rhs);
    }
  }

  @Override
  public SymbolicExpression visitNegation(Negation n) {
    SymbolicExpression expr = n.getExpr().accept(this);

    if (expr.isConstant()) {
      return new Constant(-(expr.getValue()));
    } else {
      return new Negation(expr);
    }
  }

  @Override
  public SymbolicExpression visitQuit(Quit n) {
    return n;
  }

  @Override
  public SymbolicExpression visitSin(Sin n) {
    SymbolicExpression expr = n.getExpr().accept(this);

    if (expr.isConstant()) {
      return new Constant(Math.sin(expr.getValue()));
    } else {
      return new Sin(expr);
    }
  }

  @Override
  public SymbolicExpression visitSubtraction(Subtraction n) {
    SymbolicExpression lhs = n.getLhs().accept(this);
    SymbolicExpression rhs = n.getRhs().accept(this);

    if (lhs.isConstant() && rhs.isConstant()) {
      return new Constant(lhs.getValue() - rhs.getValue());
    } else {
      return new Subtraction(lhs, rhs);
    }
  }

  @Override
  public SymbolicExpression visitVariable(Variable n) {
    SymbolicExpression value = this.env.get(n);
    if (value != null) {
      return value;
    }

    return n;
  }

  @Override
  public SymbolicExpression visitVars(Vars n) {
    return n;
  }

  @Override
  public SymbolicExpression visitScope(Scope n) {
    this.env.pushEnvironment();

      try {
        return n.getExpression().accept(this);
      } finally {
        this.env.popEnvironment();
      }
  }
  @Override
  public SymbolicExpression visitNamedConstant(NamedConstant namedConstant) {
    return namedConstant;
  }
}
