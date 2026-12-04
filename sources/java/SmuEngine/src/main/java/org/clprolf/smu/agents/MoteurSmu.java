package org.clprolf.smu.agents;

import org.clprolf.framework.ClAgent;
import org.clprolf.framework.ClFamily;
import org.clprolf.smu.entities.FractionSmu;

@ClAgent
@ClFamily
public interface MoteurSmu {
    FractionSmu simplifier(FractionSmu fraction);
    FractionSmu simplifier(long numerateur, long denominateur);
    FractionSmu multiplier(FractionSmu a, FractionSmu b);
    FractionSmu diviser(FractionSmu a, FractionSmu b);
}