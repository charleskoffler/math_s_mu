package org.clprolf.smu.workers.impl;

import org.clprolf.framework.ClWorker;
import org.clprolf.smu.entities.FractionSmu;
import org.clprolf.smu.entities.NombreSmu;
import org.clprolf.smu.workers.ReseauSmuStore;

import java.util.*;


@ClWorker
public class ReseauSmuStoreImpl implements ReseauSmuStore {

    public record MultipleStrict(int n, int premier) {}

    private final int max;
    private final NombreSmu[] tableNombresSmus;

    public ReseauSmuStoreImpl(int max) {
        if (max < 1) throw new IllegalArgumentException("La borne max doit être >= 1");
        this.max = max;
        this.tableNombresSmus = new NombreSmu[max + 1];
        genererReseau();
    }

    private void genererReseau() {
        @SuppressWarnings("unchecked")
        List<MultipleStrict>[] reseau = new ArrayList[max + 1];
        int[] premierDiviseur = new int[max + 1];
        int[] premierQuotient = new int[max + 1];

        for (int i = 0; i <= max; i++) {
            reseau[i] = new ArrayList<>();
        }

        // 1. Passe additive unique : chaque premier p crée ses MultipleStrict(n, p)
        for (int p = 2; p <= max; p++) {
            if (reseau[p].isEmpty()) { // Émergence négative : p est premier
                for (int mult = 2, n = p + p; n <= max; mult++, n += p) {
                    reseau[n].add(new MultipleStrict(n, p));
                    if (premierDiviseur[n] == 0) {
                        premierDiviseur[n] = p;
                        premierQuotient[n] = mult;
                    }
                }
            }
        }

        // 2. Construction de chaque n dans la table des nombres Smus, sans division. Le passage à la notation "décomposition en facteurs premiers" est utilisé en format transitoire.
        // Et il est obtenu à partir du réseau multiplicatif Smu.
        @SuppressWarnings("unchecked")
        Map<Long, Integer>[] dicoDecompoFactPrem = new TreeMap[max + 1];
        dicoDecompoFactPrem[1] = new TreeMap<>();
        this.tableNombresSmus[1] = new NombreSmu(List.of());

        for (int n = 2; n <= max; n++) {
            Map<Long, Integer> decompoFactPremCour = new TreeMap<>();
            if (reseau[n].isEmpty()) { // cas nombre premier
                decompoFactPremCour.put((long) n, 1); // ce premier puissance 1
            } else {
                decompoFactPremCour.putAll(dicoDecompoFactPrem[premierQuotient[n]]);
                decompoFactPremCour.merge((long) premierDiviseur[n], 1, Integer::sum);
            }
            dicoDecompoFactPrem[n] = decompoFactPremCour;
            this.tableNombresSmus[n] = NombreSmu.depuisDecompoFactPremiers(decompoFactPremCour);
        }
    }

    @Override
    public NombreSmu obtenir(long n) {
        if (n <= 0) throw new IllegalArgumentException("Entier strictement positif requis");
        if (n <= max) return this.tableNombresSmus[(int) n];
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
        return NombreSmu.depuisDecompoFactPremiers(exposants);
    }
}