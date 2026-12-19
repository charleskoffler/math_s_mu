package org.clprolf.smu.workers.impl;

import org.clprolf.framework.ClWorker;
import org.clprolf.smu.agents.SmuEngine;
import org.clprolf.smu.agents.impl.SmuEngineImpl;
import org.clprolf.smu.entities.SmuFraction;
import org.clprolf.smu.entities.SmuNumber;
import org.clprolf.smu.workers.SmuEngineWorker;
import org.clprolf.smu.workers.SmuNetworkStore;

/**
 * SmuEngine v1.7 20261219 - Author Sabri Koffler MIT license
 */
@ClWorker
public class Main {
    public static void main(String[] args) {
        SmuNetworkStore store = new SmuNetworkStoreImpl(1_500_000);

        SmuEngineWorker worker = new SmuEngineWorkerImpl(store);
        SmuEngine engine = new SmuEngineImpl(worker, false);

        SmuNumber n360 = store.get(360);
        worker.displaySmuNumberFundamentalForm(n360);
        worker.displaySmuNumberStrata(n360);
        worker.displaySmuNumberParenthesized(n360);
        worker.displaySmuNumberPrincipalSurplus(n360);

        SmuNumber n72 = store.get(72);
        worker.displaySmuNumberFundamentalForm(n72);
        worker.displaySmuNumberStrata(n72);
        worker.displaySmuNumberParenthesized(n72);
        worker.displaySmuNumberPrincipalSurplus(n72);

        SmuFraction f1 = store.fraction(18, 25);
        worker.displayFractionAsValue(f1);
        SmuFraction f2 = store.fraction(10, 21);
        worker.displayFractionAsValue(f2);
        SmuFraction product = engine.multiply(f1, f2);

        System.out.println("Product: " + f1 + " * " + f2);
        worker.displayStratifiedFraction(product);
        worker.displayParenthesizedFraction(product);
        worker.displayFractionAsValue(product);

        SmuFraction f3 = store.fraction(1157625 /* (3*5*7)^3 */, 35);
        SmuFraction f3Simplified = engine.simplify(f3);
        worker.displayParenthesizedFraction(f3);
        worker.displayFractionAsValue(f3);
        worker.displayParenthesizedFraction(f3Simplified);
        worker.displayFractionAsValue(f3Simplified);

        SmuFraction f4 = store.fraction(1157625 /* (3*5*7)^3 */, 1225 /* 35^2 */);
        SmuFraction f4Simplified = engine.simplify(f4);
        worker.displayParenthesizedFraction(f4);
        worker.displayFractionAsValue(f4);
        worker.displayParenthesizedFraction(f4Simplified);
        worker.displayFractionAsValue(f4Simplified);

    }
}