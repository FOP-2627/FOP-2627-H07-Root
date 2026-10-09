package h07;

import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.SpoonUtils;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import spoon.reflect.code.CtConditional;
import spoon.reflect.code.CtReturn;
import spoon.reflect.code.CtStatement;
import spoon.reflect.declaration.CtElement;
import spoon.reflect.declaration.CtMethod;
import spoon.reflect.declaration.CtType;
import spoon.reflect.visitor.Filter;

import java.util.List;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
public class CalculationsTest {

    private static final CtType<?> CT_TYPE = SpoonUtils.getType("h07.Calculations");

    private CtMethod<?> getMethod(String name) {
        Filter<CtElement> filter = e -> e instanceof CtMethod<?> m && m.getSimpleName().equals(name);
        return CT_TYPE.filterChildren(filter).first();
    }

    private void testTernaryOperator(String methodName) {
        CtMethod<?> method = getMethod(methodName);

        List<CtConditional<?>> ternaries = method.filterChildren(e -> e instanceof CtConditional<?>).list();

        assertEquals(1,
            ternaries.size(),
            emptyContext(),
            r -> "The ‘%s’ method must use an ternary operator!".formatted(methodName)
        );
    }

    private void testOneStatement(String methodName) {
        CtMethod<?> method = getMethod(methodName);

        List<CtStatement> statements = method.getBody().getStatements();
        Context ctx = contextBuilder()
            .add("Number of statements", statements.size())
            .build();

        assertTrue(
            statements.size() == 1 && statements.getFirst() instanceof CtReturn<?>,
            ctx,
            r -> "The method body of ‘%s’ must consist of exactly one return statement.".formatted(methodName)
        );
        if (statements.getFirst() instanceof CtReturn<?> ctReturn && ctReturn.getReturnedExpression().toString().contains("Student.crash")) {
            fail(emptyContext(), r -> "not implemented");
        }
    }

    // H7.1.1: n Fakultät
    @Test
    public void testFactorialCorrectResult() {
        try {
            long calc = Calculations.factorial(42);

            Context ctx = contextBuilder()
                .add("n", 42)
                .add("Expected ", 7538058755741581312L)
                .add("Actual", calc)
                .build();

            assertEquals(7538058755741581312L, calc, ctx, r -> "The factorial method does not return the correct result");
        } catch (Exception e) {
            fail(e, contextBuilder().add("Exception", e.getClass()).build(), r -> "factorial threw an unexpected exception");
        }
    }

    @Test
    public void testFactorialTernaryOperator() {
        testTernaryOperator("factorial");
    }

    @Test
    public void testFactorialOneStatement() {
        testOneStatement("factorial");
    }

    // H7.1.2: Exponentialfunktion
    @Test
    public void testApproxExpCorrectResult() {
        try {
            double calc = Calculations.approxExp(22,2);

            Context ctx = contextBuilder()
                .add("x", 22)
                .add("n", 2)
                .add("Expected ", 265.0)
                .add("Actual", calc)
                .build();

            assertEquals(265.0, calc, ctx, r -> "The approxE method does not return the correct result");
        } catch (Exception e) {
            fail(e, contextBuilder().add("Exception", e.getClass()).build(), r -> "approxE threw an unexpected exception");
        }
    }

    @Test
    public void testApproxExpTernaryOperator() {
        testTernaryOperator("approxExp");
    }

    @Test
    public void testApproxExpOneStatement() {
        testOneStatement("approxExp");
    }


    // H7.1.3: erweiterte Potenzfunktion
    @Test
    public void testExtendedPow(){
        try {
            double calc = Calculations.extendedPow(2,4,6);

            Context ctx = contextBuilder()
                .add("a", 22)
                .add("x", 4)
                .add("n", 6)
                .add("Expected ", 15.627001798794046)
                .add("Actual", calc)
                .build();

            assertEquals(15.627001798794046, calc, ctx, r -> "The extendedPow method does not return the correct result");
        } catch (Exception e) {
            fail(e, contextBuilder().add("Exception", e.getClass()).build(), r -> "extendedPow threw an unexpected exception");
        }
    }
}
