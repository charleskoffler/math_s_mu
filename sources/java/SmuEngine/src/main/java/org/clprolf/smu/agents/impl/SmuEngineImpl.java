package org.clprolf.smu.agents.impl;

import org.clprolf.framework.ClAgent;
import org.clprolf.smu.agents.SmuEngine;
import org.clprolf.smu.entities.SmuFraction;
import org.clprolf.smu.entities.SmuNumber;
import org.clprolf.smu.entities.Stratum;
import org.clprolf.smu.workers.SmuEngineWorker;
import org.clprolf.smu.workers.SmuNetworkStore;

import java.util.*;
import java.util.stream.Collectors;

@ClAgent
public class SmuEngineImpl implements SmuEngine {

    private final SmuEngineWorker smuWorker;
    private final SmuNetworkStore store;

    private boolean traceMode;

    public SmuEngineImpl(SmuEngineWorker smuWorker) {
        this(smuWorker, false);
    }

    public SmuEngineImpl(SmuEngineWorker smuWorker, boolean traceMode) {
        this.smuWorker = smuWorker;
        Objects.requireNonNull(smuWorker.getStore(), "The S_mu store cannot be null");
        store = smuWorker.getStore();
        this.traceMode = traceMode;
    }

    public void setTraceMode(boolean traceMode) {
        this.traceMode = traceMode;
    }

    @Override
    public SmuFraction simplify(long numerator, long denominator) {
        return simplify(store.fraction(numerator, denominator));
    }

    @Override
    public SmuFraction simplify(SmuFraction fraction) {
        Objects.requireNonNull(fraction, "The fraction cannot be null");

        List<Stratum> num = new ArrayList<>(fraction.numerator().strata());
        List<Stratum> den = new ArrayList<>(fraction.denominator().strata());

        int step = 0;
        if (traceMode) {
            System.out.println("[S_mu Trace] Start : (" + formatStrata(num) + ") / (" + formatStrata(den) + ")");
        }

        boolean modified;
        do {
            modified = false;
            outerLoop:
            for (int i = 0; i < num.size(); i++) {
                Stratum sNum = num.get(i);
                for (int j = 0; j < den.size(); j++) {
                    Stratum sDen = den.get(j);

                    Set<Long> commonRoots = new TreeSet<>(sNum.roots());
                    commonRoots.retainAll(sDen.roots());

                    if (!commonRoots.isEmpty()) {
                        int kCancelled = Math.min(sNum.exponent(), sDen.exponent());

                        List<Stratum> numResidues = splitStratum(sNum, commonRoots, kCancelled);
                        List<Stratum> denResidues = splitStratum(sDen, commonRoots, kCancelled);

                        step++;
                        if (traceMode) {
                            System.out.println("[S_mu Trace] Step " + step + " : "
                                    + sNum + " vs " + sDen
                                    + " | common=" + commonRoots + " (k=" + kCancelled + ")"
                                    + " -> residues num=" + (numResidues.isEmpty() ? "Ø" : numResidues)
                                    + ", den=" + (denResidues.isEmpty() ? "Ø" : denResidues));
                        }

                        num.remove(i);
                        num.addAll(i, numResidues);

                        den.remove(j);
                        den.addAll(j, denResidues);

                        if (traceMode) {
                            System.out.println("             State  : (" + formatStrata(num) + ") / (" + formatStrata(den) + ")");
                        }

                        modified = true;
                        break outerLoop;
                    }
                }
            }
        } while (modified);

        SmuFraction result = new SmuFraction(canonicalize(num), canonicalize(den));
        if (traceMode) {
            System.out.println("[S_mu Trace] Canonical (" + step + " split(s)) : " + result);
        }
        return result;
    }

    @Override
    public SmuFraction multiply(SmuFraction a, SmuFraction b) {
        Objects.requireNonNull(a, "a must not be null");
        Objects.requireNonNull(b, "b must not be null");

        return simplify(new SmuFraction(
                multiply(a.numerator(), b.numerator()),
                multiply(a.denominator(), b.denominator())
        ));
    }

    @Override
    public SmuNumber multiply(SmuNumber a, SmuNumber b) {
        Objects.requireNonNull(a, "a must not be null");
        Objects.requireNonNull(b, "b must not be null");
        if (a.isOne()) {
            return b;
        }
        if (b.isOne()) {
            return a;
        }

        List<Stratum> merged = new ArrayList<>(a.strata().size() + b.strata().size());
        merged.addAll(a.strata());
        merged.addAll(b.strata());

        return canonicalize(new SmuNumber(merged));
    }

    @Override
    public SmuFraction divide(SmuNumber dividend, SmuNumber divisor) {
        Objects.requireNonNull(dividend, "dividend must not be null");
        Objects.requireNonNull(divisor, "divisor must not be null");
        return simplify(new SmuFraction(dividend, divisor));
    }

    @Override
    public SmuFraction divide(SmuFraction dividend, SmuFraction divisor) {
        Objects.requireNonNull(dividend, "dividend must not be null");
        Objects.requireNonNull(divisor, "divisor must not be null");
        SmuFraction reciprocal = new SmuFraction(divisor.denominator(), divisor.numerator());
        return multiply(dividend, reciprocal);
    }

    @Override
    public SmuNumber pow(SmuNumber base, int exponent) {
        Objects.requireNonNull(base, "base must not be null");
        if (exponent < 0) {
            throw new IllegalArgumentException("Exponent must be >= 0");
        }
        if (exponent == 0 || base.isOne()) {
            return new SmuNumber(List.of());
        }
        if (exponent == 1) {
            return base;
        }

        List<Stratum> scaled = base.strata().stream()
                .map(s -> new Stratum(
                        s.reference(),
                        Math.multiplyExact(s.exponent(), exponent),
                        s.roots()
                ))
                .toList();

        return new SmuNumber(scaled);
    }

    @Override
    public SmuNumber factorial(int n) {
        SmuNumber acc = store.get(1);
        for (int i = 2; i <= n; i++) {
            acc = multiply(acc, store.get(i));
        }
        return acc;
    }

    @Override
    public SmuNumber euclidWithSmuTrace(int a, int b) {
        if (a <= 0 || b <= 0) {
            throw new IllegalArgumentException("Inputs must be strictly positive");
        }
        int step = 1;
        smuWorker.displayEuclidStart(a, b);

        while (b != 0) {
            int q = a / b;
            int r = a % b;

            SmuNumber sa = (a == 1) ? new SmuNumber(List.of()) : store.get(a);
            SmuNumber sb = (b == 1) ? new SmuNumber(List.of()) : store.get(b);

            Set<Long> rootsA = extractAllRoots(sa);
            Set<Long> rootsB = extractAllRoots(sb);
            Set<Long> sharedRoots = new TreeSet<>(rootsA);
            sharedRoots.retainAll(rootsB);

            smuWorker.displayEuclidStep(step++, a, b, q, r, sa, sb, rootsA, rootsB, sharedRoots);

            a = b;
            b = r;
        }

        SmuNumber result = (a == 1) ? new SmuNumber(List.of()) : store.get(a);
        smuWorker.displayEuclidResult(a, result);
        return result;
    }

    @Override
    public SmuNumber lcm(SmuNumber a, SmuNumber b) {
        if (a.isOne()) return b;
        if (b.isOne()) return a;
        if (a.equals(b)) return a;

        List<Stratum> strataA = a.strata();
        List<Stratum> strataB = b.strata();
        List<Stratum> merged = new ArrayList<>(strataA.size() + strataB.size());

        int i = 0;
        int j = 0;
        int remA = strataA.getFirst().exponent();
        int remB = strataB.getFirst().exponent();

        // 1. Level-by-level set union across overlapping stratum heights
        while (i < strataA.size() && j < strataB.size()) {
            int slice = Math.min(remA, remB);
            Set<Long> combinedRoots = unionRoots(
                    strataA.get(i).roots(),
                    strataB.get(j).roots()
            );

            appendOrMergeStratum(merged, combinedRoots, slice);

            remA -= slice;
            remB -= slice;

            if (remA == 0) {
                i++;
                if (i < strataA.size()) {
                    remA = strataA.get(i).exponent();
                }
            }
            if (remB == 0) {
                j++;
                if (j < strataB.size()) {
                    remB = strataB.get(j).exponent();
                }
            }
        }

        // 2. Append remaining strata from the taller operand (R U emptySet = R)
        if (i < strataA.size()) {
            appendOrMergeStratum(merged, strataA.get(i).roots(), remA);
            for (int k = i + 1; k < strataA.size(); k++) {
                Stratum tail = strataA.get(k);
                appendOrMergeStratum(merged, tail.roots(), tail.exponent());
            }
        }

        if (j < strataB.size()) {
            appendOrMergeStratum(merged, strataB.get(j).roots(), remB);
            for (int k = j + 1; k < strataB.size(); k++) {
                Stratum tail = strataB.get(k);
                appendOrMergeStratum(merged, tail.roots(), tail.exponent());
            }
        }

        return new SmuNumber(List.copyOf(merged));
    }

    @Override
    public SmuNumber gcd(SmuNumber a, SmuNumber b) {
        if (a.isOne() || b.isOne()) return SmuNumber.ONE;
        if (a.equals(b)) return a;

        List<Stratum> strataA = a.strata();
        List<Stratum> strataB = b.strata();

        // Stratum 0 holds all roots of each number: this first comparison captures
        // the complete set of candidate common roots (no new root can ever appear later)
        Set<Long> commonRoots = intersectRoots(
                strataA.getFirst().roots(),
                strataB.getFirst().roots()
        );
        if (commonRoots.isEmpty()) {
            return SmuNumber.ONE;
        }

        List<Stratum> common = new ArrayList<>(Math.min(strataA.size(), strataB.size()));
        int i = 0;
        int j = 0;
        int updatedExponentA = strataA.getFirst().exponent();
        int updatedExponentB = strataB.getFirst().exponent();

        while (i < strataA.size() && j < strataB.size()) {
            int commonExponent = Math.min(updatedExponentA, updatedExponentB);
            appendOrMergeStratum(common, commonRoots, commonExponent);

            // Consume the shared height. Any positive remainder still potentially carries copies
            // of common roots for upcoming strata; we keep the original stratum unpruned in memory
            // rather than crossing out eliminated roots (lazy filtering happens on the next intersection)
            updatedExponentA -= commonExponent;
            updatedExponentB -= commonExponent;

            if (updatedExponentA == 0) {
                i++;
                if (i < strataA.size()) {
                    updatedExponentA = strataA.get(i).exponent();
                }
            }
            if (updatedExponentB == 0) {
                j++;
                if (j < strataB.size()) {
                    updatedExponentB = strataB.get(j).exponent();
                }
            }

            // Re-intersecting the raw strata lazily drops both newly missing roots and any
            // already-eliminated roots still sitting in the unpruned remainder stratum
            if (i < strataA.size() && j < strataB.size()) {
                commonRoots = intersectRoots(
                        strataA.get(i).roots(),
                        strataB.get(j).roots()
                );
                // Monotonicity invariant: once empty, no deeper slice can share any root
                if (commonRoots.isEmpty()) {
                    break;
                }
            }
        }

        return new SmuNumber(List.copyOf(common));
    }

    private void appendOrMergeStratum(
            List<Stratum> target,
            Set<Long> roots,
            int exponent) {
        if (exponent <= 0 || roots.isEmpty()) {
            return;
        }
        if (!target.isEmpty()) {
            Stratum last = target.getLast();
            if (last.roots().equals(roots)) {
                int combinedExp = Math.addExact(last.exponent(), exponent);
                target.set(target.size() - 1, Stratum.of(last.roots(), combinedExp));
                return;
            }
        }
        target.add(Stratum.of(roots, exponent));
    }

    private long toExactLong(SmuNumber number) {
        if (number.isOne()) {
            return 1L;
        }
        long result = 1L;
        for (Stratum stratum : number.strata()) {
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

    private Set<Long> unionRoots(Set<Long> rootsA, Set<Long> rootsB) {
        Set<Long> union = new TreeSet<>(rootsA);
        union.addAll(rootsB);
        return union;
    }

    private Set<Long> intersectRoots(Set<Long> rootsA, Set<Long> rootsB) {
        Set<Long> intersection = new TreeSet<>(rootsA);
        intersection.retainAll(rootsB);
        return intersection;
    }

    @Override
    public SmuNumber add(SmuNumber a, SmuNumber b) {
        // 1. Extract the common multiplicative core G = gcd(a, b) in O(m)
        SmuNumber common = gcd(a, b);

        // 2. Compute coprime residues: u = a / G, v = b / G
        SmuNumber uSmu = divide(a, common).numerator();
        SmuNumber vSmu = divide(b, common).numerator();

        // 3. Cross the scalar additive bridge with strict 64-bit overflow checks
        long u = toExactLong(uSmu);
        long v = toExactLong(vSmu);
        long residueSum;
        try {
            residueSum = Math.addExact(u, v);
        } catch (ArithmeticException e) {
            throw new ArithmeticException(
                    "Irreducible coprime residue (u + v) overflows 64-bit scalar capacity."
            );
        }

        // 4. Re-ingest the scalar sum into the S_mu network store
        SmuNumber sumStrata;
        try {
            sumStrata = store.get(residueSum);
        } catch (RuntimeException e) {
            throw new ArithmeticException(
                    "Irreducible coprime residue (" + residueSum + ") exceeds SmuNetworkStore boundary."
            );
        }

        smuWorker.logHybridAddition(a, b, common, u, v, sumStrata);

        // 5. Structural re-multiplication: G * (u + v)
        return multiply(common, sumStrata);
    }

    @Override
    public SmuFraction add(SmuFraction f1, SmuFraction f2) {
        SmuFraction s1 = simplify(f1);
        SmuFraction s2 = simplify(f2);

        // 1. Structural common denominator: L = lcm(B, D)
        SmuNumber commonDenom = lcm(s1.denominator(), s2.denominator());

        // 2. Align numerators without positional expansion
        SmuNumber factor1 = divide(commonDenom, s1.denominator()).numerator();
        SmuNumber factor2 = divide(commonDenom, s2.denominator()).numerator();

        SmuNumber adjustedNum1 = multiply(s1.numerator(), factor1);
        SmuNumber adjustedNum2 = multiply(s2.numerator(), factor2);

        // 3. Hybrid addition of aligned numerators (automatically factors out their GCD)
        SmuNumber rawNumeratorSum = add(adjustedNum1, adjustedNum2);

        // 4. Final reduction in case (u + v) shares prime roots with L
        return simplify(new SmuFraction(rawNumeratorSum, commonDenom));
    }

    @Override
    public SmuNumber subtract(SmuNumber a, SmuNumber b) {
        // 1. Fast O(m) short-circuit when a == b (zero is outside the strictly positive domain)
        if (a.equals(b)) {
            throw new ArithmeticException(
                    "Difference is zero (a == b): S_mu domain is restricted to strictly positive values."
            );
        }

        // 2. Extract the common multiplicative core G = gcd(a, b)
        SmuNumber common = gcd(a, b);

        // 3. Compute coprime residues: u = a / G, v = b / G
        SmuNumber uSmu = divide(a, common).numerator();
        SmuNumber vSmu = divide(b, common).numerator();

        // 4. Scalar evaluation and strict positivity check (u > v)
        long u = toExactLong(uSmu);
        long v = toExactLong(vSmu);

        if (u <= v) {
            throw new ArithmeticException(
                    "Non-positive difference (u <= v: " + u + " <= " + v + "): " +
                            "S_mu domain is restricted to strictly positive values."
            );
        }

        // Guaranteed overflow-free since 1 <= (u - v) < u <= Long.MAX_VALUE
        long residueDiff = u - v;

        // 5. Re-ingest the scalar difference into the S_mu network store
        SmuNumber diffStrata;
        try {
            diffStrata = store.get(residueDiff);
        } catch (RuntimeException e) {
            throw new ArithmeticException(
                    "Irreducible coprime residue (" + residueDiff + ") exceeds SmuNetworkStore boundary."
            );
        }

        smuWorker.logHybridSubtraction(a, b, common, u, v, diffStrata);

        // 6. Structural re-multiplication: G * (u - v)
        return multiply(common, diffStrata);
    }

    @Override
    public SmuFraction subtract(SmuFraction f1, SmuFraction f2) {
        SmuFraction s1 = simplify(f1);
        SmuFraction s2 = simplify(f2);

        // 1. Structural common denominator: L = lcm(B, D)
        SmuNumber commonDenom = lcm(s1.denominator(), s2.denominator());

        // 2. Align numerators without positional expansion
        SmuNumber factor1 = divide(commonDenom, s1.denominator()).numerator();
        SmuNumber factor2 = divide(commonDenom, s2.denominator()).numerator();

        SmuNumber adjustedNum1 = multiply(s1.numerator(), factor1);
        SmuNumber adjustedNum2 = multiply(s2.numerator(), factor2);

        // 3. Hybrid subtraction (enforces u > v and extracts the GCD of aligned numerators)
        SmuNumber rawNumeratorDiff = subtract(adjustedNum1, adjustedNum2);

        // 4. Final reduction to absorb any new shared factors between (u - v) and L
        return simplify(new SmuFraction(rawNumeratorDiff, commonDenom));
    }

    private Set<Long> extractAllRoots(SmuNumber n) {
        Set<Long> all = new TreeSet<>();
        for (Stratum s : n.strata()) {
            all.addAll(s.roots());
        }
        return all;
    }

    /** Splits a stratum after cancelling a subset of roots at exponent kCancelled. */
    private List<Stratum> splitStratum(Stratum stratum, Set<Long> cancelledRoots, int cancelledExponent) {
        List<Stratum> residues = new ArrayList<>(2);

        Set<Long> sparedRoots = new TreeSet<>(stratum.roots());
        sparedRoots.removeAll(cancelledRoots);
        if (!sparedRoots.isEmpty()) {
            residues.add(Stratum.of(sparedRoots, stratum.exponent()));
        }

        int remainingExponent = stratum.exponent() - cancelledExponent;
        if (remainingExponent > 0) {
            residues.add(Stratum.of(cancelledRoots, remainingExponent));
        }

        return residues;
    }

    private SmuNumber canonicalize(SmuNumber smuNumIn) {
        return canonicalize(smuNumIn.strata());
    }

    /**
     * Condenses and reorganizes a list of raw strata into S_mu canonical form
     * (square-free bases R and strictly nested strata), without querying the network.
     *
     * @param rawStrata Each stratum must contain exclusively prime roots.
     * @return The canonical {@code SmuNumber} representing the product of the given strata,
     *         or an empty number (representing 1) if the list is empty.
     */
    private SmuNumber canonicalize(List<Stratum> rawStrata) {
        if (rawStrata.isEmpty()) return new SmuNumber(List.of());
        Map<Long, Integer> exponents = new TreeMap<>();
        for (Stratum stratum : rawStrata) {
            for (long root : stratum.roots()) {
                exponents.merge(root, stratum.exponent(), Integer::sum);
            }
        }
        return SmuNumber.fromPrimeFactorization(exponents);
    }

    private String formatStrata(List<Stratum> list) {
        if (list.isEmpty()) return "1";
        return list.stream()
                .map(Stratum::toString)
                .collect(Collectors.joining(" · "));
    }
}