package org.clprolf.smu.tests.agents;

import org.clprolf.framework.ClAgent;
import org.clprolf.smu.agents.SmuEngine;
import org.clprolf.smu.agents.impl.SmuEngineImpl;
import org.clprolf.smu.entities.SmuNumber;
import org.clprolf.smu.entities.Stratum;
import org.clprolf.smu.workers.SmuEngineWorker;
import org.clprolf.smu.workers.SmuNetworkStore;
import org.clprolf.smu.workers.impl.SmuEngineWorkerImpl;
import org.clprolf.smu.workers.impl.SmuNetworkStoreImpl;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ClAgent
public class SmuNumberTest {
    private static SmuNetworkStore store;
    private static SmuEngine engine;

    @BeforeAll
    static void setUp() {
        store = new SmuNetworkStoreImpl(1_500_000);
        SmuEngineWorker worker = new SmuEngineWorkerImpl(store);
        engine = new SmuEngineImpl(worker, false);
    }

    @Test
    @DisplayName("toExactLong returns 1L for SmuNumber.ONE")
    void shouldReturnOneForUnitSmuNumber() {
        assertEquals(1L, SmuNumber.ONE.toExactLong());
    }

    @Test
    @DisplayName("toExactLong reconstructs exact 64-bit scalar value from stratified representation")
    void shouldConvertCompositeSmuNumberToExactLong() {
        // 360 = (2*3*5)^1 · (2*3)^1 · 2^1
        SmuNumber n360 = store.get(360);
        assertEquals(360L, n360.toExactLong());
    }

    @Test
    @DisplayName("toExactLong throws ArithmeticException when exponentiation overflows 64-bit long")
    void shouldThrowWhenExponentiationOverflowsLong() {
        // 2^63 exceeds Long.MAX_VALUE (2^63 - 1)
        SmuNumber overflowPower = engine.pow(store.get(2), 63);
        assertThrows(ArithmeticException.class, overflowPower::toExactLong);
    }

    @Test
    @DisplayName("toExactLong throws ArithmeticException when stratum reference has overflow sentinel (-1L)")
    void shouldThrowWhenStratumReferenceOverflowsLong() {
        // Product of the first 16 primes exceeds Long.MAX_VALUE -> Stratum.reference() == -1L
        Set<Long> sixteenPrimes = Set.of(
                2L, 3L, 5L, 7L, 11L, 13L, 17L, 19L,
                23L, 29L, 31L, 37L, 41L, 43L, 47L, 53L
        );
        SmuNumber hugeSquareFree = new SmuNumber(List.of(Stratum.of(sixteenPrimes, 1)));

        assertThrows(ArithmeticException.class, hugeSquareFree::toExactLong);
    }
}
