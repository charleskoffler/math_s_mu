package org.clprolf.smu.entities;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

/**
 * Elementary unit R^k: a square-free reference R raised to a common exponent k.
 */
public record Stratum(long reference, int exponent, Set<Long> roots) {

    public Stratum {
        Objects.requireNonNull(roots, "Roots cannot be null");
        roots = Collections.unmodifiableSet(new TreeSet<>(roots));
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
        return reference + "^" + exponent;
    }
}