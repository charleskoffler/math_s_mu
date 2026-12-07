package org.clprolf.smu.agents.impl;

import org.clprolf.framework.ClAgent;
import org.clprolf.smu.agents.MoteurSmu;
import org.clprolf.smu.entities.FractionSmu;
import org.clprolf.smu.entities.NombreSmu;
import org.clprolf.smu.entities.Strate;
import org.clprolf.smu.workers.MoteurSmuWorker;
import org.clprolf.smu.workers.ReseauSmuStore;

import java.util.*;
import java.util.stream.Collectors;

@ClAgent
public class MoteurSmuImpl implements MoteurSmu {

    private final MoteurSmuWorker smuWorker;

    private boolean modeTrace;

    public MoteurSmuImpl(MoteurSmuWorker smuWorker) {
        this(smuWorker, false);
    }

    public MoteurSmuImpl(MoteurSmuWorker smuWorker, boolean modeTrace) {
        this.smuWorker = smuWorker;
        Objects.requireNonNull(smuWorker.getStore(), "Le store S_mu ne peut pas être nul");
        this.modeTrace = modeTrace;
    }

    public void setModeTrace(boolean modeTrace) {
        this.modeTrace = modeTrace;
    }

    @Override
    public FractionSmu simplifier(long numerateur, long denominateur) {
        return simplifier(smuWorker.getStore().fraction(numerateur, denominateur));
    }

    @Override
    public FractionSmu simplifier(FractionSmu fraction) {
        Objects.requireNonNull(fraction, "La fraction ne peut pas être nulle");

        List<Strate> num = new ArrayList<>(fraction.numerateur().strates());
        List<Strate> den = new ArrayList<>(fraction.denominateur().strates());

        int etape = 0;
        if (modeTrace) {
            System.out.println("[Trace S_mu] Départ : (" + formaterStrates(num) + ") / (" + formaterStrates(den) + ")");
        }

        boolean modification;
        do {
            modification = false;
            boucleExterne:
            for (int i = 0; i < num.size(); i++) {
                Strate sNum = num.get(i);
                for (int j = 0; j < den.size(); j++) {
                    Strate sDen = den.get(j);

                    Set<Long> communes = new TreeSet<>(sNum.racines());
                    communes.retainAll(sDen.racines());

                    if (!communes.isEmpty()) {
                        int kAnnule = Math.min(sNum.exposant(), sDen.exposant());

                        List<Strate> residusNum = scinderStrate(sNum, communes, kAnnule);
                        List<Strate> residusDen = scinderStrate(sDen, communes, kAnnule);

                        etape++;
                        if (modeTrace) {
                            System.out.println("[Trace S_mu] Étape " + etape + " : "
                                    + sNum + " vs " + sDen
                                    + " | communes=" + communes + " (k=" + kAnnule + ")"
                                    + " -> résidus num=" + (residusNum.isEmpty() ? "Ø" : residusNum)
                                    + ", den=" + (residusDen.isEmpty() ? "Ø" : residusDen));
                        }

                        num.remove(i);
                        num.addAll(i, residusNum);

                        den.remove(j);
                        den.addAll(j, residusDen);

                        if (modeTrace) {
                            System.out.println("             État    : (" + formaterStrates(num) + ") / (" + formaterStrates(den) + ")");
                        }

                        modification = true;
                        break boucleExterne;
                    }
                }
            }
        } while (modification);

        FractionSmu resultat = new FractionSmu(canoniser(num), canoniser(den));
        if (modeTrace) {
            System.out.println("[Trace S_mu] Canonique (" + etape + " scission(s)) : " + resultat);
        }
        return resultat;
    }

    @Override
    public FractionSmu multiplier(FractionSmu a, FractionSmu b) {
        List<Strate> numFusionne = new ArrayList<>(a.numerateur().strates());
        numFusionne.addAll(b.numerateur().strates());

        List<Strate> denFusionne = new ArrayList<>(a.denominateur().strates());
        denFusionne.addAll(b.denominateur().strates());

        return simplifier(new FractionSmu(
                canoniser(new NombreSmu(numFusionne)),
                canoniser(new NombreSmu(denFusionne))
        ));
    }


    /** Scinde une strate après annulation d'un sous-ensemble de racines à l'exposant kAnnule. */
    private List<Strate> scinderStrate(Strate strate, Set<Long> racinesAnnulees, int exposantAnnule) {
        List<Strate> residus = new ArrayList<>(2);

        Set<Long> racinesEpargnees = new TreeSet<>(strate.racines());
        racinesEpargnees.removeAll(racinesAnnulees);
        if (!racinesEpargnees.isEmpty()) {
            residus.add(new Strate(produitRacines(racinesEpargnees), strate.exposant(), racinesEpargnees));
        }

        int exposantRestant = strate.exposant() - exposantAnnule;
        if (exposantRestant > 0) {
            residus.add(new Strate(produitRacines(racinesAnnulees), exposantRestant, racinesAnnulees));
        }

        return residus;
    }

    private NombreSmu canoniser(NombreSmu nbSmuIn) {
        return canoniser(nbSmuIn.strates());
    }

    /**
     * Condense et réorganise une liste de strates brutes selon la forme canonique Smu
     * (bases R sans facteur carré et strictement emboîtées), sans interrogation du réseau.
     *
     * @param stratesBrutes Chaque strate doit contenir
     *                      exclusivement des racines déjà premières.
     * @return Le {@code NombreSmu} canonique représentant le produit des strates fournies,
     *         ou un nombre vide (représentant 1) si la liste est vide.
     */
    private NombreSmu canoniser(List<Strate> stratesBrutes) {

        if (stratesBrutes.isEmpty()) return new NombreSmu(List.of());
        Map<Long, Integer> exposants = new TreeMap<>();
        for (Strate strate : stratesBrutes) {
            for (long racine : strate.racines()) {
                exposants.merge(racine, strate.exposant(), Integer::sum);
            }
        }
        return NombreSmu.depuisDecompoFactPremiers(exposants);
    }

    private long produitRacines(Set<Long> racines) {
        long produit = 1L;
        for (long r : racines) {
            produit *= r;
        }
        return produit;
    }

    private String formaterStrates(List<Strate> liste) {
        if (liste.isEmpty()) return "1";
        return liste.stream()
                .map(Strate::toString)
                .collect(Collectors.joining(" · "));
    }
}