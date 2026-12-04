package org.clprolf.smu.entities;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

/**
 * Unité élémentaire R^k : un repère sans facteur carré R élevé à un exposant commun k.
 */
public record Strate(long repere, int exposant, Set<Long> racines) {

    public Strate {
        Objects.requireNonNull(racines, "Les racines ne peuvent pas être nulles");
        racines = Collections.unmodifiableSet(new TreeSet<>(racines));
    }

    /** Affiche la strate en facteurs premiers parenthésés, ex. (2·3·5) ou (2·3)^2. */
    public String toFormeParenthesee() {
        String base = "(" + racines.stream()
                .map(String::valueOf)
                .collect(Collectors.joining("·")) + ")";
        return exposant == 1 ? base : base + "^" + exposant;
    }

    @Override
    public String toString() {
        return repere + "^" + exposant;
    }
}