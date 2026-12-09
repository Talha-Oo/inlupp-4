package org.ioopm.calculator.ast;

public interface Visitor {
  public SymbolicExpression visitAddition(Addition n);

  public SymbolicExpression visitAssignment(Assignment n);

  public SymbolicExpression visitClear(Clear n);

  public SymbolicExpression visitConstant(Constant n);

  public SymbolicExpression visitCos(Cos n);

  public SymbolicExpression visitDivision(Division n);

  public SymbolicExpression visitExp(Exp n);

  public SymbolicExpression visitLog(Log n);

  public SymbolicExpression visitMultiplication(Multiplication n);

  public SymbolicExpression visitNegation(Negation n);

  public SymbolicExpression visitQuit(Quit n);

  public SymbolicExpression visitSin(Sin n);

  public SymbolicExpression visitSubtraction(Subtraction n);

  public SymbolicExpression visitVariable(Variable n);

  public SymbolicExpression visitVars(Vars n);
  
  public SymbolicExpression visitScope(Scope n);

  public SymbolicExpression visitConditional(Conditional n);

  public SymbolicExpression visitSequence(Sequence n);

  public SymbolicExpression visitFunctionDeclaration(FunctionDeclaration n);

  public SymbolicExpression visitFunctionCall(FunctionCall n);

  public SymbolicExpression visitEnd(End n);
}
