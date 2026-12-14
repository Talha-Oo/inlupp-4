package org.ioopm.calculator.ast;

import java.util.List;

// Function
public class FunctionCall extends SymbolicExpression {

    private String identifier;
    private List<SymbolicExpression> arguments;

    public FunctionCall(String identifier, List<SymbolicExpression> arguments) {
        this.identifier = identifier;
        this.arguments = arguments;
    }

    public String getIdentifier() {
        return identifier;
    }

    public List<SymbolicExpression> getArguments() {
        return arguments;
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visitFunctionCall(this);
    }
}