package com.example.detectivex.utils;

public class Constants {

    // Clés des Intents
    public static final String EXTRA_ENQUETE_ID = "enquete_id";
    public static final String EXTRA_DIFFICULTE = "difficulte";
    public static final String EXTRA_TEMPS_RESTANT = "temps_restant";
    public static final String EXTRA_INDICES_CONSULTES = "indices_consultes";
    public static final String EXTRA_ERREURS = "erreurs";
    public static final String EXTRA_SUCCES = "succes";
    public static final String EXTRA_SCORE = "score";
    public static final String EXTRA_COUPABLE = "coupable";

    // Préférences
    public static final String PREFS_NAME = "detectivex_prefs";
    public static final String PREF_NOM_JOUEUR = "nom_joueur";

    // Barème du score
    public static final int POINTS_VICTOIRE = 100;
    public static final int PENALITE_INDICE = 5;
    public static final int PENALITE_ERREUR = 50;
    public static final int INDICES_GRATUITS = 3;

    private Constants() { }
}