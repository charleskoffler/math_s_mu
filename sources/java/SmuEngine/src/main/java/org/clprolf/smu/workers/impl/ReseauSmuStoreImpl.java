package org.clprolf.smu.workers.impl;

import org.clprolf.framework.ClWorker;
import org.clprolf.smu.entities.FractionSmu;
import org.clprolf.smu.entities.LienGeneratif;
import org.clprolf.smu.entities.NombreSmu;
import org.clprolf.smu.entities.Strate;
import org.clprolf.smu.workers.ReseauSmuStore;

import java.util.*;

@ClWorker
public class ReseauSmuStoreImpl implements ReseauSmuStore {

    private final int max;
    private final NombreSmu[] table;

    public ReseauSmuStoreImpl(int max) {
        if (max < 1) throw new IllegalArgumentException("La borne max doit être >= 1");
        this.max = max;
        this.table = new NombreSmu[max + 1];
        genererReseau();
    }

    private void genererReseau() {
        @SuppressWarnings("unchecked")
        List<LienGeneratif>[] reseau = new ArrayList[max + 1];
        for (int i = 0; i <= max; i++) {
            reseau[i] = new ArrayList<>();
        }

        // 1. Projection additive conservative (sans division ni modulo)
        for (int p = 2; p <= max; p++) {
            if (reseau[p].isEmpty()) { // Émergence négative : p est premier
                for (int coFacteur = 2, multiple = p + p; multiple <= max; coFacteur++, multiple += p) {
                    reseau[multiple].add(new LienGeneratif(p, coFacteur));
                }
            }
        }

        // 2. Stratification par héritage des co-facteurs
        this.table[1] = new NombreSmu(List.of());

        for (int n = 2; n <= max; n++) {
            if (reseau[n].isEmpty()) {
                Strate stratePremiere = new Strate(n, 1, Set.of((long) n));
                this.table[n] = new NombreSmu(List.of(stratePremiere));
            } else {
                LienGeneratif lien = reseau[n].get(0);
                Map<Long, Integer> exposants = decomposerCoFacteur(lien.coFacteur());
                exposants.merge((long) lien.premier(), 1, Integer::sum);
                this.table[n] = NombreSmu.depuisExposants(exposants);
            }
        }
    }

    /** Déplie les strates déjà connues du co-facteur pour récupérer sa carte d'exposants. */
    private Map<Long, Integer> decomposerCoFacteur(int coFacteur) {
        Map<Long, Integer> exposants = new TreeMap<>();
        for (Strate strate : this.table[coFacteur].strates()) {
            for (long racine : strate.racines()) {
                exposants.merge(racine, strate.exposant(), Integer::sum);
            }
        }
        return exposants;
    }

    @Override
    public NombreSmu obtenir(long n) {
        if (n <= 0) throw new IllegalArgumentException("Entier strictement positif requis");
        if (n <= max) return this.table[(int) n];
        return decomposerHorsReseau(n);
    }

    @Override
    public FractionSmu fraction(long numerateur, long denominateur) {
        if (denominateur == 0) throw new ArithmeticException("Dénominateur nul");
        return new FractionSmu(obtenir(numerateur), obtenir(denominateur));
    }

    /** Repli arithmétique pour les entiers externes dépassant la borne max du réseau. */
    private NombreSmu decomposerHorsReseau(long n) {
        Map<Long, Integer> exposants = new TreeMap<>();
        long reste = n;
        for (long d = 2; d * d <= reste; d++) {
            while (reste % d == 0) {
                exposants.merge(d, 1, Integer::sum);
                reste /= d;
            }
        }
        if (reste > 1) {
            exposants.merge(reste, 1, Integer::sum);
        }
        return NombreSmu.depuisExposants(exposants);
    }
}
