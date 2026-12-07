package org.clprolf.smu.workers.impl;

import org.clprolf.framework.ClWorker;
import org.clprolf.smu.entities.SmuFraction;
import org.clprolf.smu.entities.SmuNumber;
import org.clprolf.smu.workers.SmuEngineWorker;
import org.clprolf.smu.workers.SmuNetworkStore;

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

    public void displaySmuNumberFundamentalForm(SmuNumber smuNumber) {
        System.out.println("Fundamental form: " + smuNumber.toFundamentalForm());
    }

    public void displaySmuNumberStrata(SmuNumber smuNumber) {
        System.out.println("Strata: " + smuNumber);
    }

    public void displaySmuNumberParenthesized(SmuNumber smuNumber) {
        System.out.println("Parenthesized: " + smuNumber.toParenthesizedForm());
    }

    public void displaySmuNumberPrincipalSurplus(SmuNumber smuNumber) {
        System.out.println("Principal surplus: " + smuNumber.principalSurplus());
    }
}