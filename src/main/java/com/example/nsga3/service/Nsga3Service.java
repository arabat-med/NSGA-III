package com.example.nsga3.service;

import com.example.nsga3.model.Individual;
import com.example.nsga3.model.Population;
import com.example.nsga3.utils.NonDominatedSort;

import java.util.List;

public class Nsga3Service {

    public void runPart1(Population parents, double mutationRate) {

        // Ligne 1 : Initialisation St vide et compteur i
        Population St = new Population();
        int i = 1;

        // Ligne 2 : Génération enfants Qt
        Population Qt = GeneticOperators.generateChildren(parents, mutationRate);

        // Ligne 3 : Combinaison Pt + Qt
        Population Rt = new Population();
        Rt.addAll(parents);
        Rt.addAll(Qt);

        // Ligne 4 : Tri en fronts complets
        List<List<Individual>> fronts = NonDominatedSort.sort(Rt.getIndividuals());

        // Ligne 5 : repeat (préparation pour Partie 2)
        System.out.println("Population combinée Rt:");
        Rt.getIndividuals().forEach(System.out::println);

        System.out.println("\nFronts triés (Fast Non-Dominated Sort complet):");
        for (int f = 0; f < fronts.size(); f++) {
            System.out.println("Front F" + (f + 1) + " : " + fronts.get(f).size() + " individus");
        }
    }
}