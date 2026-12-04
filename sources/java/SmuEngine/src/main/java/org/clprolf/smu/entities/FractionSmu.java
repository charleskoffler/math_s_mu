package org.clprolf.smu.entities;

import java.util.Objects;

/**
 * Couple rationnel immuable formé d'un numérateur et d'un dénominateur stratifiés.
 */
public record FractionSmu(NombreSmu numerateur, NombreSmu denominateur) {

    public FractionSmu {
        Objects.requireNonNull(numerateur, "Le numérateur ne peut pas être nul");
        Objects.requireNonNull(denominateur, "Le dénominateur ne peut pas être nul");
    }

    @Override
    public String toString() {
        return "(" + numerateur + ") / (" + denominateur + ")";
    }
}