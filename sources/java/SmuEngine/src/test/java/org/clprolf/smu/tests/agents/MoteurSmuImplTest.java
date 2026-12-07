package org.clprolf.smu.tests.agents;

import org.clprolf.framework.ClAgent;
import org.clprolf.smu.agents.MoteurSmu;
import org.clprolf.smu.agents.impl.MoteurSmuImpl;
import org.clprolf.smu.entities.FractionSmu;
import org.clprolf.smu.entities.NombreSmu;
import org.clprolf.smu.workers.MoteurSmuWorker;
import org.clprolf.smu.workers.ReseauSmuStore;
import org.clprolf.smu.workers.impl.MoteurSmuWorkerImpl;
import org.clprolf.smu.workers.impl.ReseauSmuStoreImpl;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ClAgent
@DisplayName("Tests unitaires morphologiques de MoteurSmuImpl")
public class MoteurSmuImplTest {

    private static ReseauSmuStore store;
    private static MoteurSmu moteur;

    @BeforeAll
    static void setUp() {
        store = new ReseauSmuStoreImpl(1_500_000);
        MoteurSmuWorker worker = new MoteurSmuWorkerImpl(store);
        moteur = new MoteurSmuImpl(worker, false);
    }

    @Test
    @DisplayName("360 : forme fondamentale s·R^k, strates emboîtées et surplus")
    void doitStructurer360EnStratesCanoniques() {
        NombreSmu n360 = store.obtenir(360);

        assertAll(
                () -> assertEquals("12 · 30^1", n360.toFormeFondamentale()),
                () -> assertEquals("30^1 · 6^1 · 2^1", n360.toString()),
                () -> assertEquals("(2·3·5) · (2·3) · (2)", n360.toFormeParenthesee()),
                () -> assertEquals("12", String.valueOf(n360.surplusPrincipal()))
        );
    }

    @Test
    @DisplayName("72 : forme fondamentale 2·6^2 et tour de strates (2·3)^2 · (2)")
    void doitStructurer72EnStratesCanoniques() {
        NombreSmu n72 = store.obtenir(72);

        assertAll(
                () -> assertEquals("2 · 6^2", n72.toFormeFondamentale()),
                () -> assertEquals("6^2 · 2^1", n72.toString()),
                () -> assertEquals("(2·3)^2 · (2)", n72.toFormeParenthesee()),
                () -> assertEquals("2", String.valueOf(n72.surplusPrincipal()))
        );
    }

    @Test
    @DisplayName("Multiplication : (18/25) * (10/21) -> (6^1 · 2^1) / (35^1)")
    void doitMultiplierEtReduireDeuxFractionsAsymetriques() {
        FractionSmu f1 = store.fraction(18, 25);
        FractionSmu f2 = store.fraction(10, 21);

        FractionSmu produit = moteur.multiplier(f1, f2);

        assertAll(
                () -> assertEquals("(6^1 · 2^1) / (35^1)", produit.toString()),
                () -> assertEquals("(2·3) · (2)", produit.numerateur().toFormeParenthesee()),
                () -> assertEquals("(5·7)", produit.denominateur().toFormeParenthesee())
        );
    }

    @Test
    @DisplayName("Scission orthogonale (hauteur 1) : (3·5·7)^3 / (5·7) -> (3·5·7)^2 · (3)")
    void doitScinderBlocEnDeuxStratesPourExposantUn() {
        FractionSmu f3 = store.fraction(1_157_625L, 35L);

        FractionSmu f3Simplifiee = moteur.simplifier(f3);

        assertAll(
                () -> assertEquals("(3·5·7)^3", f3.numerateur().toFormeParenthesee()),
                () -> assertEquals("(5·7)", f3.denominateur().toFormeParenthesee()),
                () -> assertEquals("(3·5·7)^2 · (3)", f3Simplifiee.numerateur().toFormeParenthesee()),
                () -> assertEquals(2, f3Simplifiee.numerateur().strates().size()),
                () -> assertTrue(f3Simplifiee.denominateur().strates().isEmpty())
        );
    }

    @Test
    @DisplayName("Scission orthogonale (hauteur 2) : (3·5·7)^3 / (5·7)^2 -> (3·5·7) · (3)^2")
    void doitScinderBlocEnDeuxStratesPourExposantDeux() {
        FractionSmu f4 = store.fraction(1_157_625L, 1_225L);

        FractionSmu f4Simplifiee = moteur.simplifier(f4);

        assertAll(
                () -> assertEquals("(3·5·7)^3", f4.numerateur().toFormeParenthesee()),
                () -> assertEquals("(5·7)^2", f4.denominateur().toFormeParenthesee()),
                () -> assertEquals("(3·5·7) · (3)^2", f4Simplifiee.numerateur().toFormeParenthesee()),
                () -> assertEquals(2, f4Simplifiee.numerateur().strates().size()),
                () -> assertTrue(f4Simplifiee.denominateur().strates().isEmpty())
        );
    }
}