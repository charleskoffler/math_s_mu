package org.clprolf.smu.workers.impl;

import org.clprolf.framework.ClWorker;
import org.clprolf.smu.entities.SmuFraction;
import org.clprolf.smu.entities.SmuNumber;
import org.clprolf.smu.workers.SmuEngineWorker;
import org.clprolf.smu.workers.SmuNetworkStore;

import java.util.Set;

@ClWorker
public class SmuEngineWorkerImpl implements SmuEngineWorker {
    private final SmuNetworkStore store;

    public SmuNetworkStore getStore() {
        return store;
    }

    public SmuEngineWorkerImpl(SmuNetworkStore store) {
        this.store = store;
    }

    @Override
    public void displayStratifiedFraction(SmuFraction fract) {
        System.out.println("Stratified fraction: " + fract);
    }

    @Override
    public void displayParenthesizedFraction(SmuFraction fract) {
        System.out.println("Parenthesized fraction: ("
                + fract.numerator().toParenthesizedForm() + ") / ("
                + fract.denominator().toParenthesizedForm() + ")");
    }

    @Override
    public void displayFractionAsValue(SmuFraction fract) {
        System.out.println("Numerical value: "
                + fract.numerator().value() + "/" + fract.denominator().value());
    }

    @Override
    public void displaySmuNumberFundamentalForm(SmuNumber smuNumber) {
        System.out.println("Fundamental form: " + smuNumber.toFundamentalForm());
    }

    @Override
    public void displaySmuNumberStrata(SmuNumber smuNumber) {
        System.out.println("Strata: " + smuNumber);
    }

    @Override
    public void displaySmuNumberParenthesized(SmuNumber smuNumber) {
        System.out.println("Parenthesized: " + smuNumber.toParenthesizedForm());
    }

    @Override
    public void displaySmuNumberPrincipalSurplus(SmuNumber smuNumber) {
        System.out.println("Principal surplus: " + smuNumber.principalSurplus());
    }

    @Override
    public void displayEuclidStart(int a, int b) {
        System.out.println("=== S_mu X-Ray of Euclid's Algorithm: GCD(" + a + ", " + b + ") ===");
    }

    @Override
    public void displayEuclidStep(int step, int a, int b, int q, int r,
                                  SmuNumber sa, SmuNumber sb,
                                  Set<Long> rootsA, Set<Long> rootsB, Set<Long> sharedRoots) {
        System.out.printf("Step %d: %d = %d * %d + %d%n", step, a, b, q, r);
        System.out.printf("   a = %-18s | Roots(a) = %s%n", sa, rootsA);
        System.out.printf("   b = %-18s | Roots(b) = %s%n", sb, rootsB);
        System.out.printf("   Invariant core (Roots(a) ∩ Roots(b)) = %s%n", sharedRoots);
    }

    @Override
    public void displayEuclidResult(int gcdValue, SmuNumber result) {
        System.out.println("Final result: " + gcdValue + " -> " + result);
    }

    @Override
    public void logHybridAddition(
            SmuNumber a,
            SmuNumber b,
            SmuNumber commonGcd,
            long u,
            long v,
            SmuNumber residueSumStrata) {
        System.out.println("[S_mu Hybrid Addition]");
        System.out.println("  Operands      : " + a + "  +  " + b);
        System.out.println("  Extracted GCD : " + commonGcd + " (" + commonGcd.toParenthesizedForm() + ")");
        System.out.println("  Scalar Bridge : " + u + " + " + v + " = " + (u + v) + " -> " + residueSumStrata);
    }

    @Override
    public void logHybridSubtraction(
            SmuNumber a,
            SmuNumber b,
            SmuNumber commonGcd,
            long u,
            long v,
            SmuNumber residueDiffStrata) {
        System.out.println("[S_mu Hybrid Subtraction]");
        System.out.println("  Operands      : " + a + "  -  " + b);
        System.out.println("  Extracted GCD : " + commonGcd + " (" + commonGcd.toParenthesizedForm() + ")");
        System.out.println("  Scalar Bridge : " + u + " - " + v + " = " + (u - v) + " -> " + residueDiffStrata);
    }
}