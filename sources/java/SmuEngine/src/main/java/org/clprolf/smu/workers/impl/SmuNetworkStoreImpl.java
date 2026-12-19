package org.clprolf.smu.workers.impl;

import org.clprolf.framework.ClWorker;
import org.clprolf.smu.entities.SmuFraction;
import org.clprolf.smu.entities.SmuNumber;
import org.clprolf.smu.entities.Stratum;
import org.clprolf.smu.workers.SmuNetworkStore;

import java.util.*;

@ClWorker
public class SmuNetworkStoreImpl implements SmuNetworkStore {

    public record StrictMultiple(int n, int prime) {}

    private final int max;
    private final SmuNumber[] smuNumberTable;

    public SmuNetworkStoreImpl(int max) {
        if (max < 1) throw new IllegalArgumentException("The max bound must be >= 1");
        this.max = max;
        this.smuNumberTable = new SmuNumber[max + 1];
        generateNetwork();
    }

    private void generateNetwork() {
        @SuppressWarnings("unchecked")
        List<StrictMultiple>[] network = new ArrayList[max + 1];
        int[] firstDivisor = new int[max + 1];
        int[] firstQuotient = new int[max + 1];

        for (int i = 0; i <= max; i++) {
            network[i] = new ArrayList<>();
        }

        // 1. Single additive pass: each prime p creates its StrictMultiple(n, p)
        for (int p = 2; p <= max; p++) {
            if (network[p].isEmpty()) { // Negative emergence: p is prime
                for (int mult = 2, n = p + p; n <= max; mult++, n += p) {
                    network[n].add(new StrictMultiple(n, p));
                    if (firstDivisor[n] == 0) {
                        firstDivisor[n] = p;
                        firstQuotient[n] = mult;
                    }
                }
            }
        }

        // 2. Construction of each n in the S_mu numbers table, without division.
        // The transition to "prime factorization" notation is used as a transient format,
        // and is derived from the multiplicative S_mu network.
        @SuppressWarnings("unchecked")
        Map<Long, Integer>[] primeFactorizationTable = new TreeMap[max + 1];
        primeFactorizationTable[1] = new TreeMap<>();
        this.smuNumberTable[1] = new SmuNumber(List.of());

        for (int n = 2; n <= max; n++) {
            Map<Long, Integer> currentPrimeFactorization = new TreeMap<>();
            if (network[n].isEmpty()) { // prime number case
                currentPrimeFactorization.put((long) n, 1); // this prime to the power of 1
            } else {
                currentPrimeFactorization.putAll(primeFactorizationTable[firstQuotient[n]]);
                currentPrimeFactorization.merge((long) firstDivisor[n], 1, Integer::sum);
            }
            primeFactorizationTable[n] = currentPrimeFactorization;
            this.smuNumberTable[n] = SmuNumber.fromPrimeFactorization(currentPrimeFactorization);
        }
    }

    @Override
    public SmuNumber get(long n) {
        if (n < 1L) {
            throw new IllegalArgumentException("Value must be >= 1, got: " + n);
        }
        if (n <= max) {
            return this.smuNumberTable[(int) n];
        }
        return decomposeOutOfNetwork(n);
    }

    @Override
    public SmuFraction fraction(long numerator, long denominator) {
        if (denominator == 0) throw new ArithmeticException("Zero denominator");
        return new SmuFraction(get(numerator), get(denominator));
    }

    /** Arithmetic fallback for external integers exceeding the network's max bound. */
    private SmuNumber decomposeOutOfNetwork(long n) {
        Map<Long, Integer> exponents = new TreeMap<>();
        long remainder = n;
        for (long d = 2; d <= remainder / d; d++) {
            while (remainder % d == 0) {
                exponents.merge(d, 1, Integer::sum);
                remainder /= d;
            }
        }
        if (remainder > 1) {
            exponents.merge(remainder, 1, Integer::sum);
        }
        return SmuNumber.fromPrimeFactorization(exponents);
    }
}