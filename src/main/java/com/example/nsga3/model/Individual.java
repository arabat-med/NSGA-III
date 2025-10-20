package com.example.nsga3.model;

import java.util.Arrays;

public class Individual {
    private double[] objectives;  // vecteur des objectifs
    private double[] variables;   // vecteur des variables de décision
    private int rank;             // front rank
    private double crowdingDistance;

    public Individual(double[] variables, double[] objectives) {
        this.variables = variables;
        this.objectives = objectives;
    }

    // Getters & Setters
    public double[] getObjectives() { return objectives; }
    public double[] getVariables() { return variables; }
    public int getRank() { return rank; }
    public void setRank(int rank) { this.rank = rank; }
    public double getCrowdingDistance() { return crowdingDistance; }
    public void setCrowdingDistance(double cd) { this.crowdingDistance = cd; }

    @Override
    public String toString() {
        return "Individual{" +
                "objectives=" + Arrays.toString(objectives) +
                ", rank=" + rank +
                '}';
    }
}
