package com.example.detectivex.activities;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.detectivex.R;
import com.example.detectivex.adapters.ScoreAdapter;
import com.example.detectivex.database.DatabaseHelper;

public class ScoreboardActivity extends AppCompatActivity {

    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scoreboard);

        db = new DatabaseHelper(this);
        ListView liste = findViewById(R.id.listScores);
        liste.setEmptyView(findViewById(R.id.txtVide));
        afficher(liste);

        findViewById(R.id.btnEffacer).setOnClickListener(v -> {
            db.supprimerTout();
            afficher(liste);
        });
    }

    private void afficher(ListView liste) {
        liste.setAdapter(new ScoreAdapter(this, db.getTopScores(10)));
    }

    @Override
    protected void onDestroy() {
        db.close();
        super.onDestroy();
    }
}