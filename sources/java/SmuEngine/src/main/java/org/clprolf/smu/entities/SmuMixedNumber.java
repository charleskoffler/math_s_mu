package org.clprolf.smu.entities;

import java.util.Objects;

/**
 * Strictly positive rational number decomposed into an integer part (SmuNumber)
 * and a reduced proper fractional part (SmuFraction < 1).
 * Either component may be null (indicating an absent integer or fractional part),
 * but never both simultaneously.
 */
public record SmuMixedNumber(SmuNumber integerPart, SmuFraction fractionalPart) {

    public SmuMixedNumber {
        if (integerPart == null && fractionalPart == null) {
            throw new IllegalArgumentException(
                    "A SmuMixedNumber must have an integer part, a fractional part, or both."
            );
        }
    }

    public static SmuMixedNumber ofInteger(SmuNumber integerPart) {
        return new SmuMixedNumber(Objects.requireNonNull(integerPart), null);
    }

    public static SmuMixedNumber ofFraction(SmuFraction fractionalPart) {
        return new SmuMixedNumber(null, Objects.requireNonNull(fractionalPart));
    }

    public boolean hasIntegerPart() { return integerPart != null; }
    public boolean hasFractionalPart() { return fractionalPart != null; }

    @Override
    public String toString() {
        if (fractionalPart == null) return integerPart.toString();
        if (integerPart == null) return fractionalPart.toString();
        return integerPart + " + " + fractionalPart;
    }
}