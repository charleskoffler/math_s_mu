package org.clprolf.smu.workers;

import org.clprolf.framework.ClFamily;
import org.clprolf.framework.ClWorker;
import org.clprolf.smu.entities.FractionSmu;
import org.clprolf.smu.entities.NombreSmu;

@ClWorker
@ClFamily
public interface MoteurSmuWorker {
    void afficherFractionStratifie(FractionSmu fract);

    void afficherFractionParenthese(FractionSmu fract);

    void afficherFractionEnValeur(FractionSmu fract);

    ReseauSmuStore getStore();

    public void afficherNombreSmuFormeFondamentale(NombreSmu nombreSmu);

    public void afficherNombreSmuStrates(NombreSmu nombreSmu);

    public void afficherNombreSmuParentheses(NombreSmu nombreSmu);

    public void afficherNombreSmuSurplusPrincipal(NombreSmu nombreSmu);
}
