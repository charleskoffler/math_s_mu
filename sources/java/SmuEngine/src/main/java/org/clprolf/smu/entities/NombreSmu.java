package org.clprolf.smu.entities;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Anatomie stratifiée d'un entier n >= 1 selon n = s * R^k.
 * L'index 0 porte le bloc principal R^k ; les strates suivantes qualifient le surplus s.
 */
public record NombreSmu(List<Strate> strates) {

    public NombreSmu {
        Objects.requireNonNull(strates, "La liste des strates ne peut pas être nulle");
        strates = List.copyOf(strates);
    }

    /** Condense une décomposition en facteurs premiers en strates canoniques R_1^k_1 ... R_m^k_m. */
    public static NombreSmu depuisDecompoFactPremiers(Map<Long, Integer> exposants) {
        if (exposants.isEmpty()) {
            return new NombreSmu(List.of());
        }

        List<Strate> resultat = new ArrayList<>();
        Map<Long, Integer> restants = new TreeMap<>(exposants);

        // Boucle des strates
        while (!restants.isEmpty()) {
            long repere = 1L;
            int exposantMin = Integer.MAX_VALUE;
            Set<Long> racinesStrate = new TreeSet<>();

            for (Map.Entry<Long, Integer> entree : restants.entrySet()) {
                repere *= entree.getKey();
                exposantMin = Math.min(exposantMin, entree.getValue());
                racinesStrate.add(entree.getKey());
            }

            resultat.add(new Strate(repere, exposantMin, racinesStrate));

            Iterator<Map.Entry<Long, Integer>> it = restants.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Long, Integer> entree = it.next();
                int reste = entree.getValue() - exposantMin;
                if (reste == 0) {
                    it.remove();
                } else {
                    entree.setValue(reste);
                }
            }
        }

        return new NombreSmu(resultat);
    }

    public boolean estNeutre() {
        return strates.isEmpty();
    }

    public boolean estPremier() {
        return strates.size() == 1
                && strates.get(0).exposant() == 1
                && strates.get(0).racines().size() == 1;
    }

    public boolean estSansFacteurCarre() {
        return strates.size() == 1 && strates.get(0).exposant() == 1;
    }

    /** Le bloc principal R^k dans l'écriture n = s * R^k. */
    public Optional<Strate> blocPrincipal() {
        return strates.isEmpty() ? Optional.empty() : Optional.of(strates.get(0));
    }

    /** La qualification complète du surplus s sous forme de strates emboîtées. */
    public List<Strate> stratesSurplus() {
        return strates.size() <= 1 ? List.of() : strates.subList(1, strates.size());
    }

    /** Reconstruit la valeur entière par multiplication des strates (sans division). */
    public long valeur() {
        long resultat = 1L;
        for (Strate strate : strates) {
            for (int i = 0; i < strate.exposant(); i++) {
                resultat *= strate.repere();
            }
        }
        return resultat;
    }

    /** Affiche l'écriture stratifiée uniquement avec les facteurs premiers parenthésés. */
    public String toFormeParenthesee() {
        if (estNeutre()) return "1";
        return strates.stream()
                .map(Strate::toFormeParenthesee)
                .collect(Collectors.joining(" · "));
    }

    /** Valeur entière du racine surplus s_1 dans l'écriture n = s_1 * R_1^k_1. */
    public long surplusPrincipal() {
        long resultat = 1L;
        for (Strate strate : stratesSurplus()) {
            for (int i = 0; i < strate.exposant(); i++) {
                resultat *= strate.repere();
            }
        }
        return resultat;
    }

    /** Affiche l'écriture fondamentale n = s_1 · R_1^k_1, ex. 12 · 30^1. */
    public String toFormeFondamentale() {
        return blocPrincipal()
                .map(bloc -> surplusPrincipal() + " · " + bloc)
                .orElse("1");
    }

    @Override
    public String toString() {
        if (estNeutre()) return "1";
        return strates.stream()
                .map(Strate::toString)
                .collect(Collectors.joining(" · "));
    }
}
