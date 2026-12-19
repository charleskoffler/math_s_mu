package org.clprolf.smu.tests.agents;

import org.clprolf.framework.ClAgent;
import org.clprolf.smu.agents.SmuEngine;
import org.clprolf.smu.agents.SmuMixedEngine;
import org.clprolf.smu.agents.impl.SmuEngineImpl;
import org.clprolf.smu.agents.impl.SmuMixedEngineImpl;
import org.clprolf.smu.entities.SmuFraction;
import org.clprolf.smu.entities.SmuMixedNumber;
import org.clprolf.smu.entities.SmuNumber;
import org.clprolf.smu.workers.SmuEngineWorker;
import org.clprolf.smu.workers.SmuNetworkStore;
import org.clprolf.smu.workers.impl.SmuEngineWorkerImpl;
import org.clprolf.smu.workers.impl.SmuNetworkStoreImpl;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@ClAgent
class SmuMixedEngineTest {

    private static SmuNetworkStore store;
    private static SmuEngine engine;
    private static SmuMixedEngine mixedEngine;

    @BeforeAll
    static void setUp() {
        store = new SmuNetworkStoreImpl(1_500_000);
        SmuEngineWorker worker = new SmuEngineWorkerImpl(store);
        engine = new SmuEngineImpl(worker, false);
        mixedEngine = new SmuMixedEngineImpl(engine, store);
    }

    // ------------------------------------------------------------------
    // Conversions: toMixedNumber / toFraction
    // ------------------------------------------------------------------

    @Test
    @DisplayName("toMixedNumber: improper fraction decomposes into reduced mixed number")
    void shouldConvertImproperFractionToMixedNumber() {
        // 34 / 12 = 17 / 6 = 2 + 5/6
        SmuMixedNumber result = mixedEngine.toMixedNumber(store.fraction(34, 12));
        assertMixedEquals(2L, 5L, 6L, result);
    }

    @Test
    @DisplayName("toMixedNumber: proper fraction keeps null integer part")
    void shouldKeepProperFractionWithoutIntegerPart() {
        SmuMixedNumber result = mixedEngine.toMixedNumber(store.fraction(6, 15)); // 2/5
        assertMixedFractionEquals(2L, 5L, result);
    }

    @Test
    @DisplayName("toMixedNumber: exact integer skips scalar division (even beyond long range)")
    void shouldConvertAstronomicalExactIntegerWithoutScalarBridge() {
        int oneBillion = 1_000_000_000;
        SmuNumber n30Pow = engine.pow(store.get(30), oneBillion);
        SmuNumber n6Pow = engine.pow(store.get(6), oneBillion);

        SmuMixedNumber result = mixedEngine.toMixedNumber(new SmuFraction(n30Pow, n6Pow));

        assertAll(
                () -> assertTrue(result.hasIntegerPart()),
                () -> assertFalse(result.hasFractionalPart()),
                () -> assertEquals("5^1000000000", result.integerPart().toString())
        );
    }

    @Test
    @DisplayName("toMixedNumber: small numerator over astronomical denominator stays proper")
    void shouldTreatSmallNumeratorOverHugeDenominatorAsProperFraction() {
        SmuNumber hugeDen = engine.pow(store.get(35), 1_000_000_000);
        SmuFraction input = new SmuFraction(store.get(3), hugeDen);

        SmuMixedNumber result = mixedEngine.toMixedNumber(input);

        assertAll(
                () -> assertFalse(result.hasIntegerPart()),
                () -> assertTrue(result.hasFractionalPart()),
                () -> assertEquals(3L, result.fractionalPart().numerator().toExactLong()),
                () -> assertEquals("35^1000000000", result.fractionalPart().denominator().toString())
        );
    }

    @Test
    @DisplayName("toMixedNumber: astronomical non-integer numerator throws ArithmeticException")
    void shouldFailWhenNumeratorExceedsLongForNonInteger() {
        SmuNumber hugeNum = engine.pow(store.get(30), 1_000_000_000);
        SmuFraction input = new SmuFraction(hugeNum, store.get(7));

        assertThrows(ArithmeticException.class, () -> mixedEngine.toMixedNumber(input));
    }

    @Test
    @DisplayName("toMixedNumber: reuses reduced denominator even when it exceeds store bound")
    void shouldReuseDenominatorOutsideStoreBound() {
        SmuNetworkStore smallStore = new SmuNetworkStoreImpl(100);
        SmuEngine smallEngine = new SmuEngineImpl(new SmuEngineWorkerImpl(smallStore), false);
        SmuMixedEngine smallMixed = new SmuMixedEngineImpl(smallEngine, smallStore);

        // 500 / 121 (121 = 11^2 > smallStore max 100) = 4 + 16/121
        SmuNumber num = smallEngine.multiply(smallStore.get(5), smallStore.get(100));
        SmuNumber den = smallEngine.pow(smallStore.get(11), 2);

        SmuMixedNumber result = smallMixed.toMixedNumber(new SmuFraction(num, den));
        assertMixedEquals(4L, 16L, 121L, result);
    }

    @Test
    @DisplayName("toFraction: converts mixed, pure integer and pure fraction accurately")
    void shouldConvertBackToReducedFraction() {
        SmuFraction fromMixed = mixedEngine.toFraction(mixed(3, 2, 5));
        SmuFraction fromInt = mixedEngine.toFraction(mixedInt(4));
        SmuFraction fromFrac = mixedEngine.toFraction(mixedFrac(6, 14));

        assertAll(
                () -> assertEquals(17L, fromMixed.numerator().toExactLong()),
                () -> assertEquals(5L, fromMixed.denominator().toExactLong()),
                () -> assertTrue(fromInt.isInteger()),
                () -> assertEquals(4L, fromInt.numerator().toExactLong()),
                () -> assertEquals(3L, fromFrac.numerator().toExactLong()),
                () -> assertEquals(7L, fromFrac.denominator().toExactLong())
        );
    }

    // ------------------------------------------------------------------
    // Addition
    // ------------------------------------------------------------------

    @Test
    @DisplayName("add: handles carry, exact integer cancellation and pure fractions")
    void shouldAddMixedNumbersAcrossCases() {
        // (2 + 3/4) + (3 + 5/6) = 6 + 7/12
        assertMixedEquals(6L, 7L, 12L, mixedEngine.add(mixed(2, 3, 4), mixed(3, 5, 6)));
        // (2 + 1/3) + (3 + 2/3) = 6
        assertMixedIntegerEquals(6L, mixedEngine.add(mixed(2, 1, 3), mixed(3, 2, 3)));
        // 2/5 + 1/5 = 3/5
        assertMixedFractionEquals(3L, 5L, mixedEngine.add(mixedFrac(2, 5), mixedFrac(1, 5)));
        // 2/5 + 4/5 = 1 + 1/5
        assertMixedEquals(1L, 1L, 5L, mixedEngine.add(mixedFrac(2, 5), mixedFrac(4, 5)));
        // 5 + 3/4 = 5 + 3/4
        assertMixedEquals(5L, 3L, 4L, mixedEngine.add(mixedInt(5), mixedFrac(3, 4)));
    }

    // ------------------------------------------------------------------
    // Multiplication (distributivity)
    // ------------------------------------------------------------------

    @Test
    @DisplayName("multiply: handles carry from cross terms and fractional product")
    void shouldMultiplyWithCarry() {
        // (2 + 3/4) * (3 + 2/3) = (11/4) * (11/3) = 121/12 = 10 + 1/12
        SmuMixedNumber result = mixedEngine.multiply(mixed(2, 3, 4), mixed(3, 2, 3));
        assertMixedEquals(10L, 1L, 12L, result);
    }

    @Test
    @DisplayName("multiply: distributivity stays in the precomputed network where improper fractions fall back to decomposeOutOfNetwork")
    void shouldMultiplyLargeMixedNumbersViaDistributivity() {
        // (1_000_000 + 1/3) * (1_000_000 + 2/3) = 1_000_001_000_000 + 2/9
        // Via toFraction/add: residues 3_000_001 and 1_500_001 exceed store max (1_500_000)
        // and fall back to decomposeOutOfNetwork, whereas distributivity only queries
        // residues 3 and 1_000_001 — staying entirely within the precomputed table.
        SmuMixedNumber x = mixed(1_000_000, 1, 3);
        SmuMixedNumber y = mixed(1_000_000, 2, 3);

        SmuMixedNumber result = mixedEngine.multiply(x, y);
        assertMixedEquals(1_000_001_000_000L, 2L, 9L, result);
    }

    @Test
    @DisplayName("multiply: handles pure fractions and integer * fraction")
    void shouldMultiplyPureOperands() {
        // (2/3) * (3/4) = 1/2
        assertMixedFractionEquals(1L, 2L, mixedEngine.multiply(mixedFrac(2, 3), mixedFrac(3, 4)));
        // 6 * (2/3) = 4
        assertMixedIntegerEquals(4L, mixedEngine.multiply(mixedInt(6), mixedFrac(2, 3)));
        // 5 * (2/3) = 3 + 1/3
        assertMixedEquals(3L, 1L, 3L, mixedEngine.multiply(mixedInt(5), mixedFrac(2, 3)));
    }

    // ------------------------------------------------------------------
    // Subtraction (with and without borrow)
    // ------------------------------------------------------------------

    @Test
    @DisplayName("subtract: without borrow, equal integer parts and equal fractional parts")
    void shouldSubtractWithoutBorrow() {
        // (5 + 3/4) - (2 + 1/2) = 3 + 1/4
        assertMixedEquals(3L, 1L, 4L, mixedEngine.subtract(mixed(5, 3, 4), mixed(2, 1, 2)));
        // (4 + 5/6) - (4 + 1/6) = 2/3
        assertMixedFractionEquals(2L, 3L, mixedEngine.subtract(mixed(4, 5, 6), mixed(4, 1, 6)));
        // (5 + 2/3) - (2 + 2/3) = 3
        assertMixedIntegerEquals(3L, mixedEngine.subtract(mixed(5, 2, 3), mixed(2, 2, 3)));
        // 5 - 2 = 3
        assertMixedIntegerEquals(3L, mixedEngine.subtract(mixedInt(5), mixedInt(2)));
    }

    @Test
    @DisplayName("subtract: with borrow across full, partial and pure-integer cases")
    void shouldSubtractWithBorrow() {
        // (10 + 1/6) - (3 + 5/6) = 6 + 1/3
        assertMixedEquals(6L, 1L, 3L, mixedEngine.subtract(mixed(10, 1, 6), mixed(3, 5, 6)));
        // (1 + 1/3) - 2/3 = 2/3 (the integer part cancels out)
        assertMixedFractionEquals(2L, 3L, mixedEngine.subtract(mixed(1, 1, 3), mixedFrac(2, 3)));
        // 5 - 2/3 = 4 + 1/3
        assertMixedEquals(4L, 1L, 3L, mixedEngine.subtract(mixedInt(5), mixedFrac(2, 3)));
        // 1 - 3/7 = 4/7
        assertMixedFractionEquals(4L, 7L, mixedEngine.subtract(mixedInt(1), mixedFrac(3, 7)));
    }

    @Test
    @DisplayName("subtract: rejects zero or negative differences")
    void shouldRejectNonPositiveDifferences() {
        assertAll(
                () -> assertThrows(ArithmeticException.class,
                        () -> mixedEngine.subtract(mixed(3, 1, 2), mixed(3, 1, 2))),
                () -> assertThrows(ArithmeticException.class,
                        () -> mixedEngine.subtract(mixed(2, 3, 4), mixed(3, 1, 4))),
                () -> assertThrows(ArithmeticException.class,
                        () -> mixedEngine.subtract(mixed(2, 1, 4), mixed(2, 3, 4))),
                () -> assertThrows(ArithmeticException.class,
                        () -> mixedEngine.subtract(mixedFrac(3, 4), mixedInt(1))),
                () -> assertThrows(ArithmeticException.class,
                        () -> mixedEngine.subtract(mixedFrac(1, 3), mixedFrac(2, 3))),
                // Equal fractions in unreduced form (1/2 == 2/4)
                () -> assertThrows(ArithmeticException.class,
                        () -> mixedEngine.subtract(mixed(5, 1, 2), mixed(5, 2, 4)))
        );
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------

    private static SmuMixedNumber mixed(long integer, long num, long den) {
        return new SmuMixedNumber(store.get(integer), store.fraction(num, den));
    }

    private static SmuMixedNumber mixedInt(long integer) {
        return SmuMixedNumber.ofInteger(store.get(integer));
    }

    private static SmuMixedNumber mixedFrac(long num, long den) {
        return SmuMixedNumber.ofFraction(store.fraction(num, den));
    }

    private static void assertMixedEquals(long expInt, long expNum, long expDen, SmuMixedNumber actual) {
        assertAll(
                () -> assertTrue(actual.hasIntegerPart(), "Expected integer part in " + actual),
                () -> assertTrue(actual.hasFractionalPart(), "Expected fractional part in " + actual),
                () -> assertEquals(expInt, actual.integerPart().toExactLong()),
                () -> assertEquals(expNum, actual.fractionalPart().numerator().toExactLong()),
                () -> assertEquals(expDen, actual.fractionalPart().denominator().toExactLong())
        );
    }

    private static void assertMixedIntegerEquals(long expInt, SmuMixedNumber actual) {
        assertAll(
                () -> assertTrue(actual.hasIntegerPart(), "Expected integer part in " + actual),
                () -> assertFalse(actual.hasFractionalPart(), "Expected no fractional part in " + actual),
                () -> assertEquals(expInt, actual.integerPart().toExactLong())
        );
    }

    private static void assertMixedFractionEquals(long expNum, long expDen, SmuMixedNumber actual) {
        assertAll(
                () -> assertFalse(actual.hasIntegerPart(), "Expected no integer part in " + actual),
                () -> assertTrue(actual.hasFractionalPart(), "Expected fractional part in " + actual),
                () -> assertEquals(expNum, actual.fractionalPart().numerator().toExactLong()),
                () -> assertEquals(expDen, actual.fractionalPart().denominator().toExactLong())
        );
    }
}