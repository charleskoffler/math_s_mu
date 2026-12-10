package org.clprolf.smu.workers;

import org.clprolf.framework.ClFamily;
import org.clprolf.framework.ClWorker;
import org.clprolf.smu.entities.SmuFraction;
import org.clprolf.smu.entities.SmuNumber;

import java.util.Set;

@ClWorker
@ClFamily
public interface SmuEngineWorker {
    void displayStratifiedFraction(SmuFraction fract);

    void displayParenthesizedFraction(SmuFraction fract);

    void displayFractionAsValue(SmuFraction fract);

    SmuNetworkStore getStore();

    void displaySmuNumberFundamentalForm(SmuNumber smuNumber);

    void displaySmuNumberStrata(SmuNumber smuNumber);

    void displaySmuNumberParenthesized(SmuNumber smuNumber);

    void displaySmuNumberPrincipalSurplus(SmuNumber smuNumber);

    void displayEuclidStart(int a, int b);

    void displayEuclidStep(int step, int a, int b, int q, int r,
                           SmuNumber sa, SmuNumber sb,
                           Set<Long> rootsA, Set<Long> rootsB, Set<Long> sharedRoots);

    void displayEuclidResult(int gcdValue, SmuNumber result);

    void logHybridAddition(
            SmuNumber a,
            SmuNumber b,
            SmuNumber commonGcd,
            long u,
            long v,
            SmuNumber residueSumStrata
    );

    void logHybridSubtraction(
            SmuNumber a,
            SmuNumber b,
            SmuNumber commonGcd,
            long u,
            long v,
            SmuNumber residueDiffStrata
    );
}