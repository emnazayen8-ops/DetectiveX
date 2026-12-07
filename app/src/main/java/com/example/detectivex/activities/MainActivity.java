package com.example.detectivex.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.detectivex.R;
import com.example.detectivex.utils.Constants;

public class MainActivity extends AppCompatActivity {

    private EditText edtNom;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNom = findViewById(R.id.edtNom);
        prefs = getSharedPreferences(Constants.PREFS_NAME, MODE_PRIVATE);

        // Réafficher le dernier nom saisi
        edtNom.setText(prefs.getString(Constants.PREF_NOM_JOUEUR, ""));

        findViewById(R.id.btnJouer).setOnClickListener(v -> jouer());

        findViewById(R.id.btnScores).setOnClickListener(v ->
                startActivity(new Intent(this, ScoreboardActivity.class)));

        findViewById(R.id.btnQuitter).setOnClickListener(v -> finishAffinity());
    }

    private void jouer() {
        String nom = edtNom.getText().toString().trim();

        if (nom.isEmpty()) {
            edtNom.setError(getString(R.string.erreur_nom));
            edtNom.requestFocus();
            return;
        }

        prefs.edit().putString(Constants.PREF_NOM_JOUEUR, nom).apply();
        startActivity(new Intent(this, EnqueteListActivity.class));
    }
}