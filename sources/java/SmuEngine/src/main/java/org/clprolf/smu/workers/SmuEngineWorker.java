package org.clprolf.smu.workers;

import org.clprolf.framework.ClFamily;
import org.clprolf.framework.ClWorker;
import org.clprolf.smu.entities.SmuFraction;
import org.clprolf.smu.entities.SmuNumber;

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
}