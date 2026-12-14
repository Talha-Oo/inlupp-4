
package org.ioopm.calculator.ast;

public class Conditional extends SymbolicExpression {
  private SymbolicExpression identifier1;
  private SymbolicExpression identifier2;
  private String operator;
  private Scope trueScope;
  private Scope falseScope;

  public Conditional(SymbolicExpression identifier1, SymbolicExpression identifier2, String operator,
                  Scope trueScope, Scope falseScope) {

    this.identifier1 = identifier1;
    this.identifier2 = identifier2;
    this.operator = operator;
    this.trueScope = trueScope;
    this.falseScope = falseScope;
  }

  @Override
  public SymbolicExpression accept(Visitor v) {
    return v.visitConditional(this);
  }

  public SymbolicExpression getIdentifier1() {
    return identifier1;
  }

  public SymbolicExpression getIdentifier2() {
    return identifier2;
  }

  public String getOperator() {
    return operator;
  }

  public Scope getTrueScope() {
    return trueScope;
  }
  

  public Scope getFalseScope() {
    return falseScope;
  }
}
