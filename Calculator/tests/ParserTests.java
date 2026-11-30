import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class ParserTests {
    static Parser parser;

    @BeforeAll
    public static void initParser() {
        parser = new Parser();
    }

    static SymbolicExpression parse(String input) {
        return parser.parse(input);
    }

    static void runTest(SymbolicExpression e) {
        String input = e.toString();
        SymbolicExpression result = parse(input);
        assertEquals(e, result);
    }

    static SymbolicExpression con(double d) {
        return new Constant(d);
    }

    static SymbolicExpression var(String s) {
        return new Variable(s);
    }

    static SymbolicExpression add(SymbolicExpression l, SymbolicExpression r) {
        return new Addition(l, r);
    }

    @Test
    void testConstant() {
        runTest(con(42.0));
        runTest(con(0.0));
        runTest(con(3.14159));
        runTest(con(-3.14159));
    }

    @Test
    void testVariable() {
        runTest(var("x"));
        runTest(var("xyz"));
        runTest(var("aVeryLongVariableNameThatNeverSeemsToEnd"));
    }

    @Test
    void testAddition() {
        runTest(add(con(1.0), con(2.0)));
        runTest(add(var("x"), con(2.0)));
        runTest(add(add(con(1.0), con(2.0)),
                    add(var("Three"), var("Four"))));
    }

    @Test
    void testParentheses() throws IOException {
        assertEquals(parse("(1)"), new Constant(1.0));
        assertEquals(parse("((1))"), new Constant(1.0));
        assertEquals(parse("(((1)))"), new Constant(1.0));
        assertEquals(parse("(((1 + 2) + 3) + 4)"),
                     add(add(add(con(1), con(2)), con(3)), con(4)));
        assertEquals(parse("(1 + (2 + (3 + 4)))"),
                     add(con(1), add(con(2), add(con(3), con(4)))));
        assertThrows(SyntaxErrorException.class, () -> {parse("(1 + ");});
    }
    // More tests...x
}