package org.clprolf.smu.workers.impl;

import org.clprolf.framework.ClWorker;
import org.clprolf.smu.agents.MoteurSmu;
import org.clprolf.smu.agents.impl.MoteurSmuImpl;
import org.clprolf.smu.entities.FractionSmu;
import org.clprolf.smu.entities.NombreSmu;
import org.clprolf.smu.workers.NormaliseurSmuWorker;
import org.clprolf.smu.workers.ReseauSmuStore;

@ClWorker
public class Main {
    public static void main(String[] args) {
        ReseauSmuStore store = new ReseauSmuStoreImpl(10_000);
        NormaliseurSmuWorker normaliseur = new NormaliseurSmuWorkerImpl(store);
        MoteurSmu moteur = new MoteurSmuImpl(store, normaliseur, true);

        NombreSmu n360 = store.obtenir(360);
        System.out.println("360 -> fondamentale=" + n360.toFormeFondamentale()
                + " | strates=" + n360
                + " | parenthèses=" + n360.toFormeParenthesee()
                + " | surplus=" + n360.surplusPrincipal());

        NombreSmu n72 = store.obtenir(72);
        System.out.println("72  -> fondamentale=" + n72.toFormeFondamentale()
                + " | strates=" + n72
                + " | parenthèses=" + n72.toFormeParenthesee()
                + " | surplus=" + n72.surplusPrincipal());

      /*  FractionSmu f1 = store.fraction(35, 90);
        FractionSmu f2 = store.fraction(72, 100);*/

        FractionSmu f1 = store.fraction(18, 25);
        FractionSmu f2 = store.fraction(10, 21);
        FractionSmu produit = moteur.multiplier(f1, f2);

        System.out.println("Produit : " + f1 + " * " + f2);
        System.out.println("Résultat stratifié : " + produit);
        System.out.println("Résultat parenthésé : ("
                + produit.numerateur().toFormeParenthesee() + ") / ("
                + produit.denominateur().toFormeParenthesee() + ")");
        System.out.println("Résultat numérique : "
                + produit.numerateur().valeur() + "/" + produit.denominateur().valeur());
    }
}
