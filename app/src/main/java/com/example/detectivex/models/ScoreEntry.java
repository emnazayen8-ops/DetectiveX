package com.example.detectivex.models;

public class ScoreEntry {
    private final String joueur;
    private final int score;
    private final String enquete;
    private final String date;
    private final String difficulte;

    public ScoreEntry(String joueur, int score, String enquete,
                      String date, String difficulte) {
        this.joueur = joueur;
        this.score = score;
        this.enquete = enquete;
        this.date = date;
        this.difficulte = difficulte;
    }

    public String getJoueur() { return joueur; }
    public int getScore() { return score; }
    public String getEnquete() { return enquete; }
    public String getDate() { return date; }
    public String getDifficulte() { return difficulte; }
}