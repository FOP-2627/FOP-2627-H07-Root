package h07;

import org.sourcegrade.jagr.api.rubric.Criterion;
import org.sourcegrade.jagr.api.rubric.JUnitTestRef;
import org.sourcegrade.jagr.api.rubric.Rubric;
import org.sourcegrade.jagr.api.rubric.RubricProvider;

import static org.tudalgo.algoutils.tutor.general.jagr.RubricUtils.criterion;

public class H07_RubricProviderPrivate implements RubricProvider {

    private static final Criterion H7_1_1 = Criterion.builder()
        .shortDescription("H7.1.1 | n Fakultät")
        .addChildCriteria(
            criterion("Es wird das korrekte Ergebnis zurückgegeben",
                1,
                JUnitTestRef.ofMethod(() -> CalculationsTest.class.getDeclaredMethod("testFactorialCorrectResult"))),
            criterion("Es wurde der Bedingungsoperator verwendet",
            1,
                JUnitTestRef.ofMethod(() -> CalculationsTest.class.getDeclaredMethod("testFactorialTernaryOperator"))),
            criterion("Der Methodenrumpf besteht nur aus einem return Statement",
                1,
                JUnitTestRef.ofMethod(() -> CalculationsTest.class.getDeclaredMethod("testFactorialOneStatement")))
        ).build();

    private static final Criterion H7_1_2 = Criterion.builder()
        .shortDescription("H7.1.2 | Exponentialfunktion")
        .addChildCriteria(
            criterion("Es wird das korrekte Ergebnis zurückgegeben",
                1,
                JUnitTestRef.ofMethod(() -> CalculationsTest.class.getDeclaredMethod("testApproxExpCorrectResult"))),
            criterion("Es wurde der Bedingungsoperator verwendet",
                1,
                JUnitTestRef.ofMethod(() -> CalculationsTest.class.getDeclaredMethod("testApproxExpTernaryOperator"))),
            criterion("Der Methodenrumpf besteht nur aus einem return Statement",
                1,
                JUnitTestRef.ofMethod(() -> CalculationsTest.class.getDeclaredMethod("testApproxExpOneStatement")))
        ).build();

    private static final Criterion H7_1_3 = Criterion.builder()
        .shortDescription("H7.1.3 | erweiterte Potenzfunktion")
        .addChildCriteria(
            criterion("Es wird das korrekte Ergebnis zurückgegeben",
                3,
                JUnitTestRef.ofMethod(() -> CalculationsTest.class.getDeclaredMethod("testExtendedPow")))
        ).build();

    private static final Criterion H7_1 = Criterion.builder()
        .shortDescription("H7.1 | Berechnungen mit Racket")
        .addChildCriteria(H7_1_1, H7_1_2, H7_1_3)
        .build();

    private static final Criterion H7_2_1 = Criterion.builder()
        .shortDescription("H7.2.1 | Addition rekursiv")
        .addChildCriteria(
            criterion("Der Rekursionsanker wurde korrekt implementiert",
                1,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testAddRecursionAnchor"))),
            criterion("Es wird für Bitfolgen mit gleicher Länge das korrekte Ergebnis zurückgegeben",
                1,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testAddBitSequencesSame"))),
            criterion("Es wird für Bitfolgen mit unterschiedlicher Länge das korrekte Ergebnis zurückgegeben",
                2,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testAddBitSequencesDifferent"))),
            criterion("Es wurden Schleifen verwendet",
                -3,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testAddNoLoopVA0")))
        ).minPoints(0)
        .build();

    private static final Criterion H7_2_2 = Criterion.builder()
        .shortDescription("H7.2.2 | Addition iterativ")
        .addChildCriteria(
            criterion("Der Schleifenabbruch wurde korrekt implementiert",
                1,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testAddLoopInterruption"))),
            criterion("Es wird für Bitfolgen mit gleicher Länge das korrekte Ergebnis zurückgegeben",
                2
                ,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testAddBitSequencesSameIter"))),
            criterion("Es wird für Bitfolgen mit unterschiedlicher Länge das korrekte Ergebnis zurückgegeben",
                2,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testAddBitSequencesDifferentIter"))),
            criterion("Es wurde Rekursion verwendet",
                -4,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testAddNoRecursionVA1")))
        ).minPoints(0)
        .build();

    private static final Criterion H7_2_3 = Criterion.builder()
        .shortDescription("H7.2.3 | Multiplikation rekursiv")
        .addChildCriteria(
            criterion("Der Rekursionsanker wurde korrekt implementiert",
                1,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testMulRecursionAnchor"))),
            criterion("Es wird für Bitfolgen mit gleicher Länge das korrekte Ergebnis zurückgegeben",
                1,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testMulBitSequencesSame"))),
            criterion("Es wird für Bitfolgen mit unterschiedlicher Länge das korrekte Ergebnis zurückgegeben",
                2,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testMulBitSequencesDifferent"))),
            criterion("Es wurden Schleifen verwendet",
                -3,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testMulNoLoopVA2")))
        ).minPoints(0)
        .build();

    private static final Criterion H7_2_4 = Criterion.builder()
        .shortDescription("H7.2.4 | Multiplikation iterativ")
        .addChildCriteria(
            criterion("Der Schleifenabbruch wurde korrekt implementiert",
                1,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testMulLoopInterruption"))),
            criterion("Es wird für Bitfolgen mit gleicher Länge das korrekte Ergebnis zurückgegeben",
                2,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testMulBitSequencesSameIter"))),
            criterion("Es wird für Bitfolgen mit unterschiedlicher Länge das korrekte Ergebnis zurückgegeben",
                2,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testMulBitSequencesDifferentIter"))),
            criterion("Es wurde Rekursion verwendet",
                -4,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testMulNoRecursionVA3")))
        ).minPoints(0)
        .build();

    private static final Criterion H7_2_5 = Criterion.builder()
        .shortDescription("H7.2.5 | Berechnung von Polynomen")
        .addChildCriteria(
            criterion("Der Schleifenabbruch wurde korrekt implementiert",
                1,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testPolynomenLoopInterruption"))),
            criterion("Es wird für Bitfolgen mit gleicher Länge das korrekte Ergebnis zurückgegeben",
                2,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testPolynomenBitSequencesSame"))),
            criterion("Es wird für Bitfolgen mit unterschiedlicher Länge das korrekte Ergebnis zurückgegeben",
                2,
                JUnitTestRef.ofMethod(() -> BigNumberTest.class.getDeclaredMethod("testPolynomenBitSequencesDifferent")))
        ).build();

    private static final Criterion H7_2 = Criterion.builder()
        .shortDescription("H7.2 | riesige Zahlen")
        .addChildCriteria(H7_2_1, H7_2_2, H7_2_3, H7_2_4, H7_2_5)
        .build();

    private static final Rubric RUBRIC = Rubric.builder()
        .title("H7 | Berechnungen mit Racket")
        .addChildCriteria(H7_1, H7_2)
        .build();

    @Override
    public Rubric getRubric() {
        return RUBRIC;
    }
}
