package com.example.detectivex.models;

public class Suspect {
    private final String nom;
    private final int age;
    private final String profession;
    private final String temoignage;

    public Suspect(String nom, int age, String profession, String temoignage) {
        this.nom = nom;
        this.age = age;
        this.profession = profession;
        this.temoignage = temoignage;
    }

    public String getNom() { return nom; }
    public int getAge() { return age; }
    public String getProfession() { return profession; }
    public String getTemoignage() { return temoignage; }
}