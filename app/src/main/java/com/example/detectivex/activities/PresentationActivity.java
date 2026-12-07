package com.example.detectivex.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.detectivex.R;
import com.example.detectivex.data.EnqueteRepository;
import com.example.detectivex.models.Difficulte;
import com.example.detectivex.models.Enquete;
import com.example.detectivex.utils.Constants;

public class PresentationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_presentation);

        int enqueteId = getIntent().getIntExtra(Constants.EXTRA_ENQUETE_ID, 1);
        Enquete enquete = EnqueteRepository.getEnquete(enqueteId, Difficulte.FACILE);

        ImageView image = findViewById(R.id.imgAffaire);
        TextView titre = findViewById(R.id.txtTitre);
        TextView description = findViewById(R.id.txtDescription);
        RadioGroup groupe = findViewById(R.id.groupDifficulte);

        image.setImageResource(enquete.getImageRes());
        titre.setText(enquete.getTitre());
        description.setText(enquete.getDescription());

        findViewById(R.id.btnCommencer).setOnClickListener(v -> {
            Difficulte difficulte = Difficulte.FACILE;
            int choix = groupe.getCheckedRadioButtonId();

            if (choix == R.id.radioMoyen) {
                difficulte = Difficulte.MOYEN;
            } else if (choix == R.id.radioDifficile) {
                difficulte = Difficulte.DIFFICILE;
            }

            Intent intent = new Intent(this, EnqueteActivity.class);
            intent.putExtra(Constants.EXTRA_ENQUETE_ID, enqueteId);
            intent.putExtra(Constants.EXTRA_DIFFICULTE, difficulte.name());
            startActivity(intent);
        });
    }
}