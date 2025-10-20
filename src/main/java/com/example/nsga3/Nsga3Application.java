package com.example.nsga3;

import com.example.nsga3.model.Individual;
import com.example.nsga3.model.Population;
import com.example.nsga3.service.Nsga3Service;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Nsga3Application implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Nsga3Application.class, args);
    }

    @Override
    public void run(String... args) {

        // Exemple : population parentale Pt
        Population Pt = new Population();
        Pt.addIndividual(new Individual(new double[]{0.1}, new double[]{0.1, 0.9}));
        Pt.addIndividual(new Individual(new double[]{0.5}, new double[]{0.5, 0.5}));
        Pt.addIndividual(new Individual(new double[]{0.9}, new double[]{0.9, 0.1}));

        double mutationRate = 0.1;

        Nsga3Service nsga3 = new Nsga3Service();
        nsga3.runPart1(Pt, mutationRate);
    }
}