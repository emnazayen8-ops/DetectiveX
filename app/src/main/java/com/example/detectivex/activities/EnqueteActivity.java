package com.example.detectivex.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.detectivex.R;
import com.example.detectivex.data.EnqueteRepository;
import com.example.detectivex.models.Difficulte;
import com.example.detectivex.models.Enquete;
import com.example.detectivex.models.Indice;
import com.example.detectivex.models.Suspect;
import com.example.detectivex.utils.Constants;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class EnqueteActivity extends AppCompatActivity {

    private Enquete enquete;
    private Difficulte difficulte;
    private CountDownTimer chrono;
    private AlertDialog dialogue;
    private int tempsRestant;
    private int indicesConsultes = 0;
    private boolean termine = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enquete);

        int id = getIntent().getIntExtra(Constants.EXTRA_ENQUETE_ID, 1);
        difficulte = Difficulte.valueOf(
                getIntent().getStringExtra(Constants.EXTRA_DIFFICULTE));
        enquete = EnqueteRepository.getEnquete(id, difficulte);

        ListView listIndices = findViewById(R.id.listIndices);
        ListView listSuspects = findViewById(R.id.listSuspects);

        afficherIndices(listIndices);
        afficherSuspects(listSuspects);

        findViewById(R.id.btnIndices).setOnClickListener(v -> {
            listIndices.setVisibility(View.VISIBLE);
            listSuspects.setVisibility(View.GONE);
        });
        findViewById(R.id.btnSuspects).setOnClickListener(v -> {
            listIndices.setVisibility(View.GONE);
            listSuspects.setVisibility(View.VISIBLE);
        });
        findViewById(R.id.btnAccuser).setOnClickListener(v -> accuser());

        demarrerChrono();
    }

    private void afficherIndices(ListView liste) {
        List<String> lignes = new ArrayList<>();
        for (int i = 0; i < enquete.getIndices().size(); i++) {
            lignes.add(getString(R.string.indice_cache, i + 1));
        }
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, R.layout.item_texte, lignes);
        liste.setAdapter(adapter);

        liste.setOnItemClickListener((parent, view, position, rowId) -> {
            Indice indice = enquete.getIndices().get(position);
            if (!indice.isConsulte()) {
                indice.setConsulte(true);
                indicesConsultes++;
                lignes.set(position, getString(
                        R.string.indice_revele, position + 1, indice.getTexte()));
                adapter.notifyDataSetChanged();
            }
        });
    }

    private void afficherSuspects(ListView liste) {
        List<String> lignes = new ArrayList<>();
        for (Suspect s : enquete.getSuspects()) {
            lignes.add(getString(R.string.suspect_titre,
                    s.getNom(), s.getAge(), s.getProfession())
                    + "\n\n« " + s.getTemoignage() + " »");
        }
        liste.setAdapter(new ArrayAdapter<>(this, R.layout.item_texte, lignes));
    }

    private void demarrerChrono() {
        TextView txtChrono = findViewById(R.id.txtChrono);
        tempsRestant = difficulte.getDureeSecondes();

        chrono = new CountDownTimer(tempsRestant * 1000L, 1000) {
            @Override
            public void onTick(long millis) {
                tempsRestant = (int) ((millis + 999) / 1000);
                txtChrono.setText(String.format(Locale.getDefault(), "%02d:%02d",
                        tempsRestant / 60, tempsRestant % 60));
            }

            @Override
            public void onFinish() {
                tempsRestant = 0;
                txtChrono.setText("00:00");
                terminer(false, false);
            }
        }.start();
    }

    private void accuser() {
        String[] noms = new String[enquete.getSuspects().size()];
        for (int i = 0; i < noms.length; i++) {
            noms[i] = enquete.getSuspects().get(i).getNom();
        }
        int[] choix = {-1};

        dialogue = new AlertDialog.Builder(this)
                .setTitle(R.string.btn_accuser)
                .setSingleChoiceItems(noms, -1, (d, which) -> choix[0] = which)
                .setPositiveButton(R.string.btn_valider, null)
                .setNegativeButton(android.R.string.cancel, null)
                .show();

        dialogue.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            if (choix[0] == -1) {
                Toast.makeText(this, R.string.msg_choisir_suspect,
                        Toast.LENGTH_SHORT).show();
                return;
            }
            boolean succes = noms[choix[0]].equals(enquete.getCoupable());
            terminer(succes, !succes);
        });
    }

    private void terminer(boolean succes, boolean mauvaiseAccusation) {
        if (termine) return;
        termine = true;
        chrono.cancel();
        if (dialogue != null) dialogue.dismiss();

        Intent intent = new Intent(this, ResultatActivity.class);
        intent.putExtra(Constants.EXTRA_ENQUETE_ID, enquete.getId());
        intent.putExtra(Constants.EXTRA_DIFFICULTE, difficulte.name());
        intent.putExtra(Constants.EXTRA_SUCCES, succes);
        intent.putExtra(Constants.EXTRA_ERREURS, mauvaiseAccusation ? 1 : 0);
        intent.putExtra(Constants.EXTRA_TEMPS_RESTANT, tempsRestant);
        intent.putExtra(Constants.EXTRA_INDICES_CONSULTES, indicesConsultes);
        intent.putExtra(Constants.EXTRA_COUPABLE, enquete.getCoupable());
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (chrono != null) chrono.cancel();
    }
}