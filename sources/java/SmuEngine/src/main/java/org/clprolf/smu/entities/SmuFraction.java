package org.clprolf.smu.entities;

import java.util.Objects;

/**
 * Immutable rational pair formed by a stratified numerator and denominator.
 */
public record SmuFraction(SmuNumber numerator, SmuNumber denominator) {

    public static final SmuFraction ONE =
            new SmuFraction(SmuNumber.ONE, SmuNumber.ONE);

    public SmuFraction {
        Objects.requireNonNull(numerator, "The numerator cannot be null");
        Objects.requireNonNull(denominator, "The denominator cannot be null");
    }

    @Override
    public String toString() {
        return "(" + numerator + ") / (" + denominator + ")";
    }

    /**
     * For a fraction in reduced form (such as that returned by `simplify` or `divide`), the fraction is an integer if and only if its denominator is 1
     * @return
     */
    public boolean isInteger() {
        return denominator.isOne();
    }
}