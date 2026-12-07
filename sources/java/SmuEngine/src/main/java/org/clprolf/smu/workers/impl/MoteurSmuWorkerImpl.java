package org.clprolf.smu.workers.impl;

import org.clprolf.framework.ClWorker;
import org.clprolf.smu.entities.FractionSmu;
import org.clprolf.smu.entities.NombreSmu;
import org.clprolf.smu.workers.MoteurSmuWorker;
import org.clprolf.smu.workers.ReseauSmuStore;

@ClWorker
public class MoteurSmuWorkerImpl implements MoteurSmuWorker {
    private final ReseauSmuStore store;

    public ReseauSmuStore getStore() {
        return store;
    }

    public MoteurSmuWorkerImpl(ReseauSmuStore store) {
        this.store = store;
    }

    @Override
    public void afficherFractionStratifie(FractionSmu fract){
        System.out.println("Fraction stratifiée : " + fract);
    }

    @Override
    public void afficherFractionParenthese(FractionSmu fract){
        System.out.println("Fraction parenthésée : ("
                + fract.numerateur().toFormeParenthesee() + ") / ("
                + fract.denominateur().toFormeParenthesee() + ")");
    }

    @Override
    public void afficherFractionEnValeur(FractionSmu fract) {
        System.out.println("Valeur numérique : "
                + fract.numerateur().valeur() + "/" + fract.denominateur().valeur());
    }

    public void afficherNombreSmuFormeFondamentale(NombreSmu nombreSmu){
        System.out.println("Forme fondamentale: " + nombreSmu.toFormeFondamentale());
    }

    public void afficherNombreSmuStrates(NombreSmu nombreSmu){
        System.out.println("Strates: " + nombreSmu);
    }
    public void afficherNombreSmuParentheses(NombreSmu nombreSmu){
        System.out.println("Parenthèses: " + nombreSmu.toFormeParenthesee());
    }
    public void afficherNombreSmuSurplusPrincipal(NombreSmu nombreSmu){
        System.out.println("Surplus principal: " + nombreSmu.surplusPrincipal());
    }

}
