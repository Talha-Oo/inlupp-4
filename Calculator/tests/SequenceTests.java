import static org.junit.jupiter.api.Assertions.*;

import org.ioopm.calculator.ast.*;

import org.junit.jupiter.api.*;
import java.util.List;


public class SequenceTests {

    @Test
    void testSequence() {
        Sequence sequence = new Sequence(List.of(
            new Constant(5),
            new Constant(7)
        ));

        EvaluationVisitor evaluator = new EvaluationVisitor();
        SymbolicExpression result = evaluator.evaluate(sequence, new Environment());

        assertEquals(7.0, result.getValue());
    }
}