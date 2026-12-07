package org.clprolf.smu.entities;

import java.util.Objects;

/**
 * Immutable rational pair formed by a stratified numerator and denominator.
 */
public record SmuFraction(SmuNumber numerator, SmuNumber denominator) {

    public SmuFraction {
        Objects.requireNonNull(numerator, "The numerator cannot be null");
        Objects.requireNonNull(denominator, "The denominator cannot be null");
    }

    @Override
    public String toString() {
        return "(" + numerator + ") / (" + denominator + ")";
    }
}