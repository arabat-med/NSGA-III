package com.example.nsga3.model;

import java.util.ArrayList;
import java.util.List;

public class Population {
    private List<Individual> individuals;

    public Population() {
        this.individuals = new ArrayList<>();
    }

    public void addIndividual(Individual ind) { individuals.add(ind); }
    public List<Individual> getIndividuals() { return individuals; }
    public int size() { return individuals.size(); }

    public void addAll(Population pop) { individuals.addAll(pop.getIndividuals()); }
}
