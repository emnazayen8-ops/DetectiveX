package com.example.detectivex.models;

public class Indice {
    private final String texte;
    private boolean consulte;

    public Indice(String texte) {
        this.texte = texte;
    }

    public String getTexte() { return texte; }
    public boolean isConsulte() { return consulte; }
    public void setConsulte(boolean consulte) { this.consulte = consulte; }
}