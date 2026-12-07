package com.example.detectivex.models;

import com.example.detectivex.R;

public enum Difficulte {
    FACILE(R.string.difficulte_facile, 3, 3, 300),
    MOYEN(R.string.difficulte_moyen, 5, 5, 180),
    DIFFICILE(R.string.difficulte_difficile, 8, 8, 120);

    private final int libelleRes;
    private final int nbSuspects;
    private final int nbIndices;
    private final int dureeSecondes;

    Difficulte(int libelleRes, int nbSuspects, int nbIndices, int dureeSecondes) {
        this.libelleRes = libelleRes;
        this.nbSuspects = nbSuspects;
        this.nbIndices = nbIndices;
        this.dureeSecondes = dureeSecondes;
    }

    public int getLibelleRes() { return libelleRes; }
    public int getNbSuspects() { return nbSuspects; }
    public int getNbIndices() { return nbIndices; }
    public int getDureeSecondes() { return dureeSecondes; }
}