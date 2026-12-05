package org.ioopm.calculator.ast;

public class Scope extends SymbolicExpression {

    private SymbolicExpression expression;

    /**
     * Creates a scope containing the specified expression.
     *
     * @param expression the expression inside the scope
     */
    public Scope(SymbolicExpression expression) {
        this.expression = expression;
    }

    /**
     * Returns the expression contained in this scope.
     *
     * @return the expression inside the scope
     */
    public SymbolicExpression getExpression() {
        return expression;
    }

    /**
     * Accepts a visitor to visit this scope.
     *
     * @param v the visitor
     * @return the result of visiting this scope
     */
    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visitScope(this);
    }

    /**
     * Returns a string representation of this scope.
     *
     * @return the expression surrounded by curly brackets
     */
    @Override
    public String toString() {
        return "{" + expression.toString() + "}";
    }
}