package com.example.nsga3.utils;

import com.example.nsga3.model.Individual;
import com.example.nsga3.model.Population;

import java.util.ArrayList;
import java.util.List;

public class NonDominatedSort {

    public static List<List<Individual>> sort(List<Individual> population) {
        List<List<Individual>> fronts = new ArrayList<>();
        List<Individual> firstFront = new ArrayList<>();

        // Pour chaque individu, on stocke :
        // 1. Le nombre de solutions qui le dominent
        // 2. La liste des solutions qu'il domine
        int[] dominationCount = new int[population.size()];
        List<List<Integer>> dominated = new ArrayList<>();

        for (int i = 0; i < population.size(); i++) {
            dominated.add(new ArrayList<>());
            dominationCount[i] = 0;
        }

        // Comparaison pair à pair
        for (int p = 0; p < population.size(); p++) {
            for (int q = 0; q < population.size(); q++) {
                if (p == q) continue;
                if (dominates(population.get(p), population.get(q))) {
                    dominated.get(p).add(q);
                } else if (dominates(population.get(q), population.get(p))) {
                    dominationCount[p]++;
                }
            }
            if (dominationCount[p] == 0) {
                population.get(p).setRank(1);
                firstFront.add(population.get(p));
            }
        }

        fronts.add(firstFront);

        // Génération des fronts suivants
        int i = 0;
        while (!fronts.get(i).isEmpty()) {
            List<Individual> nextFront = new ArrayList<>();
            for (Individual pInd : fronts.get(i)) {
                int pIndex = population.indexOf(pInd);
                for (int qIndex : dominated.get(pIndex)) {
                    dominationCount[qIndex]--;
                    if (dominationCount[qIndex] == 0) {
                        population.get(qIndex).setRank(i + 2);
                        nextFront.add(population.get(qIndex));
                    }
                }
            }
            i++;
            if (!nextFront.isEmpty())
                fronts.add(nextFront);
            else
                break;
        }

        return fronts;
    }

    // Vérifie si a domine b
    private static boolean dominates(Individual a, Individual b) {
        boolean betterInAtLeastOne = false;
        double[] objA = a.getObjectives();
        double[] objB = b.getObjectives();

        for (int i = 0; i < objA.length; i++) {
            if (objA[i] > objB[i]) return false; // a est pire dans un objectif
            if (objA[i] < objB[i]) betterInAtLeastOne = true;
        }
        return betterInAtLeastOne;
    }
}