package com.example.detectivex.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.detectivex.R;
import com.example.detectivex.data.EnqueteRepository;
import com.example.detectivex.database.DatabaseHelper;
import com.example.detectivex.models.Difficulte;
import com.example.detectivex.models.Enquete;
import com.example.detectivex.models.ScoreEntry;
import com.example.detectivex.utils.Constants;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ResultatActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultat);

        Intent data = getIntent();
        int enqueteId = data.getIntExtra(Constants.EXTRA_ENQUETE_ID, 1);
        Difficulte difficulte = Difficulte.valueOf(
                data.getStringExtra(Constants.EXTRA_DIFFICULTE));
        boolean succes = data.getBooleanExtra(Constants.EXTRA_SUCCES, false);
        int erreurs = data.getIntExtra(Constants.EXTRA_ERREURS, 0);
        int temps = data.getIntExtra(Constants.EXTRA_TEMPS_RESTANT, 0);
        int indices = data.getIntExtra(Constants.EXTRA_INDICES_CONSULTES, 0);
        String coupable = data.getStringExtra(Constants.EXTRA_COUPABLE);

        // Calcul du score
        int score = 0; // temps écoulé
        int message = R.string.msg_temps_ecoule;

        if (succes) {
            int supplementaires = Math.max(0, indices - Constants.INDICES_GRATUITS);
            score = Constants.POINTS_VICTOIRE + temps
                    - supplementaires * Constants.PENALITE_INDICE;
            message = R.string.msg_victoire;
        } else if (erreurs > 0) {
            score = -Constants.PENALITE_ERREUR;
            message = R.string.msg_mauvaise_accusation;
        }

        TextView txtMessage = findViewById(R.id.txtMessage);
        txtMessage.setText(message);
        txtMessage.setTextColor(getColor(succes ? R.color.vert_succes : R.color.rouge_alerte));

        TextView txtCoupable = findViewById(R.id.txtCoupable);
        txtCoupable.setText(getString(R.string.label_vrai_coupable) + " : " + coupable);

        TextView txtScore = findViewById(R.id.txtScore);
        txtScore.setText(getString(R.string.score_final, score));

        // Enregistrer une seule fois
        if (savedInstanceState == null) {
            Enquete enquete = EnqueteRepository.getEnquete(enqueteId, difficulte);
            String joueur = getSharedPreferences(Constants.PREFS_NAME, MODE_PRIVATE)
                    .getString(Constants.PREF_NOM_JOUEUR, "Détective");
            String date = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                    .format(new Date());

            try (DatabaseHelper db = new DatabaseHelper(this)) {
                db.ajouterScore(new ScoreEntry(joueur, score, enquete.getTitre(),
                        date, getString(difficulte.getLibelleRes())));
            }
        }

        findViewById(R.id.btnRejouer).setOnClickListener(v -> {
            Intent intent = new Intent(this, PresentationActivity.class);
            intent.putExtra(Constants.EXTRA_ENQUETE_ID, enqueteId);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.btnMenu).setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }
}