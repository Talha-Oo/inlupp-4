package org.ioopm.calculator.ast;

public class Conditional extends SymbolicExpression{
  private Variable identifier1;
  private Variable identifier2;
  private String operator;
  private Scope trueScope;
  private Scope falseScope;

  public Conditional(Variable identifier1, Variable identifier2, String operator, 
                  Scope trueScope, Scope falseScope) {

    this.identifier1 = identifier1;
    this.identifier2 = identifier2;
    this.operator = operator;
    this.trueScope = trueScope;
    this.falseScope = falseScope;
  }

  @Override 
  public SymbolicExpression accept(Visitor v)
  {
    return v.visitConditional(this);
  }

  public Variable getIdentifier1()
  {
    return identifier1;
  }

  public Variable getIdentifier2()
  {
    return identifier2;
  }

  public String getOperator()
  {
    return operator;
  }

  public Scope getTrueScope()
  {
    return trueScope;
  }

  public Scope getFalseScope()
  {
    return falseScope;
  }
}
