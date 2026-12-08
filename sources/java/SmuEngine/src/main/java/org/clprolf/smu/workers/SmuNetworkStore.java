package org.clprolf.smu.workers;

import org.clprolf.framework.ClFamily;
import org.clprolf.framework.ClWorker;
import org.clprolf.smu.entities.SmuFraction;
import org.clprolf.smu.entities.SmuNumber;

@ClWorker
@ClFamily
public interface SmuNetworkStore {
    SmuNumber get(long n);
    SmuFraction fraction(long numerator, long denominator);

}