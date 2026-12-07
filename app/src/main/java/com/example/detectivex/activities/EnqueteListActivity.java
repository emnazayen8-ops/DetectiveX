package com.example.detectivex.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.detectivex.R;
import com.example.detectivex.adapters.EnqueteAdapter;
import com.example.detectivex.data.EnqueteRepository;
import com.example.detectivex.models.Enquete;
import com.example.detectivex.utils.Constants;

import java.util.List;

public class EnqueteListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enquete_list);

        List<Enquete> enquetes = EnqueteRepository.getToutes();

        ListView liste = findViewById(R.id.listEnquetes);
        liste.setAdapter(new EnqueteAdapter(this, enquetes));

        liste.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, PresentationActivity.class);
            intent.putExtra(Constants.EXTRA_ENQUETE_ID, enquetes.get(position).getId());
            startActivity(intent);
        });
    }
}