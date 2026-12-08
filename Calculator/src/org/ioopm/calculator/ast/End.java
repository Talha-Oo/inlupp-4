package org.ioopm.calculator.ast;

public class End extends Command {
    private static final End instance = new End();

    private End() {}

    public static End instance() {
        return instance;
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visitEnd(this);
    }
}