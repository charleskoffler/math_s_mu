package org.clprolf.smu.workers.impl;

import org.clprolf.framework.ClWorker;
import org.clprolf.smu.agents.MoteurSmu;
import org.clprolf.smu.agents.impl.MoteurSmuImpl;
import org.clprolf.smu.entities.FractionSmu;
import org.clprolf.smu.entities.NombreSmu;
import org.clprolf.smu.workers.MoteurSmuWorker;
import org.clprolf.smu.workers.ReseauSmuStore;

@ClWorker
public class Main {
    public static void main(String[] args) {
        ReseauSmuStore store = new ReseauSmuStoreImpl(1_500_000);

        MoteurSmuWorker worker = new MoteurSmuWorkerImpl(store);
        MoteurSmu moteur = new MoteurSmuImpl(worker, false);

        NombreSmu n360 = store.obtenir(360);
        worker.afficherNombreSmuFormeFondamentale(n360);
        worker.afficherNombreSmuStrates(n360);
        worker.afficherNombreSmuParentheses(n360);
        worker.afficherNombreSmuSurplusPrincipal(n360);

        NombreSmu n72 = store.obtenir(72);
        worker.afficherNombreSmuFormeFondamentale(n72);
        worker.afficherNombreSmuStrates(n72);
        worker.afficherNombreSmuParentheses(n72);
        worker.afficherNombreSmuSurplusPrincipal(n72);

        FractionSmu f1 = store.fraction(18, 25);
        worker.afficherFractionEnValeur(f1);
        FractionSmu f2 = store.fraction(10, 21);
        worker.afficherFractionEnValeur(f2);
        FractionSmu produit = moteur.multiplier(f1, f2);

        System.out.println("Produit : " + f1 + " * " + f2);
        worker.afficherFractionStratifie(produit);
        worker.afficherFractionParenthese(produit);
        worker.afficherFractionEnValeur(produit);

        FractionSmu f3 = store.fraction(1157625 /* (3*5*7)^3*/, 35);
        FractionSmu f3simplifiee = moteur.simplifier(f3);
        worker.afficherFractionParenthese(f3);
        worker.afficherFractionEnValeur(f3);
        worker.afficherFractionParenthese(f3simplifiee);
        worker.afficherFractionEnValeur(f3simplifiee);
        FractionSmu f4 = store.fraction(1157625 /* (3*5*7)^3*/, 1225 /* 35^2 */);
        FractionSmu f4Simplifiee = moteur.simplifier(f4);
        worker.afficherFractionParenthese(f4);
        worker.afficherFractionEnValeur(f4);
        worker.afficherFractionParenthese(f4Simplifiee);
        worker.afficherFractionEnValeur(f4Simplifiee);
    }
}
