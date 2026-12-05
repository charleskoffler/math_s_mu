package org.clprolf.smu.workers.impl;

import org.clprolf.framework.ClWorker;
import org.clprolf.smu.entities.NombreSmu;
import org.clprolf.smu.entities.Strate;
import org.clprolf.smu.workers.NormaliseurSmuWorker;
import org.clprolf.smu.workers.ReseauSmuStore;

import java.util.Map;
import java.util.TreeMap;

@ClWorker
public class NormaliseurSmuWorkerImpl implements NormaliseurSmuWorker {

    private final ReseauSmuStore store;

    public NormaliseurSmuWorkerImpl(ReseauSmuStore store) {
        this.store = store;
    }

    /**
     * Reconvertit un NombreSmu brut (strates concaténées ou bases composées)
     * en sa forme canonique à strates disjointes et bases premières.
     */
    public NombreSmu normaliser(NombreSmu nombreBrut) {
        Map<Long, Integer> decompoTransitoire = new TreeMap<>();

        for (Strate strateBrute : nombreBrut.strates()) {
            int expExterne = strateBrute.exposant();

            for (long base : strateBrute.racines()) {
                // Résolution O(1) dans le réseau (sans division) si la base est composée
                NombreSmu baseCanonique = store.obtenir(base);

                for (Strate strateInterne : baseCanonique.strates()) {
                    int expCumule = expExterne * strateInterne.exposant();
                    for (long premier : strateInterne.racines()) {
                        decompoTransitoire.merge(premier, expCumule, Integer::sum);
                    }
                }
            }
        }

        // Cristallisation immédiate en strates canoniques
        return NombreSmu.depuisDecompoFactPremiers(decompoTransitoire);
    }
}