package com.example.detectivex.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.detectivex.models.ScoreEntry;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "detectivex.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE = "scores";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "joueur TEXT NOT NULL, "
                + "score INTEGER NOT NULL, "
                + "enquete TEXT NOT NULL, "
                + "date TEXT NOT NULL, "
                + "difficulte TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    // CREATE
    public void ajouterScore(ScoreEntry entry) {
        ContentValues values = new ContentValues();
        values.put("joueur", entry.getJoueur());
        values.put("score", entry.getScore());
        values.put("enquete", entry.getEnquete());
        values.put("date", entry.getDate());
        values.put("difficulte", entry.getDifficulte());
        getWritableDatabase().insert(TABLE, null, values);
    }

    // READ
    public List<ScoreEntry> getTopScores(int limite) {
        List<ScoreEntry> scores = new ArrayList<>();
        try (Cursor c = getReadableDatabase().query(TABLE,
                new String[]{"joueur", "score", "enquete", "date", "difficulte"},
                null, null, null, null, "score DESC", String.valueOf(limite))) {
            while (c.moveToNext()) {
                scores.add(new ScoreEntry(c.getString(0), c.getInt(1),
                        c.getString(2), c.getString(3), c.getString(4)));
            }
        }
        return scores;
    }

    // UPDATE
    public void renommerJoueur(String ancien, String nouveau) {
        ContentValues values = new ContentValues();
        values.put("joueur", nouveau);
        getWritableDatabase().update(TABLE, values, "joueur = ?", new String[]{ancien});
    }

    // DELETE
    public void supprimerTout() {
        getWritableDatabase().delete(TABLE, null, null);
    }
}