package org.ioopm.calculator.ast;

import java.util.List;

// Function
public class FunctionDeclaration extends SymbolicExpression {
    private String name;
    private List<String> parameters;
    private Sequence body;

    public FunctionDeclaration(String name, List<String> parameters, Sequence body) {
        this.name = name;
        this.parameters = parameters;
        this.body = body;
    }

    public String getName() {
        return name;
    }

    public List<String> getParameters() {
        return parameters;
    }

    public Sequence getBody() {
        return body;
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visitFunctionDeclaration(this);
    }
}