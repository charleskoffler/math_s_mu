package org.clprolf.smu.tests.agents;

import org.clprolf.framework.ClAgent;
import org.clprolf.smu.agents.SmuEngine;
import org.clprolf.smu.agents.impl.SmuEngineImpl;
import org.clprolf.smu.entities.SmuFraction;
import org.clprolf.smu.entities.SmuNumber;
import org.clprolf.smu.workers.SmuEngineWorker;
import org.clprolf.smu.workers.SmuNetworkStore;
import org.clprolf.smu.workers.impl.SmuEngineWorkerImpl;
import org.clprolf.smu.workers.impl.SmuNetworkStoreImpl;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.*;

@ClAgent
@DisplayName("Morphological unit tests for SmuEngineImpl")
public class SmuEngineImplTest {

    private static SmuNetworkStore store;
    private static SmuEngine engine;

    @BeforeAll
    static void setUp() {
        store = new SmuNetworkStoreImpl(1_500_000);
        SmuEngineWorker worker = new SmuEngineWorkerImpl(store);
        engine = new SmuEngineImpl(worker, false);
    }

    @Test
    @DisplayName("360: fundamental form s·R^k, nested strata, and surplus")
    void shouldStructure360IntoCanonicalStrata() {
        SmuNumber n360 = store.get(360);

        assertAll(
                () -> assertEquals("12 · 30^1", n360.toFundamentalForm()),
                () -> assertEquals("30^1 · 6^1 · 2^1", n360.toString()),
                () -> assertEquals("(2·3·5) · (2·3) · (2)", n360.toParenthesizedForm()),
                () -> assertEquals("12", String.valueOf(n360.principalSurplus()))
        );
    }

    @Test
    @DisplayName("72: fundamental form 2·6^2 and strata tower (2·3)^2 · (2)")
    void shouldStructure72IntoCanonicalStrata() {
        SmuNumber n72 = store.get(72);

        assertAll(
                () -> assertEquals("2 · 6^2", n72.toFundamentalForm()),
                () -> assertEquals("6^2 · 2^1", n72.toString()),
                () -> assertEquals("(2·3)^2 · (2)", n72.toParenthesizedForm()),
                () -> assertEquals("2", String.valueOf(n72.principalSurplus()))
        );
    }

    @Test
    @DisplayName("Multiplication: (18/25) * (10/21) -> (6^1 · 2^1) / (35^1)")
    void shouldMultiplyAndReduceTwoAsymmetricFractions() {
        SmuFraction f1 = store.fraction(18, 25);
        SmuFraction f2 = store.fraction(10, 21);

        SmuFraction product = engine.multiply(f1, f2);

        assertAll(
                () -> assertEquals("(6^1 · 2^1) / (35^1)", product.toString()),
                () -> assertEquals("(2·3) · (2)", product.numerator().toParenthesizedForm()),
                () -> assertEquals("(5·7)", product.denominator().toParenthesizedForm())
        );
    }

    @Test
    @DisplayName("Orthogonal splitting (height 1): (3·5·7)^3 / (5·7) -> (3·5·7)^2 · (3)")
    void shouldSplitBlockIntoTwoStrataForExponentOne() {
        SmuFraction f3 = store.fraction(1_157_625L, 35L);

        SmuFraction f3Simplified = engine.simplify(f3);

        assertAll(
                () -> assertEquals("(3·5·7)^3", f3.numerator().toParenthesizedForm()),
                () -> assertEquals("(5·7)", f3.denominator().toParenthesizedForm()),
                () -> assertEquals("(3·5·7)^2 · (3)", f3Simplified.numerator().toParenthesizedForm()),
                () -> assertEquals(2, f3Simplified.numerator().strata().size()),
                () -> assertTrue(f3Simplified.denominator().strata().isEmpty())
        );
    }

    @Test
    @DisplayName("Orthogonal splitting (height 2): (3·5·7)^3 / (5·7)^2 -> (3·5·7) · (3)^2")
    void shouldSplitBlockIntoTwoStrataForExponentTwo() {
        SmuFraction f4 = store.fraction(1_157_625L, 1_225L);

        SmuFraction f4Simplified = engine.simplify(f4);

        assertAll(
                () -> assertEquals("(3·5·7)^3", f4.numerator().toParenthesizedForm()),
                () -> assertEquals("(5·7)^2", f4.denominator().toParenthesizedForm()),
                () -> assertEquals("(3·5·7) · (3)^2", f4Simplified.numerator().toParenthesizedForm()),
                () -> assertEquals(2, f4Simplified.numerator().strata().size()),
                () -> assertTrue(f4Simplified.denominator().strata().isEmpty())
        );
    }

    /* Division */

    @Test
    @DisplayName("Exact integer division: 360 / 20 -> (2·3) · (3) as an integer fraction")
    void shouldDivideExactIntegersIntoStructuredQuotient() {
        SmuFraction quotient = engine.divide(store.get(360), store.get(20));

        assertAll(
                () -> assertTrue(quotient.isInteger()),
                () -> assertEquals("3 · 6^1", quotient.numerator().toFundamentalForm()),
                () -> assertEquals("(2·3) · (3)", quotient.numerator().toParenthesizedForm())
        );
    }

    @Test
    @DisplayName("Self-division: n / n -> 1")
    void shouldReduceSelfDivisionToMultiplicativeIdentity() {
        SmuNumber n360 = store.get(360);
        SmuFraction quotient = engine.divide(n360, n360);

        assertAll(
                () -> assertTrue(quotient.isInteger()),
                () -> assertTrue(quotient.numerator().isOne())
        );
    }

    @Test
    @DisplayName("General integer division: 72 / 30 -> (6^1 · 2^1) / (5^1)")
    void shouldDivideIntegersIntoIrreducibleFraction() {
        SmuNumber n72 = store.get(72);
        SmuNumber n30 = store.get(30);

        SmuFraction quotient = engine.divide(n72, n30);

        assertAll(
                () -> assertEquals("(6^1 · 2^1) / (5^1)", quotient.toString()),
                () -> assertEquals("(2·3) · (2)", quotient.numerator().toParenthesizedForm()),
                () -> assertEquals("(5)", quotient.denominator().toParenthesizedForm())
        );
    }

    @Test
    @DisplayName("Fraction division: (12/35) / (10/21) -> (6^1 · 3^1) / (5^2)")
    void shouldDivideTwoFractionsViaReciprocalMultiplication() {
        SmuFraction f1 = store.fraction(12, 35);
        SmuFraction f2 = store.fraction(10, 21);

        SmuFraction quotient = engine.divide(f1, f2);

        assertAll(
                () -> assertEquals("(6^1 · 3^1) / (5^2)", quotient.toString()),
                () -> assertEquals("(2·3) · (3)", quotient.numerator().toParenthesizedForm()),
                () -> assertEquals("(5)^2", quotient.denominator().toParenthesizedForm())
        );
    }

    /* Multiplication */

    @Test
    @DisplayName("Integer multiplication with disjoint bases: 2 * 3 -> 6^1")
    void shouldMergeDisjointBasesIntoSingleStratumOnIntegerMultiplication() {
        SmuNumber n2 = store.get(2);
        SmuNumber n3 = store.get(3);

        SmuNumber product = engine.multiply(n2, n3);

        assertAll(
                () -> assertEquals("6^1", product.toString()),
                () -> assertEquals("(2·3)", product.toParenthesizedForm()),
                () -> assertEquals(6L, product.value())
        );
    }

    @Test
    @DisplayName("Integer multiplication with orthogonal overlap: 18 * 20 = 360 -> 30^1 · 6^1 · 2^1")
    void shouldMultiplySmuNumbersIntoCanonicalNestedStrata() {
        SmuNumber n18 = store.get(18); // 6^1 · 3^1
        SmuNumber n20 = store.get(20); // 10^1 · 2^1

        SmuNumber product = engine.multiply(n18, n20);

        assertAll(
                () -> assertEquals("30^1 · 6^1 · 2^1", product.toString()),
                () -> assertEquals("(2·3·5) · (2·3) · (2)", product.toParenthesizedForm()),
                () -> assertEquals(360L, product.value())
        );
    }

    @Test
    @DisplayName("Integer multiplication with identity 1: n * 1 = n and 1 * n = n")
    void shouldPreserveNumberWhenMultipliedByMultiplicativeIdentity() {
        SmuNumber one = store.get(1);
        SmuNumber n360 = store.get(360);

        assertAll(
                () -> assertEquals(n360, engine.multiply(n360, one)),
                () -> assertEquals(n360, engine.multiply(one, n360)),
                () -> assertTrue(engine.multiply(one, one).isOne())
        );
    }

    @Test
    @DisplayName("Fraction multiplication via SmuNumber product: (12/35) * (21/10) -> (6^1 · 3^1) / (5^2)")
    void shouldMultiplyFractionsUsingSmuNumberMultiplication() {
        SmuFraction f1 = store.fraction(12, 35);
        SmuFraction f2 = store.fraction(21, 10);

        SmuFraction product = engine.multiply(f1, f2);

        assertAll(
                () -> assertEquals("(6^1 · 3^1) / (5^2)", product.toString()),
                () -> assertFalse(product.isInteger())
        );
    }

    @Test
    @DisplayName("Fraction multiplication yielding an exact integer: (6/5) * (10/3) -> 2^2")
    void shouldMultiplyFractionsIntoIntegerWhenDenominatorCancels() {
        SmuFraction f1 = store.fraction(6, 5);
        SmuFraction f2 = store.fraction(10, 3);

        SmuFraction product = engine.multiply(f1, f2);

        assertAll(
                () -> assertTrue(product.isInteger()),
                () -> assertEquals("2^2", product.numerator().toString()),
                () -> assertEquals(4L, product.numerator().value())
        );
    }

    /*  */

    @Test
    @DisplayName("Hidden exact cancellation across ~2.2-billion-digit terms using SmuNetworkStore")
    void shouldResolveAsymmetricAstronomicalFractionFromNetworkStore() {
        SmuNetworkStore store = new SmuNetworkStoreImpl(100);

        SmuNumber numerator = engine.multiply(
                engine.pow(store.get(12), 1_000_000_003),
                engine.pow(store.get(15), 1_000_000_007)
        );
        SmuNumber denominator = engine.multiply(
                engine.pow(store.get(18), 1_000_000_005),
                engine.pow(store.get(10), 1_000_000_001)
        );

        SmuFraction quotient = engine.divide(numerator, denominator);

        assertAll(
                () -> assertTrue(quotient.isInteger()),
                () -> assertEquals("5^6", quotient.numerator().toString()),
                () -> assertEquals(15_625L, quotient.numerator().value())
        );
    }

    @Test
    @DisplayName("Beyond BigInteger limit: exact arithmetic on 30^1_000_000_000 (~1.48 billion digits)")
    void shouldHandleNumbersExceedingBigIntegerSupportedRange() {
        SmuNetworkStore store = new SmuNetworkStoreImpl(100);
        int oneBillion = 1_000_000_000;

        // 1. BigInteger fails immediately (exceeds the supported 2^31 - 1 bit limit)
        assertThrows(
                ArithmeticException.class,
                () -> BigInteger.valueOf(30).pow(oneBillion)
        );

        // 2. Direct structural ingestion via SmuNetworkStore + pow() in O(m)
        SmuNumber n30Pow = engine.pow(store.get(30), oneBillion);
        SmuNumber n6Pow = engine.pow(store.get(6), oneBillion);

        // 3. Exact multiplication and division without ever materializing billions of digits
        SmuNumber product = engine.multiply(n30Pow, n6Pow);
        SmuFraction quotient = engine.divide(n30Pow, n6Pow);

        assertAll(
                () -> assertEquals("30^1000000000 · 6^1000000000", product.toString()),
                () -> assertTrue(quotient.isInteger()),
                () -> assertEquals("5^1000000000", quotient.numerator().toString())
        );
    }

    @Test
    @DisplayName("Overflow-free integer multiplication beyond Long.MAX_VALUE")
    void shouldMultiplyLargePowersWithoutScalarOverflow() {
        SmuNumber huge = engine.pow(store.get(30), 10000);

        SmuNumber product = engine.multiply(huge, huge);

        assertEquals("30^20000", product.toString());
    }


    /* Factorial */

    @Test
    @DisplayName("Exact binomial coefficient C(50, 25) from 65-digit factorials without positional materialization")
    void shouldComputeExactCentralBinomialCoefficient() {

        SmuNumber fact50 = engine.factorial(50); // ~3.04 * 10^64 (65 digits)
        SmuNumber fact25 = engine.factorial(25); // ~1.55 * 10^25 (26 digits)

        SmuNumber denominator = engine.multiply(fact25, fact25);
        SmuFraction binomial = engine.divide(fact50, denominator);

        assertAll(
                () -> assertTrue(binomial.isInteger()),
                () -> assertEquals(126_410_606_437_752L, binomial.numerator().value())
        );
    }

    /* */

    @Test
    void testMorphologicalGcdAndEuclidTrace() {
        // 1. Classic pair: gcd(1071, 462) = 21 -> (21^1)
        SmuNumber a = store.get(1071);
        SmuNumber b = store.get(462);
        SmuNumber expected21 = store.get(21);

        assertEquals(expected21, engine.gcd(a, b));
        assertEquals(expected21, engine.euclidWithSmuTrace(1071, 462));

        // 2. Multi-stratum overlap: gcd(360, 2268) = 36 -> (6^2)
        // 360 = 2^3 * 3^2 * 5^1 | 2268 = 2^2 * 3^4 * 7^1
        assertEquals(store.get(36), engine.gcd(store.get(360), store.get(2268)));

        // 3. Coprime numbers: gcd(35, 64) = 1
        assertEquals(SmuNumber.ONE, engine.gcd(store.get(35), store.get(64)));

        // 4. Astronomical scale beyond 64-bit / BigInteger comfort: gcd(30^(10^9), 6^(10^9)) = 6^(10^9)
        SmuNumber giantA = engine.pow(store.get(30), 1_000_000_000);
        SmuNumber giantB = engine.pow(store.get(6), 1_000_000_000);
        assertEquals(giantB, engine.gcd(giantA, giantB));
    }

    @Test
    @DisplayName("GCD Test")
    void testGcd(){
        SmuNumber n972000 = store.get(972000);
        SmuNumber n54432 = store.get(54432);
        SmuNumber result = engine.gcd(n972000, n54432);
        assertEquals("6^5", result.toString());
    }

    @Test
    @DisplayName("GCD merges consecutive identical intersection slices: gcd(12, 4) -> 2^2")
    void shouldMergeConsecutiveIdenticalSlicesInGcd() {
        SmuNumber n12 = store.get(12); // (2*3)^1 · 2^1
        SmuNumber n4 = store.get(4);   // 2^2

        SmuNumber result = engine.gcd(n12, n4);

        assertEquals("2^2", result.toString());
    }

    @Test
    @DisplayName("Native LCM via stratum union merges composite bases: lcm(12, 18) -> 6^2")
    void shouldComputeLcmByFusingDisjointRootsIntoCompositeStrata() {
        SmuNumber n12 = store.get(12); // (2*3)^1 · 2^1
        SmuNumber n18 = store.get(18); // (2*3)^1 · 3^1

        SmuNumber result = engine.lcm(n12, n18);

        assertEquals("6^2", result.toString());
    }

    @Test
    @DisplayName("Native LCM with asymmetric heights: lcm(2^5, 6^2) -> 6^2 · 2^3")
    void shouldPreserveTallerTailStrataInLcm() {
        SmuNumber pow2 = engine.pow(store.get(2), 5);
        SmuNumber pow6 = engine.pow(store.get(6), 2);

        SmuNumber result = engine.lcm(pow2, pow6);

        assertEquals("6^2 · 2^3", result.toString());
    }

    @Test
    @DisplayName("Native LCM at astronomical scale in O(1) stratum pass: lcm(30^10^9, 6^10^9) -> 30^10^9")
    void shouldComputeAstronomicalLcmWithoutDivision() {
        SmuNumber giant30 = engine.pow(store.get(30), 1_000_000_000);
        SmuNumber giant6 = engine.pow(store.get(6), 1_000_000_000);

        SmuNumber result = engine.lcm(giant30, giant6);

        assertEquals(giant30, result);
    }


    /* */

    @Test
    @DisplayName("Hybrid addition at astronomical scale: (5 * 35^10^9)/12 + (7 * 35^10^9)/18 -> (35^10^9 · 29^1) / (6^2)")
    void shouldAddAstronomicalFractionsByExtractingCommonStrata() {
        SmuNetworkStore smallStore = new SmuNetworkStoreImpl(100);
        SmuEngine localEngine = new SmuEngineImpl(new SmuEngineWorkerImpl(smallStore), false);

        // 35 = 5 * 7 is coprime to 12 and 18, so 6^2 remains irreducible in the denominator
        SmuNumber giantFactor = localEngine.pow(smallStore.get(35), 1_000_000_000);

        SmuFraction f1 = new SmuFraction(
                localEngine.multiply(smallStore.get(5), giantFactor),
                smallStore.get(12)
        );
        SmuFraction f2 = new SmuFraction(
                localEngine.multiply(smallStore.get(7), giantFactor),
                smallStore.get(18)
        );

        SmuFraction sum = localEngine.add(f1, f2);

        SmuNumber expectedNum = localEngine.multiply(giantFactor, smallStore.get(29));
        assertAll(
                () -> assertEquals(expectedNum, sum.numerator()),
                () -> assertEquals("6^2", sum.denominator().toString())
        );
    }

    @Test
    @DisplayName("Hybrid addition with post-sum simplification: 1/6 + 1/3 -> 1/2")
    void shouldSimplifyFractionWhenResidueSumSharesFactorsWithCommonDenominator() {
        SmuFraction f1 = store.fraction(1, 6);
        SmuFraction f2 = store.fraction(1, 3);

        SmuFraction sum = engine.add(f1, f2);

        assertAll(
                () -> assertTrue(sum.numerator().isOne()),
                () -> assertEquals("2^1", sum.denominator().toString())
        );
    }

    @Test
    @DisplayName("Graceful boundary failure on irreducible coprime giants: 2^10^9 + 3^10^9")
    void shouldFailFastWhenCoprimeResidueExceedsNetworkBoundary() {
        SmuNumber giant2 = engine.pow(store.get(2), 1_000_000_000);
        SmuNumber giant3 = engine.pow(store.get(3), 1_000_000_000);

        assertThrows(
                ArithmeticException.class,
                () -> engine.add(giant2, giant3)
        );
    }

    @Test
    @DisplayName("Hybrid subtraction at astronomical scale: (5 * 35^10^9)/12 - (7 * 35^10^9)/18 -> 35^10^9 / 6^2")
    void shouldSubtractAstronomicalFractionsWithUnitResidue() {
        SmuNetworkStore smallStore = new SmuNetworkStoreImpl(100);
        SmuEngine localEngine = new SmuEngineImpl(new SmuEngineWorkerImpl(smallStore), false);

        SmuNumber giantFactor = localEngine.pow(smallStore.get(35), 1_000_000_000);

        SmuFraction f1 = new SmuFraction(
                localEngine.multiply(smallStore.get(5), giantFactor),
                smallStore.get(12)
        );
        SmuFraction f2 = new SmuFraction(
                localEngine.multiply(smallStore.get(7), giantFactor),
                smallStore.get(18)
        );

        SmuFraction diff = localEngine.subtract(f1, f2);

        assertAll(
                () -> assertEquals(giantFactor, diff.numerator()),
                () -> assertEquals("6^2", diff.denominator().toString())
        );
    }

    @Test
    @DisplayName("Hybrid subtraction with post-difference fraction simplification: 5/6 - 1/6 -> 2/3")
    void shouldSimplifyFractionAfterHybridSubtraction() {
        SmuFraction f1 = store.fraction(5, 6);
        SmuFraction f2 = store.fraction(1, 6);

        SmuFraction diff = engine.subtract(f1, f2);

        assertAll(
                () -> assertEquals("2^1", diff.numerator().toString()),
                () -> assertEquals("3^1", diff.denominator().toString())
        );
    }

    @Test
    @DisplayName("Domain boundary: reject zero or negative difference (u <= v)")
    void shouldRejectNonPositiveSubtractionResults() {
        SmuNumber giant = engine.pow(store.get(30), 1_000_000_000);
        SmuFraction smaller = store.fraction(1, 3);
        SmuFraction larger = store.fraction(1, 2);

        assertAll(
                () -> assertThrows(ArithmeticException.class, () -> engine.subtract(giant, giant)),
                () -> assertThrows(ArithmeticException.class, () -> engine.subtract(smaller, larger))
        );
    }

    /* */
}