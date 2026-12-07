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

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
}