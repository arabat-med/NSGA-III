package com.example.nsga3.service;

import com.example.nsga3.model.Individual;
import com.example.nsga3.model.Population;

import java.util.Random;

public class GeneticOperators {

    private static Random rand = new Random();

    // Recombinaison simple (crossover) pour créer un enfant
    public static Individual crossover(Individual parent1, Individual parent2) {
        double[] vars1 = parent1.getVariables();
        double[] vars2 = parent2.getVariables();
        double[] childVars = new double[vars1.length];

        for (int i = 0; i < vars1.length; i++) {
            childVars[i] = rand.nextBoolean() ? vars1[i] : vars2[i];
        }
        double[] objectives = evaluateObjectives(childVars);
        return new Individual(childVars, objectives);
    }

    // Mutation simple
    public static void mutate(Individual ind, double mutationRate) {
        double[] vars = ind.getVariables();
        for (int i = 0; i < vars.length; i++) {
            if (rand.nextDouble() < mutationRate) {
                vars[i] += rand.nextGaussian() * 0.1; // perturbation normale
            }
        }
        ind.setRank(0);
    }

    // Création de la population enfant Qt
    public static Population generateChildren(Population parents, double mutationRate) {
        Population children = new Population();
        int N = parents.size();

        for (int i = 0; i < N; i++) {
            Individual p1 = parents.getIndividuals().get(rand.nextInt(N));
            Individual p2 = parents.getIndividuals().get(rand.nextInt(N));
            Individual child = crossover(p1, p2);
            mutate(child, mutationRate);
            children.addIndividual(child);
        }
        return children;
    }

    // Exemple d’évaluation (à personnaliser selon ton problème)
    private static double[] evaluateObjectives(double[] variables) {
        double[] obj = new double[2];
        obj[0] = variables[0];           // objectif 1
        obj[1] = 1 - variables[0];       // objectif 2
        return obj;
    }
}