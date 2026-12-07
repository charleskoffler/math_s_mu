package org.clprolf.smu.agents;

import org.clprolf.framework.ClAgent;
import org.clprolf.framework.ClFamily;
import org.clprolf.smu.entities.SmuFraction;

@ClAgent
@ClFamily
public interface SmuEngine {
    SmuFraction simplify(SmuFraction fraction);
    SmuFraction simplify(long numerator, long denominator);
    SmuFraction multiply(SmuFraction a, SmuFraction b);
}