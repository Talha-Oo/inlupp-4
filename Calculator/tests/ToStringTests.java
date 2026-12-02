import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.*;
import org.junit.jupiter.api.*;

public class ToStringTests {
  static Environment vars;
  static CalculatorParser parser;

  @BeforeEach
  void setUp() {
    vars = new Environment();
    parser = new CalculatorParser();
  }

  private SymbolicExpression parse(String input) throws IOException {
    return parser.parse(input, vars);
  }

  private void test(SymbolicExpression original) throws IOException {
    String expression = original.toString();
    System.out.println("INPUT: " + expression);
    
    SymbolicExpression parsed = parse(expression);
    assertEquals(original, parsed);
  }

  @Test
  void testRoundTripConstant() throws IOException {
    test(new Constant(42.0));
  }

  @Test
  void testRoundTripVariable() throws IOException {
    test(new Variable("x"));
  }

  @Test
  void testRoundTripNamedConstant() throws IOException {
    test(new NamedConstant("pi", Math.PI));
  }

  // UNARY EXPRESSIONS
  @Test
  void testRoundTripNegation() throws IOException {
    test(new Negation(new Constant(5.0)));
  }

  @Test
  void testRoundTripSin() throws IOException {
    test(new Sin(new Constant(5.0)));
  }

  @Test
  void testRoundTripCos() throws IOException {
    test(new Cos(new Constant(5.0)));
  }

  @Test
  void testRoundTripExp() throws IOException {
    test(new Exp(new Constant(5.0)));
  }

  @Test
  void testRoundTripLog() throws IOException {
    test(new Log(new Constant(5.0)));
  }

  // BINARY EXPR
  @Test
  void testRoundTripAddition() throws IOException {
    test(new Addition(new Constant(2.0), new Constant(3.0)));
  }

  @Test
  void testRoundTripSubtraction() throws IOException {
    test(new Subtraction(new Constant(5.0), new Constant(3.0)));
  }

  @Test
  void testRoundTripMultiplication() throws IOException {
    test(new Multiplication(new Constant(2.0), new Constant(3.0)));
  }

  @Test
  void testRoundTripDivision() throws IOException {
    test(new Division(new Constant(6.0), new Constant(2.0)));
  }

  // NESTED
  @Test
  void testRoundTripNestedExpression() throws IOException {
    SymbolicExpression original = new Addition(
        new Constant(2.0),
        new Multiplication(new Constant(3.0), new Constant(4.0)));

    test(original);
  }

  @Test
  void testRoundTripNestedUnaryExpression() throws IOException {
    SymbolicExpression original = new Sin(
        new Addition(new Constant(2.0), new Constant(3.0)));

    test(original);
  }

  @Test
  void testRoundTripNestedUnaryAndBinaryExpression() throws IOException {
    SymbolicExpression original = new Addition(
        new Negation(new Variable("x")),
        new Multiplication(new Constant(3.0), new Variable("y")));

    test(original);
  }
}
