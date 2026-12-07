package com.example.detectivex.models;

import java.util.List;

public class Enquete {
    private final int id;
    private final String titre;
    private final String description;
    private final int imageRes;
    private final String coupable;
    private final List<Suspect> suspects;
    private final List<Indice> indices;

    public Enquete(int id, String titre, String description, int imageRes,
                   String coupable, List<Suspect> suspects, List<Indice> indices) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.imageRes = imageRes;
        this.coupable = coupable;
        this.suspects = suspects;
        this.indices = indices;
    }

    public int getId() { return id; }
    public String getTitre() { return titre; }
    public String getDescription() { return description; }
    public int getImageRes() { return imageRes; }
    public String getCoupable() { return coupable; }
    public List<Suspect> getSuspects() { return suspects; }
    public List<Indice> getIndices() { return indices; }
}