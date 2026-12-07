package org.clprolf.smu.agents.impl;

import org.clprolf.framework.ClAgent;
import org.clprolf.smu.agents.SmuEngine;
import org.clprolf.smu.entities.SmuFraction;
import org.clprolf.smu.entities.SmuNumber;
import org.clprolf.smu.entities.Stratum;
import org.clprolf.smu.workers.SmuEngineWorker;

import java.util.*;
import java.util.stream.Collectors;

@ClAgent
public class SmuEngineImpl implements SmuEngine {

    private final SmuEngineWorker smuWorker;

    private boolean traceMode;

    public SmuEngineImpl(SmuEngineWorker smuWorker) {
        this(smuWorker, false);
    }

    public SmuEngineImpl(SmuEngineWorker smuWorker, boolean traceMode) {
        this.smuWorker = smuWorker;
        Objects.requireNonNull(smuWorker.getStore(), "The S_mu store cannot be null");
        this.traceMode = traceMode;
    }

    public void setTraceMode(boolean traceMode) {
        this.traceMode = traceMode;
    }

    @Override
    public SmuFraction simplify(long numerator, long denominator) {
        return simplify(smuWorker.getStore().fraction(numerator, denominator));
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
        List<Stratum> mergedNum = new ArrayList<>(a.numerator().strata());
        mergedNum.addAll(b.numerator().strata());

        List<Stratum> mergedDen = new ArrayList<>(a.denominator().strata());
        mergedDen.addAll(b.denominator().strata());

        return simplify(new SmuFraction(
                canonicalize(new SmuNumber(mergedNum)),
                canonicalize(new SmuNumber(mergedDen))
        ));
    }

    /** Splits a stratum after cancelling a subset of roots at exponent kCancelled. */
    private List<Stratum> splitStratum(Stratum stratum, Set<Long> cancelledRoots, int cancelledExponent) {
        List<Stratum> residues = new ArrayList<>(2);

        Set<Long> sparedRoots = new TreeSet<>(stratum.roots());
        sparedRoots.removeAll(cancelledRoots);
        if (!sparedRoots.isEmpty()) {
            residues.add(new Stratum(productOfRoots(sparedRoots), stratum.exponent(), sparedRoots));
        }

        int remainingExponent = stratum.exponent() - cancelledExponent;
        if (remainingExponent > 0) {
            residues.add(new Stratum(productOfRoots(cancelledRoots), remainingExponent, cancelledRoots));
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

    private long productOfRoots(Set<Long> roots) {
        long product = 1L;
        for (long r : roots) {
            product *= r;
        }
        return product;
    }

    private String formatStrata(List<Stratum> list) {
        if (list.isEmpty()) return "1";
        return list.stream()
                .map(Stratum::toString)
                .collect(Collectors.joining(" · "));
    }
}