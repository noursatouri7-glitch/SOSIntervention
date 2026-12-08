package com.example.sosintervention;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    private final LayoutInflater inflater;
    private final ArrayList<Expert> experts;

    // Houni constructeur mta3 ExpertAdapter b liste el experts
    public ExpertAdapter(@NonNull Context context, @NonNull ArrayList<Expert> experts) {
        super(context, 0, experts);
        this.inflater = LayoutInflater.from(context);
        this.experts = experts;
    }

    // Houni nbadlou liste el experts w n3aytou lel notifyDataSetChanged بلا ma n3awdou adapter jdid
    public void updateExperts(@NonNull ArrayList<Expert> newExperts) {
        this.experts.clear();
        this.experts.addAll(newExperts);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // Houni nbadlou el affichage fi etape 04
        return super.getView(position, convertView, parent);
    }
}