package org.ioopm.calculator.parser;

import org.ioopm.calculator.ast.*;

import java.io.StreamTokenizer;
import java.io.StringReader;
import java.io.IOException;

import java.util.*;

/**
 * Represents the parsing of strings into valid expressions defined in the AST.
 */
public class CalculatorParser {
    private StreamTokenizer st;
    private static char MULTIPLY = '*';
    private static char ADDITION = '+';
    private static char SUBTRACTION = '-';
    private static char DIVISION = '/';
    private static String NEG = "Neg";
    private static char NEGATION = '-';
    private static String SIN = "Sin";
    private static String COS = "Cos";
    private static String LOG = "Log";
    private static String EXP = "Exp";
    private static char ASSIGNMENT = '=';
    private static String IF = "if";

    // Reserved names that cannot be used as variable names.
    private final ArrayList<String> unallowedVars = new ArrayList<String>(Arrays.asList(
            "Quit",
            "Vars",
            "Clear",
            "Sin",
            "Cos",
            "Log",
            "Exp",
            "Neg",
            "if",
            "else",
            "function",
            "end"));

    /**
     * Parses an input string into a symbolic expression.
     * 
     * @param inputString the input string to parse
     * @param vars        the environment containing the variables
     * @return the parsed symbolic expression
     * @throws IOException if reading the next token fails
     */
    public SymbolicExpression parse(String inputString, Environment vars) throws IOException {
        this.st = new StreamTokenizer(new StringReader(inputString)); // Read tokens from the input string.
        this.st.ordinaryChar('-');
        this.st.ordinaryChar('/');
        this.st.eolIsSignificant(true);
        SymbolicExpression result = statement(); // Parse the statement.
        return result; // Return the parsed expression.
    }

    /**
     * Determines whether the input is a command or an assignment.
     * 
     * @return the parsed symbolic expression
     * @throws IOException          if reading the next token fails
     * @throws SyntaxErrorException if the input is not a valid expression
     */
    private SymbolicExpression statement() throws IOException {
        SymbolicExpression result;
        this.st.nextToken(); // Read the next token.
        if (this.st.ttype == StreamTokenizer.TT_EOF) {
            throw new SyntaxErrorException("Error: Expected an expression");
        }

        if (this.st.ttype == StreamTokenizer.TT_WORD) {
            if (this.st.sval.equals("Quit") || this.st.sval.equals("Vars") || this.st.sval.equals("Clear")) {
                result = command();
            } else {
                result = assignment(); // Parse the assignment.
            }
        } else {
            result = assignment(); // Parse an expression that does not start with a command.
        }

        if (this.st.nextToken() != StreamTokenizer.TT_EOF) { // Ensure that no input remains.
            if (this.st.ttype == StreamTokenizer.TT_WORD) {
                throw new SyntaxErrorException("Error: Unexpected '" + this.st.sval + "'");
            } else {
                throw new SyntaxErrorException("Error: Unexpected '" + String.valueOf((char) this.st.ttype) + "'");
            }
        }
        return result;
    }

    /**
     * Creates the command represented by the current token.
     * 
     * @return the corresponding command
     * @throws IOException if reading the next token fails
     */
    private SymbolicExpression command() throws IOException {
        if (this.st.sval.equals("Quit")) {
            return Quit.instance();
        } else if (this.st.sval.equals("Clear")) {
            return Clear.instance();
        } else {
            return Vars.instance();
        }
    }

    /**
     * Parses an assignment and its right-hand side.
     * 
     * @return the parsed symbolic expression
     * @throws IOException          if reading the next token fails
     * @throws SyntaxErrorException if the assignment uses an invalid variable name
     */
    private SymbolicExpression assignment() throws IOException {
        SymbolicExpression result = expression();
        this.st.nextToken();
        while (this.st.ttype == ASSIGNMENT) {
            this.st.nextToken();
            if (this.st.ttype == StreamTokenizer.TT_NUMBER) {
                throw new SyntaxErrorException("Error: Numbers cannot be used as a variable name");
            } else if (this.st.ttype != StreamTokenizer.TT_WORD) {
                throw new SyntaxErrorException("Error: Not a valid assignment of a variable");
            } else {
                if (this.st.sval.equals("ans")) {
                    throw new SyntaxErrorException("Error: ans cannot be redefined");
                }
                SymbolicExpression key = identifier();
                result = new Assignment(result, key);
            }
            this.st.nextToken();
        }
        this.st.pushBack();
        return result;
    }

    /**
     * Parses the current token as a valid identifier.
     * 
     * @return a named constant or a variable
     * @throws IOException                if reading the next token fails
     * @throws IllegalExpressionException if the identifier is reserved
     */
    private SymbolicExpression identifier() throws IOException {
        SymbolicExpression result;

        if (this.unallowedVars.contains(this.st.sval)) {
            throw new IllegalExpressionException("Error: cannot redefine " + this.st.sval);
        }

        if (Constants.namedConstants.containsKey(this.st.sval)) {
            result = new NamedConstant(st.sval, Constants.namedConstants.get(st.sval));
        } else {
            result = new Variable(this.st.sval);
        }
        return result;
    }

    /**
     * Parses addition and subtraction expressions.
     * 
     * @return the parsed expression
     * @throws IOException if reading the next token fails
     */
    private SymbolicExpression expression() throws IOException {
        SymbolicExpression result = term();
        this.st.nextToken();
        while (this.st.ttype == ADDITION || this.st.ttype == SUBTRACTION) {
            int operation = st.ttype;
            this.st.nextToken();
            if (operation == ADDITION) {
                result = new Addition(result, term());
            } else {
                result = new Subtraction(result, term());
            }
            this.st.nextToken();
        }
        this.st.pushBack();
        return result;
    }

    /**
     * Parses multiplication and division expressions.
     * 
     * @return the parsed expression
     * @throws IOException if reading the next token fails
     */
    private SymbolicExpression term() throws IOException {
        SymbolicExpression result = primary();
        this.st.nextToken();
        while (this.st.ttype == MULTIPLY || this.st.ttype == DIVISION) {
            int operation = st.ttype;
            this.st.nextToken();

            if (operation == MULTIPLY) {
                result = new Multiplication(result, primary());
            } else {
                result = new Division(result, primary());
            }
            this.st.nextToken();
        }
        this.st.pushBack();
        return result;
    }

    private SymbolicExpression conditional() throws IOException {
        this.st.nextToken();

        if (this.st.ttype != StreamTokenizer.TT_WORD) {
            throw new SyntaxErrorException("Expected an identifier after 'if'");
        }

        SymbolicExpression identifier1 = identifier();

        this.st.nextToken();

        String operator;
        if (this.st.ttype == '<' || this.st.ttype == '>') {
            operator = String.valueOf((char) this.st.ttype);

            this.st.nextToken();
            if (this.st.ttype == '=') {
                operator += "=";
            } else {
                this.st.pushBack();
            }
        } else if (this.st.ttype == '=') {
            this.st.nextToken();
            if (this.st.ttype != '=') {
                throw new SyntaxErrorException("Expected '=='");
            }
            operator = "==";
        } else {
            throw new SyntaxErrorException("Expected a comparison operator");
        }

        this.st.nextToken();

        if (this.st.ttype != StreamTokenizer.TT_WORD) {
            throw new SyntaxErrorException("Expected a second identifier");
        }

        SymbolicExpression identifier2 = identifier();

        this.st.nextToken();

        if (this.st.ttype != '{') {
            throw new SyntaxErrorException("Expected '{' after the condition");
        }

        SymbolicExpression trueScope = primary();

        // Expect the else keyword
        this.st.nextToken();

        if (this.st.ttype != StreamTokenizer.TT_WORD || !this.st.sval.equals("else")) {
            throw new SyntaxErrorException("Expected 'else'");
        }

        // Parse the false scope
        this.st.nextToken();

        if (this.st.ttype != '{') {
            throw new SyntaxErrorException("Expected '{' after 'else'");
        }

        SymbolicExpression falseScope = primary();

        return new Conditional(
                (Variable) identifier1,
                (Variable) identifier2,
                operator,
                (Scope) trueScope,
                (Scope) falseScope);
    }

    /**
     * Parses a primary expression, such as a scope, parenthesized
     * expression, unary operation, number, or identifier.
     * 
     * @return the parsed symbolic expression
     * @throws IOException          if reading the next token fails
     * @throws SyntaxErrorException if a closing parenthesis or brace is missing
     */
    private SymbolicExpression primary() throws IOException {
        SymbolicExpression result;

        if (this.st.ttype == '{') {
            this.st.nextToken();
            result = new Scope(assignment());

            if (this.st.nextToken() != '}') {
                throw new SyntaxErrorException("expected '}'");
            }
        } else if (this.st.ttype == '(') {
            this.st.nextToken();
            result = assignment();

            if (this.st.nextToken() != ')') {
                throw new SyntaxErrorException("expected ')'");
            }
        } else if (this.st.ttype == NEGATION) {
            result = unary();
        } else if (this.st.ttype == StreamTokenizer.TT_WORD) {
            if (this.st.sval.equals(IF)) {
                result = conditional();
            } else if (this.st.sval.equals(SIN) ||
                    this.st.sval.equals(COS) ||
                    this.st.sval.equals(EXP) ||
                    this.st.sval.equals(NEG) ||
                    this.st.sval.equals(LOG)) {
                result = unary();
            } else {
                result = identifier();
            }
        } else {
            this.st.pushBack();
            result = number();
        }

        return result;
    }

    /**
     * Parses a unary operation and its operand.
     * 
     * @return the parsed expression
     * @throws IOException if reading the next token fails
     */
    private SymbolicExpression unary() throws IOException {
        SymbolicExpression result;
        int operationNeg = st.ttype;
        String operation = st.sval;
        this.st.nextToken();
        if (operationNeg == NEGATION || operation.equals(NEG)) {
            result = new Negation(primary());
        } else if (operation.equals(SIN)) {
            result = new Sin(primary());
        } else if (operation.equals(COS)) {
            result = new Cos(primary());
        } else if (operation.equals(LOG)) {
            result = new Log(primary());
        } else {
            result = new Exp(primary());
        }
        return result;
    }

    /**
     * Parses a number from the current input.
     * 
     * @return the parsed symbolic expression
     * @throws IOException          if reading the next token fails
     * @throws SyntaxErrorException if the next token is not a number
     */
    private SymbolicExpression number() throws IOException {
        this.st.nextToken();
        if (this.st.ttype == StreamTokenizer.TT_NUMBER) {
            return new Constant(this.st.nval);
        } else {
            throw new SyntaxErrorException("Error: Expected number");
        }
    }
}