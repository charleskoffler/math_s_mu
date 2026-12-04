package org.clprolf.smu.workers;

import org.clprolf.framework.ClFamily;
import org.clprolf.framework.ClWorker;
import org.clprolf.smu.entities.FractionSmu;
import org.clprolf.smu.entities.NombreSmu;

@ClWorker
@ClFamily
public interface ReseauSmuStore {
    NombreSmu obtenir(long n);
    FractionSmu fraction(long numerateur, long denominateur);
}