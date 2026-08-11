package h07;

import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.SpoonUtils;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import spoon.reflect.code.CtInvocation;
import spoon.reflect.code.CtLoop;
import spoon.reflect.declaration.CtElement;
import spoon.reflect.declaration.CtMethod;
import spoon.reflect.declaration.CtType;
import spoon.reflect.visitor.Filter;
import spoon.reflect.visitor.filter.TypeFilter;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;


@TestForSubmission
public class BigNumberTest {

    private static final CtType<?> CT_TYPE = SpoonUtils.getType("h07.BigNumber");

    private CtMethod<?> getMethod(String name) {
        Filter<CtElement> filter = e -> e instanceof CtMethod<?> m && m.getSimpleName().equals(name);
        return CT_TYPE.filterChildren(filter).first();
    }

    private void testNoLoopsInCallTree(CtMethod<?> method, Set<CtMethod<?>> checkedMethods) {
        if (!checkedMethods.add(method)) {
            return;
        }

        List<CtLoop> loops = method.filterChildren(
            new TypeFilter<>(CtLoop.class)
        ).list();

        Context ctx = contextBuilder()
            .add("Method", method.getSimpleName())
            .add("Number of loops found", loops.size())
            .build();

        assertEquals(
            0,
            loops.size(),
            ctx,
            r -> "The ‘%s’ method is not strictly recursive!"
                .formatted(method.getSimpleName())
        );

        method.filterChildren(
            new TypeFilter<>(spoon.reflect.code.CtInvocation.class)
        ).forEach(element -> {
            spoon.reflect.code.CtInvocation<?> invocation =
                (spoon.reflect.code.CtInvocation<?>) element;

            CtMethod<?> calledMethod =
                (CtMethod<?>) invocation.getExecutable().getDeclaration();

            if (calledMethod != null
                && calledMethod.getDeclaringType() == CT_TYPE) {

                testNoLoopsInCallTree(calledMethod, checkedMethods);
            }
        });
    }

    private void testNoRecursionInCallTree(CtMethod<?> method, Set<CtMethod<?>> currentPath) {
        if (!currentPath.add(method)) {
            fail(emptyContext(), r -> "The ‘%s’ method is not strictly iterative!".formatted(method.getSimpleName()));
        }

        method.filterChildren(
            new TypeFilter<>(CtInvocation.class)
        ).forEach(element -> {
            CtInvocation<?> invocation =
                (CtInvocation<?>) element;

            CtMethod<?> calledMethod =
                (CtMethod<?>) invocation.getExecutable().getDeclaration();

            if (calledMethod != null
                && calledMethod.getDeclaringType() == CT_TYPE) {

                testNoRecursionInCallTree(calledMethod, currentPath);
            }
        });

        currentPath.remove(method);
    }


    // H7.2.1: Addition rekursiv
    @Test
    public void testAddRecursionAnchor() {
        BigNumber result = new BigNumber(false);
        assertEquals("0 (decimal: 0)", result.addRecursive(null).toString(), emptyContext(), r -> "The recursion anchor was not implemented correctly");
    }

    @Test
    public void testAddBitSequencesSame() {
        // 7 + 1 = 8
        // 0111 + 0001 = 1000
        BigNumber a = new BigNumber(
            true,
            new BigNumber(
                true,
                new BigNumber(
                    true,
                    new BigNumber(false)
                )
            )
        );

        BigNumber b = new BigNumber(
            true,
            new BigNumber(
                false,
                new BigNumber(
                    false,
                    new BigNumber(false)
                )
            )
        );

        BigNumber expected = new BigNumber(
            false,
            new BigNumber(
                false,
                new BigNumber(
                    false,
                    new BigNumber(true)
                )
            )
        );

        BigNumber actual = a.addRecursive(b);

        assertEquals(
            expected.toString(),
            actual.toString(),
            emptyContext(),
            r -> "The addition of bit sequences with the same length is incorrect"
        );
    }

    @Test
    public void testAddBitSequencesDifferent() {
        // 7 + 3 = 10
        // 0111 + 0011 = 1010
        BigNumber a = new BigNumber(
            true,
            new BigNumber(
                true,
                new BigNumber(
                    true,
                    new BigNumber(false)
                )
            )
        );

        BigNumber b = new BigNumber(
            true,
            new BigNumber(
                true,
                new BigNumber(false)
            )
        );

        BigNumber expected = new BigNumber(
            false,
            new BigNumber(
                true,
                new BigNumber(
                    false,
                    new BigNumber(true)
                )
            )
        );

        BigNumber actual = a.addRecursive(b);

        assertEquals(
            expected.toString(),
            actual.toString(),
            emptyContext(),
            r -> "The addition of bit sequences with different lengths is incorrect"
        );
    }

    @Test
    public void testAddNoLoopVA0() {
        testNoLoopsInCallTree(getMethod("addRecursive"), new HashSet<>());
    }


    // H7.2.2: Addition iterativ
    @Test
    public void testAddLoopInterruption() {
        BigNumber result = new BigNumber(false);
        assertEquals("0 (decimal: 0)", result.addIterative(null).toString(), emptyContext(), r -> "The loop termination was not implemented correctly");
    }

    @Test
    public void testAddBitSequencesSameIter() {
        // 7 + 1 = 8
        // 0111 + 0001 = 1000
        BigNumber a = new BigNumber(
            true,
            new BigNumber(
                true,
                new BigNumber(
                    true,
                    new BigNumber(false)
                )
            )
        );

        BigNumber b = new BigNumber(
            true,
            new BigNumber(
                false,
                new BigNumber(
                    false,
                    new BigNumber(false)
                )
            )
        );

        BigNumber expected = new BigNumber(
            false,
            new BigNumber(
                false,
                new BigNumber(
                    false,
                    new BigNumber(true)
                )
            )
        );

        BigNumber actual = a.addIterative(b);

        assertEquals(
            expected.toString(),
            actual.toString(),
            emptyContext(),
            r -> "The addition of bit sequences with the same length is incorrect"
        );
    }

    @Test
    public void testAddBitSequencesDifferentIter() {
        // 7 + 3 = 10
        // 0111 + 0011 = 1010
        BigNumber a = new BigNumber(
            true,
            new BigNumber(
                true,
                new BigNumber(
                    true,
                    new BigNumber(false)
                )
            )
        );

        BigNumber b = new BigNumber(
            true,
            new BigNumber(
                true,
                new BigNumber(false)
            )
        );

        BigNumber expected = new BigNumber(
            false,
            new BigNumber(
                true,
                new BigNumber(
                    false,
                    new BigNumber(true)
                )
            )
        );

        BigNumber actual = a.addIterative(b);

        assertEquals(
            expected.toString(),
            actual.toString(),
            emptyContext(),
            r -> "The addition of bit sequences with different lengths is incorrect"
        );
    }

    @Test
    public void testAddNoRecursionVA1() {
        testNoRecursionInCallTree(getMethod("addIterative"), new HashSet<>());
    }


    // H7.2.3: Multiplikation rekursiv
    @Test
    public void testMulRecursionAnchor() {
        BigNumber result = new BigNumber(false);
        assertNull(result.multiplyRecursive(null), emptyContext(), r -> "The recursion anchor was not implemented correctly");
    }

    @Test
    public void testMulBitSequencesSame() {
        // 3 * 3 = 9
        // 0011 * 0011 = 1001
        BigNumber multiplicand = new BigNumber(
            true,
            new BigNumber(true)
        );

        BigNumber multiplier = new BigNumber(
            true,
            new BigNumber(true)
        );

        BigNumber expected = new BigNumber(
            true,
            new BigNumber(
                false,
                new BigNumber(
                    false,
                    new BigNumber(true)
                )
            )
        );

        BigNumber actual = multiplicand.multiplyRecursive(multiplier);

        assertEquals(
            expected.toString(),
            actual.toString(),
            emptyContext(),
            r -> "The multiplication of bit sequences with the same length is incorrect"
        );
    }

    @Test
    public void testMulBitSequencesDifferent() {
        // 3 * 5 = 15
        // 0011 * 0101 = 1111
        BigNumber multiplicand = new BigNumber(
            true,
            new BigNumber(true)
        );

        BigNumber multiplier = new BigNumber(
            true,
            new BigNumber(
                false,
                new BigNumber(true)
            )
        );

        BigNumber expected = new BigNumber(
            true,
            new BigNumber(
                true,
                new BigNumber(
                    true,
                    new BigNumber(true)
                )
            )
        );

        BigNumber actual = multiplicand.multiplyRecursive(multiplier);

        assertEquals(
            expected.toString(),
            actual.toString(),
            emptyContext(),
            r -> "The multiplication of bit sequences with different lengths is incorrect"
        );
    }

    @Test
    public void testMulNoLoopVA2() {
        testNoLoopsInCallTree(getMethod("multiplyRecursive"), new HashSet<>());
    }

    // H7.2.4: Multiplikation iterativ
    @Test
    public void testMulLoopInterruption() {
        BigNumber result = new BigNumber(false);
        assertNull(result.multiplyIterative(null), emptyContext(), r -> "The loop termination was not implemented correctly");
    }

    @Test
    public void testMulBitSequencesSameIter() {
        // 3 * 3 = 9
        // 0011 * 0011 = 1001
        BigNumber multiplicand = new BigNumber(
            true,
            new BigNumber(true)
        );

        BigNumber multiplier = new BigNumber(
            true,
            new BigNumber(true)
        );

        BigNumber expected = new BigNumber(
            true,
            new BigNumber(
                false,
                new BigNumber(
                    false,
                    new BigNumber(true)
                )
            )
        );

        BigNumber actual = multiplicand.multiplyIterative(multiplier);

        assertEquals(
            expected.toString(),
            actual.toString(),
            emptyContext(),
            r -> "The multiplication of bit sequences with the same length is incorrect"
        );
    }

    @Test
    public void testMulBitSequencesDifferentIter() {
        // 3 * 5 = 15
        // 0011 * 0101 = 1111
        BigNumber multiplicand = new BigNumber(
            true,
            new BigNumber(true)
        );

        BigNumber multiplier = new BigNumber(
            true,
            new BigNumber(
                false,
                new BigNumber(true)
            )
        );

        BigNumber expected = new BigNumber(
            true,
            new BigNumber(
                true,
                new BigNumber(
                    true,
                    new BigNumber(true)
                )
            )
        );

        BigNumber actual = multiplicand.multiplyIterative(multiplier);

        assertEquals(
            expected.toString(),
            actual.toString(),
            emptyContext(),
            r -> "The multiplication of bit sequences with different lengths is incorrect"
        );
    }

    @Test
    public void testMulNoRecursionVA3() {
        testNoRecursionInCallTree(getMethod("multiplyIterative"), new HashSet<>());
    }


    // H7.2.5: Berechnung von Polynomen
    @Test
    public void testPolynomenLoopInterruption() {
        BigNumber result = new BigNumber(false);
        BigNumber[] coefficients  = new BigNumber[]{};
        BigNumber[] exponents  = new BigNumber[]{};

        assertNull(result.evaluateArbitraryPolynomial(coefficients,exponents), emptyContext(), r -> "The loop termination was not implemented correctly");
    }

    @Test
    public void testPolynomenBitSequencesSame() {
        BigNumber x = new BigNumber(
            true,
            new BigNumber(true)
        ); // 3

        BigNumber[] coefficients = {
            new BigNumber(true),        // 1
            new BigNumber(
                false,
                new BigNumber(true)
            )                               // 2
        };

        BigNumber[] exponents = {
            new BigNumber(false),       // 0
            new BigNumber(
                false,
                new BigNumber(true)
            )                               // 2
        };

        BigNumber expected = new BigNumber(
            true,
            new BigNumber(
                true,
                new BigNumber(
                    false,
                    new BigNumber(
                        false,
                        new BigNumber(true)
                    )
                )
            )
        ); // 19 = 10011

        BigNumber actual =
            x.evaluateArbitraryPolynomial(coefficients, exponents);

        assertEquals(
            expected.toString(),
            actual.toString(),
            emptyContext(),
            r -> "The polynomial evaluation with equally sized bit sequences is incorrect"
        );
    }

    @Test
    public void testPolynomenBitSequencesDifferent() {
        BigNumber x = new BigNumber(
            true,
            new BigNumber(true)
        ); // 3

        BigNumber[] coefficients = {
            new BigNumber(true),        // 1
            new BigNumber(
                false,
                new BigNumber(true)
            ),                              // 2
            new BigNumber(
                true,
                new BigNumber(
                    false,
                    new BigNumber(true)
                )
            )                               // 5
        };

        BigNumber[] exponents = {
            new BigNumber(false),       // 0
            new BigNumber(true),        // 1
            new BigNumber(
                true,
                new BigNumber(true)
            )                              // 3
        };

        BigNumber expected = new BigNumber(
            false,
            new BigNumber(
                true,
                new BigNumber(
                    true,
                    new BigNumber(
                        true,
                        new BigNumber(
                            false,
                            new BigNumber(
                                false,
                                new BigNumber(
                                    false,
                                    new BigNumber(true)
                                )
                            )
                        )
                    )
                )
            )
        ); // 142 = 10001110

        BigNumber actual =
            x.evaluateArbitraryPolynomial(coefficients, exponents);

        assertEquals(
            expected.toString(),
            actual.toString(),
            emptyContext(),
            r -> "The polynomial evaluation with differently sized bit sequences is incorrect"
        );
    }
}
