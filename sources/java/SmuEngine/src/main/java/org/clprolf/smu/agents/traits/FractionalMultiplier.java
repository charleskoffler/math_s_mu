package org.clprolf.smu.agents.traits;

import org.clprolf.framework.ClAgent;
import org.clprolf.framework.ClTrait;
import org.clprolf.smu.entities.FractionSmu;
import org.clprolf.smu.entities.NombreSmu;

/**
 * Trait conceptuel : multiplication algébrique de fractions S_mu.
 */
@ClAgent
@ClTrait
public interface FractionalMultiplier {
    FractionSmu multiplier(NombreSmu a, NombreSmu b, NombreSmu c, NombreSmu d);
}