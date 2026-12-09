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
    public SmuNumber gcd(SmuNumber a, SmuNumber b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Operands must not be null");
        }
        List<Stratum> remA = new ArrayList<>(a.strata());
        List<Stratum> remB = new ArrayList<>(b.strata());
        List<Stratum> commonBlocks = new ArrayList<>();

        boolean reduced;
        do {
            reduced = false;
            for (int i = 0; i < remA.size() && !reduced; i++) {
                Stratum sa = remA.get(i);
                for (int j = 0; j < remB.size(); j++) {
                    Stratum sb = remB.get(j);

                    Set<Long> commonRoots = new TreeSet<>(sa.roots());
                    commonRoots.retainAll(sb.roots());

                    if (!commonRoots.isEmpty()) {
                        int k = Math.min(sa.exponent(), sb.exponent());
                        commonBlocks.add(Stratum.of(commonRoots, k));

                        peelBlock(remA, i, commonRoots, k);
                        peelBlock(remB, j, commonRoots, k);

                        reduced = true;
                        break;
                    }
                }
            }
        } while (reduced);

        // Bonus: upon exiting the loop, remA equals a / gcd and remB equals b / gcd
        return canonicalize(commonBlocks);
    }

    private void peelBlock(List<Stratum> strata, int index, Set<Long> commonRoots, int k) {
        Stratum current = strata.remove(index);
        int remExp = current.exponent() - k;

        Set<Long> remRoots = new TreeSet<>(current.roots());
        remRoots.removeAll(commonRoots);

        if (!remRoots.isEmpty()) {
            strata.add(index, Stratum.of(remRoots, current.exponent()));
        }
        if (remExp > 0) {
            strata.add(index, Stratum.of(commonRoots, remExp));
        }
    }

    @Override
    public SmuNumber euclidWithSmuTrace(int a, int b, SmuNetworkStore store) {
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