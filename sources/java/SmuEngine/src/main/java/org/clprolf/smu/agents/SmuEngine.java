package org.clprolf.smu.agents;

import org.clprolf.framework.ClAgent;
import org.clprolf.framework.ClFamily;
import org.clprolf.smu.entities.SmuFraction;
import org.clprolf.smu.entities.SmuNumber;
import org.clprolf.smu.workers.SmuNetworkStore;

@ClAgent
@ClFamily
public interface SmuEngine {
    SmuFraction simplify(SmuFraction fraction);
    SmuFraction simplify(long numerator, long denominator);
    SmuFraction multiply(SmuFraction a, SmuFraction b);

    SmuNumber multiply(SmuNumber a, SmuNumber b);

    SmuFraction divide(SmuNumber dividend, SmuNumber divisor);

    SmuFraction divide(SmuFraction dividend, SmuFraction divisor);

    SmuNumber pow(SmuNumber base, int exponent);

    SmuNumber factorial(int n);

    SmuNumber gcd(SmuNumber a, SmuNumber b);

    SmuNumber euclidWithSmuTrace(int a, int b, SmuNetworkStore store);

    SmuNumber lcm(SmuNumber a, SmuNumber b);

    SmuNumber add(SmuNumber a, SmuNumber b);

    SmuFraction add(SmuFraction f1, SmuFraction f2);

    SmuNumber subtract(SmuNumber a, SmuNumber b);

    SmuFraction subtract(SmuFraction f1, SmuFraction f2);

}