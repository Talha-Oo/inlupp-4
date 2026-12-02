import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.*;
import org.junit.jupiter.api.*;

public class ParserTests {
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


  @Test
  void testParseConstant() throws IOException {
    assertEquals(new Constant(42.0), parse("42.0"));
  }

  @Test
  void testParseVariable() throws IOException {
    assertEquals(new Variable("x"), parse("x"));
  }

  @Test
  void testParseNamedConstant() throws IOException {
    assertEquals(new NamedConstant("pi", Math.PI), parse("pi"));
  }

  // UNARY EXPRESSIONS

  @Test
  void testParseNegation() throws IOException {
    assertEquals(
        new Negation(new Constant(5.0)),
        parse("-5"));
  }

  @Test
  void testParseNegFunction() throws IOException {
    assertEquals(
        new Negation(new Constant(5.0)),
        parse("Neg 5"));
  }

  @Test
  void testParseSin() throws IOException {
    assertEquals(
        new Sin(new Constant(0.0)),
        parse("Sin 0"));
  }

  @Test
  void testParseCos() throws IOException {
    assertEquals(
        new Cos(new Constant(0.0)),
        parse("Cos 0"));
  }

  @Test
  void testParseExp() throws IOException {
    assertEquals(
        new Exp(new Constant(0.0)),
        parse("Exp 0"));
  }

  @Test
  void testParseLog() throws IOException {
    assertEquals(
        new Log(new Constant(1.0)),
        parse("Log 1"));
  }

  @Test
  void testParseNestedNegation() throws IOException {
    assertEquals(
        new Negation(
            new Negation(
                new Negation(new Variable("x")))),
        parse("- - - x"));
  }


  // BINARY EXPRESSIONS
  @Test
  void testParseAddition() throws IOException {
    assertEquals(
        new Addition(new Constant(2.0), new Constant(3.0)),
        parse("2 + 3"));
  }

  @Test
  void testParseSubtraction() throws IOException {
    assertEquals(
        new Subtraction(new Constant(5.0), new Constant(3.0)),
        parse("5 - 3"));
  }

  @Test
  void testParseMultiplication() throws IOException {
    assertEquals(
        new Multiplication(new Constant(2.0), new Constant(3.0)),
        parse("2 * 3"));
  }

  @Test
  void testParseDivision() throws IOException {
    assertEquals(
        new Division(new Constant(6.0), new Constant(2.0)),
        parse("6 / 2"));
  }

  // MIXING EM
  @Test
  void testParseMultiplicationBeforeAddition() throws IOException {
    assertEquals(
        new Addition(
            new Constant(2.0),
            new Multiplication(new Constant(3.0), new Constant(4.0))),
        parse("2 + 3 * 4"));
  }

  @Test
  void testParseParentheses() throws IOException {
    assertEquals(
        new Multiplication(
            new Addition(new Constant(2.0), new Constant(3.0)),
            new Constant(4.0)),
        parse("(2 + 3) * 4"));
  }

  // NESTED EXPRESSIONS
  @Test
  void testParseUnaryInsideBinary() throws IOException {
    assertEquals(
        new Addition(
            new Sin(new Constant(0.0)),
            new Constant(5.0)),
        parse("Sin 0 + 5"));
  }

  @Test
  void testParseBinaryInsideUnary() throws IOException {
    assertEquals(
        new Sin(
            new Addition(new Constant(2.0), new Constant(3.0))),
        parse("Sin (2 + 3)"));
  }

  // ASSIGNMENTS
  @Test
  void testParseAssignment() throws IOException {
    assertEquals(
        new Assignment(new Constant(42.0), new Variable("x")),
        parse("42 = x"));
  }

  @Test
  void testParseAssignmentWithExpression() throws IOException {
    assertEquals(
        new Assignment(
            new Addition(new Constant(2.0), new Constant(3.0)),
            new Variable("x")),
        parse("2 + 3 = x"));
  }

  // COMMANDS
  @Test
  void testParseQuit() throws IOException {
    assertEquals(Quit.instance(), parse("Quit"));
  }

  @Test
  void testParseClear() throws IOException {
    assertEquals(Clear.instance(), parse("Clear"));
  }

  @Test
  void testParseVars() throws IOException {
    assertEquals(Vars.instance(), parse("Vars"));
  }

  // NEGATIVE TESTS
  @Test
  void testParseEmptyInput() {
    assertThrows(SyntaxErrorException.class, () -> {
      parse("");
    });
  }

  @Test
  void testParseIncompleteAddition() {
    assertThrows(SyntaxErrorException.class, () -> {
      parse("1 +");
    });
  }

  @Test
  void testParseMissingParenthesis() {
    assertThrows(SyntaxErrorException.class, () -> {
      parse("(1 + 2");
    });
  }

  @Test
  void testParseUnexpectedClosingParenthesis() {
    assertThrows(SyntaxErrorException.class, () -> {
      parse("1 + 2)");
    });
  }

  @Test
  void testParseInvalidAssignment() {
    assertThrows(SyntaxErrorException.class, () -> {
      parse("1 = 2");
    });
  }

  @Test
  void testParseAssignmentWithoutVariable() {
    assertThrows(SyntaxErrorException.class, () -> {
      parse("1 =");
    });
  }

  @Test
  void testParseInvalidAssignmentToAns() {
    assertThrows(SyntaxErrorException.class, () -> {
      parse("1 = ans");
    });
  }

  @Test
  void testParseInvalidAssignmentToCommand() {
    assertThrows(IllegalExpressionException.class, () -> {
      parse("1 = Quit");
    });
  }
}
