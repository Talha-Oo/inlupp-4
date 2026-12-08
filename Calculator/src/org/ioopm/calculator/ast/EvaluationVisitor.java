
package org.ioopm.calculator.ast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EvaluationVisitor implements Visitor {

    private EnvironmentStack env = null;
    private final Map<String, FunctionDeclaration> functions;

    public EvaluationVisitor() {
      this(new HashMap<>());
    }

    public EvaluationVisitor(Map<String, FunctionDeclaration> functions) {
        this.functions = functions;
    }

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
            throw new IllegalAssignmentException(
                "Error: cannot redefine named constant '" + rhs.toString() + "'"
            );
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
            return new Constant(-expr.getValue());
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

    private boolean performOperation(
        SymbolicExpression value1,
        String operator,
        SymbolicExpression value2
    ) {
        if (operator.equals("<")) {
            return value1.getValue() < value2.getValue();
        } else if (operator.equals(">")) {
            return value1.getValue() > value2.getValue();
        } else if (operator.equals("<=")) {
            return value1.getValue() <= value2.getValue();
        } else if (operator.equals(">=")) {
            return value1.getValue() >= value2.getValue();
        } else if (operator.equals("==")) {
            return value1.getValue() == value2.getValue();
        } else {
            throw new IllegalArgumentException("Unknown operator: " + operator);
        }
    }

    @Override
    public SymbolicExpression visitConditional(Conditional n) {
        SymbolicExpression identifier1 = n.getIdentifier1();
        SymbolicExpression identifier2 = n.getIdentifier2();

        SymbolicExpression value1 = identifier1.accept(this);
        SymbolicExpression value2 = identifier2.accept(this);

        if (!value1.isConstant() || !value2.isConstant()) {
            throw new FreeVariableException(
                "Error: conditional comparison requires both values to be defined"
            );
        }

        boolean result = performOperation(
            value1,
            n.getOperator(),
            value2
        );

        if (result) {
            return visitScope(n.getTrueScope());
        }

        return visitScope(n.getFalseScope());
    }

    @Override
    public SymbolicExpression visitSequence(Sequence n) {
        SymbolicExpression result = null;

        for (SymbolicExpression expression : n.getExpressions()) {
            result = expression.accept(this);
        }

        return result;
    }

    @Override
    public SymbolicExpression visitFunctionDeclaration(FunctionDeclaration n) {
        return n;
    }

    @Override
    public SymbolicExpression visitFunctionCall(FunctionCall n) {

        // Find the function
        FunctionDeclaration function = functions.get(n.getIdentifier());

        if (function == null) {
            throw new FreeVariableException(
                "Error: function '" + n.getIdentifier() + "' is not defined"
            );
        }

        List<String> parameters = function.getParameters();
        List<SymbolicExpression> arguments = n.getArguments();

        // Check the number of arguments
        if (parameters.size() != arguments.size()) {
            throw new FreeVariableException(
                "Error: incorrect number of arguments for function '"
                + n.getIdentifier() + "'"
            );
        }

        // Evaluate arguments in the current environment
        List<SymbolicExpression> values = new ArrayList<>();

        for (SymbolicExpression argument : arguments) {
            values.add(argument.accept(this));
        }

        // Create a new local environment
        this.env.pushEnvironment();

        try {
            // Bind parameters to argument values
            for (int i = 0; i < parameters.size(); i++) {
                Variable parameter = new Variable(parameters.get(i));
                this.env.put(parameter, values.get(i));
            }

            // Evaluate the function body
            return function.getBody().accept(this);

        } finally {
            // Remove the local environment
            this.env.popEnvironment();
        }
    }

    @Override
    public SymbolicExpression visitEnd(End n) {
        return n;
    }
}
