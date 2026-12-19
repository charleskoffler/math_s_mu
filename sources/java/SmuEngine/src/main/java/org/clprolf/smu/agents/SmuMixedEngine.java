package org.clprolf.smu.agents;

import org.clprolf.smu.entities.SmuFraction;
import org.clprolf.smu.entities.SmuMixedNumber;

public interface SmuMixedEngine {
    SmuMixedNumber toMixedNumber(SmuFraction fraction);

    SmuFraction toFraction(SmuMixedNumber mixed);

    SmuMixedNumber add(SmuMixedNumber x, SmuMixedNumber y);

    SmuMixedNumber multiply(SmuMixedNumber x, SmuMixedNumber y);

    SmuMixedNumber subtract(SmuMixedNumber x, SmuMixedNumber y);
}
