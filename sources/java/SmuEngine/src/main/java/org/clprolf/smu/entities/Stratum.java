package org.clprolf.smu.entities;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

/**
 * Elementary unit R^k: a square-free reference R raised to a common exponent k.
 *
 * @param reference Optional scalar reference (product of {@code roots}). Not required
 *                  by the stratified algebra; overflows a signed 64-bit {@code long}
 *                  (sentinel {@code -1L}) beyond the first 15 primes
 *                  (2 * 3 * ... * 53 > Long.MAX_VALUE).
 * @param exponent  Uniform multiplicity of all roots in this stratum.
 * @param roots     Sorted set of square-free primitive roots sharing the same exponent.
 */
public record Stratum(long reference, int exponent, Set<Long> roots) {

    public Stratum {
        Objects.requireNonNull(roots, "Roots cannot be null");
        roots = Collections.unmodifiableSet(new TreeSet<>(roots));
    }

    public Stratum(Set<Long> roots, int exponent) {
        this(computeReference(roots), exponent, roots);
    }

    public static Stratum of(Set<Long> roots, int exponent) {
        return new Stratum(computeReference(roots), exponent, roots);
    }

    private static long computeReference(Set<Long> roots) {
        Objects.requireNonNull(roots, "Roots cannot be null");
        long prod = 1L;
        try {
            for (long r : roots) {
                prod = Math.multiplyExact(prod, r);
            }
            return prod;
        } catch (ArithmeticException e) {
            return -1L; // Overflow sentinel: harmless since structural ops rely solely on 'roots'
        }
    }

    /** Formats the stratum into parenthesized prime factors, e.g., (2·3·5) or (2·3)^2. */
    public String toParenthesizedForm() {
        String base = "(" + roots.stream()
                .map(String::valueOf)
                .collect(Collectors.joining("·")) + ")";
        return exponent == 1 ? base : base + "^" + exponent;
    }

    @Override
    public String toString() {
        return reference == -1L ? toParenthesizedForm() : reference + "^" + exponent;
    }
}