package org.clprolf.smu.agents.impl;

import org.clprolf.framework.ClAgent;
import org.clprolf.smu.agents.SmuEngine;
import org.clprolf.smu.agents.SmuMixedEngine;
import org.clprolf.smu.entities.SmuFraction;
import org.clprolf.smu.entities.SmuMixedNumber;
import org.clprolf.smu.entities.SmuNumber;
import org.clprolf.smu.workers.SmuNetworkStore;

import java.util.Objects;

/**
 * Practical layer for mixed numbers (integer part + reduced proper fraction)
 * built on top of SmuEngine without modifying the theoretical core.
 *
 * Precondition for add/multiply/subtract: input SmuMixedNumber instances must be
 * normalized (fractionalPart absent or strictly less than 1).
 */
@ClAgent
public class SmuMixedEngineImpl implements SmuMixedEngine {

    private final SmuEngine engine;
    private final SmuNetworkStore store;

    public SmuMixedEngineImpl(SmuEngine engine, SmuNetworkStore store) {
        this.engine = Objects.requireNonNull(engine, "SmuEngine cannot be null");
        this.store = Objects.requireNonNull(store, "SmuNetworkStore cannot be null");
    }

    /**
     * Converts any SmuFraction into a normalized SmuMixedNumber.
     * Uses the 64-bit scalar bridge (Euclidean division) only when
     * the fraction is not already an exact integer.
     */
    @Override
    public SmuMixedNumber toMixedNumber(SmuFraction fraction) {
        Objects.requireNonNull(fraction, "The fraction cannot be null");

        SmuFraction reduced = engine.simplify(fraction);
        if (reduced.isInteger()) {
            // Works even beyond Long.MAX_VALUE (e.g., 30^10^9 / 6^10^9)
            return SmuMixedNumber.ofInteger(reduced.numerator());
        }

        long num;
        try {
            num = reduced.numerator().toExactLong();
        } catch (ArithmeticException e) {
            throw new ArithmeticException(
                    "Numerator exceeds 64-bit capacity: cannot extract integer part of " + reduced
            );
        }

        long den;
        try {
            den = reduced.denominator().toExactLong();
        } catch (ArithmeticException e) {
            // num <= Long.MAX_VALUE < den => strictly proper fraction (< 1)
            return SmuMixedNumber.ofFraction(reduced);
        }

        long quotient = num / den;
        long remainder = num % den; // guaranteed > 0 since reduced is not an integer

        if (quotient == 0L) {
            return SmuMixedNumber.ofFraction(reduced);
        }

        SmuNumber intPart = store.get(quotient);
        SmuNumber remNum = store.get(remainder);
        // gcd(remainder, den) == gcd(num, den) == 1: already irreducible,
        // and reuses reduced.denominator() directly without re-ingesting it into the store
        return new SmuMixedNumber(intPart, new SmuFraction(remNum, reduced.denominator()));
    }

    /**
     * Converts a SmuMixedNumber back into a reduced SmuFraction: I + a/b = (I * b + a) / b.
     */
    @Override
    public SmuFraction toFraction(SmuMixedNumber mixed) {
        Objects.requireNonNull(mixed, "The mixed number cannot be null");

        if (!mixed.hasIntegerPart()) {
            return engine.simplify(mixed.fractionalPart());
        }
        if (!mixed.hasFractionalPart()) {
            return new SmuFraction(mixed.integerPart(), SmuNumber.ONE);
        }

        SmuFraction frac = engine.simplify(mixed.fractionalPart());
        SmuNumber alignedInt = engine.multiply(mixed.integerPart(), frac.denominator());
        SmuNumber newNum = engine.add(alignedInt, frac.numerator());
        return engine.simplify(new SmuFraction(newNum, frac.denominator()));
    }

    /**
     * Adds two SmuMixedNumber instances while isolating the carry (0 or 1) on proper fractions.
     */
    @Override
    public SmuMixedNumber add(SmuMixedNumber x, SmuMixedNumber y) {
        Objects.requireNonNull(x, "x must not be null");
        Objects.requireNonNull(y, "y must not be null");

        SmuNumber carry = null;
        SmuFraction finalFrac = null;

        if (x.hasFractionalPart() && y.hasFractionalPart()) {
            SmuFraction fracSum = engine.add(x.fractionalPart(), y.fractionalPart());
            SmuMixedNumber normalized = toMixedNumber(fracSum);
            carry = normalized.integerPart();
            finalFrac = normalized.fractionalPart();
        } else if (x.hasFractionalPart()) {
            finalFrac = engine.simplify(x.fractionalPart());
        } else if (y.hasFractionalPart()) {
            finalFrac = engine.simplify(y.fractionalPart());
        }

        SmuNumber intSum = addNullable(x.integerPart(), y.integerPart());
        SmuNumber finalInt = addNullable(intSum, carry);

        return new SmuMixedNumber(finalInt, finalFrac);
    }

    /**
     * Multiplies two SmuMixedNumber instances via distributivity:
     * (I1 + F1)(I2 + F2) = I1*I2 + (I1*F2 + I2*F1) + F1*F2.
     * Cross terms are summed before splitting to preserve their shared GCD.
     */
    @Override
    public SmuMixedNumber multiply(SmuMixedNumber x, SmuMixedNumber y) {
        Objects.requireNonNull(x, "x must not be null");
        Objects.requireNonNull(y, "y must not be null");

        // 1. Purely multiplicative blocks (no addition or Euclidean division)
        SmuNumber mainInt = (x.hasIntegerPart() && y.hasIntegerPart())
                ? engine.multiply(x.integerPart(), y.integerPart())
                : null;

        SmuFraction fracProd = (x.hasFractionalPart() && y.hasFractionalPart())
                ? engine.multiply(x.fractionalPart(), y.fractionalPart()) // guaranteed < 1
                : null;

        // 2. Cross terms simplified morphologically before any addition
        SmuFraction cross1 = (x.hasIntegerPart() && y.hasFractionalPart())
                ? engine.divide(
                engine.multiply(x.integerPart(), y.fractionalPart().numerator()),
                y.fractionalPart().denominator()
        )
                : null;

        SmuFraction cross2 = (y.hasIntegerPart() && x.hasFractionalPart())
                ? engine.divide(
                engine.multiply(y.integerPart(), x.fractionalPart().numerator()),
                x.fractionalPart().denominator()
        )
                : null;

        SmuFraction crossSum;
        if (cross1 != null && cross2 != null) {
            crossSum = engine.add(cross1, cross2);
        } else {
            crossSum = (cross1 != null) ? cross1 : cross2;
        }

        // 3. Fractional normalization (final carry bounded to 0 or 1)
        SmuNumber crossInt = null;
        SmuNumber carry = null;
        SmuFraction finalFrac = fracProd;

        if (crossSum != null) {
            if (crossSum.isInteger()) {
                // Ideal case: zero Euclidean division
                crossInt = crossSum.numerator();
            } else {
                SmuMixedNumber splitCross = toMixedNumber(crossSum);
                crossInt = splitCross.integerPart();

                if (splitCross.hasFractionalPart() && fracProd != null) {
                    SmuFraction totalFrac = engine.add(splitCross.fractionalPart(), fracProd);
                    SmuMixedNumber splitFrac = toMixedNumber(totalFrac);
                    carry = splitFrac.integerPart();
                    finalFrac = splitFrac.fractionalPart();
                } else {
                    finalFrac = splitCross.hasFractionalPart()
                            ? splitCross.fractionalPart()
                            : fracProd;
                }
            }
        }

        // 4. Final integer recomposition (small terms first)
        SmuNumber extraInt = addNullable(crossInt, carry);
        SmuNumber finalInt = addNullable(mainInt, extraInt);

        return new SmuMixedNumber(finalInt, finalFrac);
    }

    /**
     * Strictly subtracts two SmuMixedNumber instances (x > y), with borrow handling.
     * Precondition: inputs are normalized (fractionalPart absent or < 1).
     * Throws ArithmeticException if x <= y or if an irreducible residue overflows
     * 64-bit scalar capacity (or exceeds the store limit).
     */
    @Override
    public SmuMixedNumber subtract(SmuMixedNumber x, SmuMixedNumber y) {
        Objects.requireNonNull(x, "x must not be null");
        Objects.requireNonNull(y, "y must not be null");

        if (x.equals(y)) {
            throw new ArithmeticException(
                    "Difference is zero (x == y): S_mu domain is restricted to strictly positive values."
            );
        }

        // 1. Difference of integer parts (no scalar bridge if equal)
        SmuNumber intDiff;
        if (Objects.equals(x.integerPart(), y.integerPart())) {
            intDiff = null;
        } else if (!x.hasIntegerPart()) {
            // x < 1 <= y (since fractionalPart < 1 and y.integerPart() >= 1)
            throw new ArithmeticException("Non-positive difference: x < 1 <= y.");
        } else if (!y.hasIntegerPart()) {
            intDiff = x.integerPart();
        } else {
            // Throws ArithmeticException if x.integerPart() < y.integerPart()
            intDiff = engine.subtract(x.integerPart(), y.integerPart());
        }

        // 2. Equal integer parts: no borrow possible
        if (intDiff == null) {
            if (!x.hasFractionalPart()) {
                throw new ArithmeticException("Non-positive difference (x < y).");
            }
            if (!y.hasFractionalPart()) {
                return SmuMixedNumber.ofFraction(engine.simplify(x.fractionalPart()));
            }
            SmuFraction fracDiff = engine.subtract(x.fractionalPart(), y.fractionalPart());
            return SmuMixedNumber.ofFraction(fracDiff);
        }

        // 3. y is a pure integer: no borrow possible
        if (!y.hasFractionalPart()) {
            return x.hasFractionalPart()
                    ? new SmuMixedNumber(intDiff, engine.simplify(x.fractionalPart()))
                    : SmuMixedNumber.ofInteger(intDiff);
        }

        // 4. Pure borrow: x is a pure integer, y has a fraction -> (intDiff - 1) + (1 - F2)
        if (!x.hasFractionalPart()) {
            SmuNumber borrowedInt = subtractOne(intDiff);
            SmuFraction complement = engine.subtract(SmuFraction.ONE, y.fractionalPart());
            return new SmuMixedNumber(borrowedInt, complement);
        }

        // 5. Both fractions present with intDiff >= 1
        SmuFraction s1 = engine.simplify(x.fractionalPart());
        SmuFraction s2 = engine.simplify(y.fractionalPart());

        if (s1.equals(s2)) {
            // Exact cancellation without borrow or scalar bridge
            return SmuMixedNumber.ofInteger(intDiff);
        }

        // Compare via common denominator and GCD extraction (avoids confusing a
        // non-positive difference exception with a scalar/store overflow)
        SmuNumber commonDenom = engine.lcm(s1.denominator(), s2.denominator());
        SmuNumber factor1 = engine.divide(commonDenom, s1.denominator()).numerator();
        SmuNumber factor2 = engine.divide(commonDenom, s2.denominator()).numerator();
        SmuNumber adj1 = engine.multiply(s1.numerator(), factor1);
        SmuNumber adj2 = engine.multiply(s2.numerator(), factor2);

        SmuNumber commonGcd = engine.gcd(adj1, adj2);
        long u = engine.divide(adj1, commonGcd).numerator().toExactLong();
        long v = engine.divide(adj2, commonGcd).numerator().toExactLong();

        if (u > v) {
            // No borrow: F1 - F2 = G * (u - v) / L
            SmuNumber diffNum = engine.multiply(commonGcd, store.get(u - v));
            SmuFraction finalFrac = engine.simplify(new SmuFraction(diffNum, commonDenom));
            return new SmuMixedNumber(intDiff, finalFrac);
        }

        // Borrow (u < v): (intDiff - 1) + (1 - (F2 - F1))
        SmuNumber borrowedInt = subtractOne(intDiff);
        SmuNumber gapNum = engine.multiply(commonGcd, store.get(v - u));
        SmuFraction gapFrac = engine.simplify(new SmuFraction(gapNum, commonDenom));
        SmuFraction finalFrac = engine.subtract(SmuFraction.ONE, gapFrac);
        return new SmuMixedNumber(borrowedInt, finalFrac);
    }

    private SmuNumber subtractOne(SmuNumber value) {
        return value.isOne() ? null : engine.subtract(value, SmuNumber.ONE);
    }

    private SmuNumber addNullable(SmuNumber a, SmuNumber b) {
        if (a == null) return b;
        if (b == null) return a;
        return engine.add(a, b);
    }
}