package com.example.detectivex.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.detectivex.R;
import com.example.detectivex.models.Enquete;

import java.util.List;

public class EnqueteAdapter extends ArrayAdapter<Enquete> {

    public EnqueteAdapter(Context context, List<Enquete> enquetes) {
        super(context, R.layout.item_enquete, enquetes);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_enquete, parent, false);
        }

        Enquete enquete = getItem(position);
        ImageView image = convertView.findViewById(R.id.imgEnquete);
        TextView titre = convertView.findViewById(R.id.txtTitreEnquete);

        image.setImageResource(enquete.getImageRes());
        titre.setText(enquete.getTitre());

        return convertView;
    }
}