package org.clprolf.smu.entities;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Stratified anatomy of an integer n >= 1 according to n = s * R^k.
 * Index 0 holds the principal block R^k; subsequent strata qualify the surplus s.
 */
public record SmuNumber(List<Stratum> strata) {
    public static final SmuNumber ONE = new SmuNumber(List.of());

    public SmuNumber {
        Objects.requireNonNull(strata, "The list of strata cannot be null");
        strata = List.copyOf(strata);
    }

    /**
     * Evaluates this SmuNumber into a 64-bit long with strict overflow protection.
     *
     * @throws ArithmeticException if the numerical value exceeds {@link Long#MAX_VALUE}.
     */

    public long toExactLong() {
        if (isOne()) {
            return 1L;
        }
        long result = 1L;
        for (Stratum stratum : strata()) {
            long rootProduct = stratum.reference();
            if (rootProduct < 0L) {
                throw new ArithmeticException("Stratum root product exceeds 64-bit capacity.");
            }
            int exp = stratum.exponent();
            for (int i = 0; i < exp; i++) {
                result = Math.multiplyExact(result, rootProduct);
            }
        }
        return result;
    }

    /** Condenses a prime factorization into canonical strata R_1^k_1 ... R_m^k_m. */
    public static SmuNumber fromPrimeFactorization(Map<Long, Integer> exponents) {
        if (exponents.isEmpty()) {
            return new SmuNumber(List.of());
        }

        List<Stratum> result = new ArrayList<>();
        Map<Long, Integer> remaining = new TreeMap<>(exponents);

        // Strata extraction loop
        while (!remaining.isEmpty()) {
            long reference = 1L;
            int minExponent = Integer.MAX_VALUE;
            Set<Long> stratumRoots = new TreeSet<>();

            for (Map.Entry<Long, Integer> entry : remaining.entrySet()) {
                reference *= entry.getKey();
                minExponent = Math.min(minExponent, entry.getValue());
                stratumRoots.add(entry.getKey());
            }

            result.add(new Stratum(reference, minExponent, stratumRoots));

            Iterator<Map.Entry<Long, Integer>> it = remaining.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Long, Integer> entry = it.next();
                int remainder = entry.getValue() - minExponent;
                if (remainder == 0) {
                    it.remove();
                } else {
                    entry.setValue(remainder);
                }
            }
        }

        return new SmuNumber(result);
    }

    public boolean isNeutral() {
        return strata.isEmpty();
    }

    public boolean isPrime() {
        return strata.size() == 1
                && strata.get(0).exponent() == 1
                && strata.get(0).roots().size() == 1;
    }

    public boolean isSquareFree() {
        return strata.size() == 1 && strata.getFirst().exponent() == 1;
    }

    /** The principal block R^k in the representation n = s * R^k. */
    public Optional<Stratum> principalBlock() {
        return strata.isEmpty() ? Optional.empty() : Optional.of(strata.get(0));
    }

    /** The full qualification of the surplus s as nested strata. */
    public List<Stratum> surplusStrata() {
        return strata.size() <= 1 ? List.of() : strata.subList(1, strata.size());
    }

    /** Reconstructs the integer value by multiplying the strata (without division). */
    public long value() {
        long result = 1L;
        for (Stratum stratum : strata) {
            for (int i = 0; i < stratum.exponent(); i++) {
                result *= stratum.reference();
            }
        }
        return result;
    }

    /** Integer value of the principal surplus s_1 in the representation n = s_1 * R_1^k_1. */
    public long principalSurplus() {
        long result = 1L;
        for (Stratum stratum : surplusStrata()) {
            for (int i = 0; i < stratum.exponent(); i++) {
                result *= stratum.reference();
            }
        }
        return result;
    }

    public boolean isOne() {
        return strata.isEmpty();
    }

    /** Formats the fundamental representation n = s_1 · R_1^k_1, e.g., 12 · 30^1. */
    public String toFundamentalForm() {
        return principalBlock()
                .map(block -> principalSurplus() + " · " + block)
                .orElse("1");
    }

    /** Formats the stratified representation using only parenthesized prime factors. */
    public String toParenthesizedForm() {
        if (isNeutral()) return "1";
        return strata.stream()
                .map(Stratum::toParenthesizedForm)
                .collect(Collectors.joining(" · "));
    }

    @Override
    public String toString() {
        if (isNeutral()) return "1";
        return strata.stream()
                .map(Stratum::toString)
                .collect(Collectors.joining(" · "));
    }
}