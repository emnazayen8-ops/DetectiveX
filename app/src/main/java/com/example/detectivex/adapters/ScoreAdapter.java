package com.example.detectivex.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.detectivex.R;
import com.example.detectivex.models.ScoreEntry;

import java.util.List;

public class ScoreAdapter extends ArrayAdapter<ScoreEntry> {

    public ScoreAdapter(Context context, List<ScoreEntry> scores) {
        super(context, R.layout.item_score, scores);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_score, parent, false);
        }

        ScoreEntry s = getItem(position);

        ((TextView) convertView.findViewById(R.id.txtRang))
                .setText(String.valueOf(position + 1));
        ((TextView) convertView.findViewById(R.id.txtJoueur))
                .setText(s.getJoueur());
        ((TextView) convertView.findViewById(R.id.txtDetails))
                .setText(s.getEnquete() + " • " + s.getDifficulte() + " • " + s.getDate());
        ((TextView) convertView.findViewById(R.id.txtPoints))
                .setText(String.valueOf(s.getScore()));

        return convertView;
    }
}