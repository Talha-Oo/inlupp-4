package org.ioopm.calculator.ast;
import java.util.List;

// Function
public class Sequence extends SymbolicExpression {
    private List<SymbolicExpression> expressions;

    public Sequence(List<SymbolicExpression> expressions){
        this.expressions = expressions;
    }

    public List<SymbolicExpression> getExpressions(){
        return expressions;
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visitSequence(this);
    }

}
