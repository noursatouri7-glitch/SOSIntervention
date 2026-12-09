package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Locale;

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

    // Houni ViewHolder bach n7afdhou 3la les vues w n3awdou nista3mlou convertView بلا inflation zayda
    private static class ViewHolder {
        ImageView imgSpecialite;
        TextView txtNom;
        TextView txtSpecialite;
        TextView txtTarif;
        View viewDisponibilite;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;

        // Houni n3mlou inflation ken ki convertView ykoun null w nista3mlouh ki ykoun mawjoud
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_expert, parent, false);
            holder = new ViewHolder();
            holder.imgSpecialite = convertView.findViewById(R.id.imgSpecialite);
            holder.txtNom = convertView.findViewById(R.id.txtNom);
            holder.txtSpecialite = convertView.findViewById(R.id.txtSpecialite);
            holder.txtTarif = convertView.findViewById(R.id.txtTarif);
            holder.viewDisponibilite = convertView.findViewById(R.id.viewDisponibilite);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        // Houni njibou el expert mta3 position hedhi w n3amrou les donnees
        Expert expert = getItem(position);
        if (expert != null) {
            // 05 - Naffichiw l'icone mta3 specialite (b fallback ken resId == 0)
            int iconeResId = expert.getIconeResId();
            if (iconeResId != 0) {
                holder.imgSpecialite.setImageResource(iconeResId);
            } else {
                holder.imgSpecialite.setImageResource(R.drawable.ic_plombier);
            }

            // 05 - Naffichiw el nom bel gras w el specialite
            holder.txtNom.setText(expert.getNom());
            holder.txtNom.setTypeface(null, Typeface.BOLD);
            holder.txtSpecialite.setText(expert.getSpecialite());

            // 06 // tarif horaire b DT/h
            double tarif = expert.getTarifHoraire();
            String tarifFormate = (tarif == (long) tarif)
                    ? String.format(Locale.getDefault(), "%d DT/h", (long) tarif)
                    : String.format(Locale.getDefault(), "%.2f DT/h", tarif);
            holder.txtTarif.setText(tarifFormate);

            // pastille disponibilite: vert ken dispo, rouge sinon
            GradientDrawable pastille = new GradientDrawable();
            pastille.setShape(GradientDrawable.OVAL);
            if (expert.isDisponible()) {
                pastille.setColor(Color.parseColor("#2E7D32"));
            } else {
                pastille.setColor(Color.parseColor("#C62828"));
            }
            holder.viewDisponibilite.setBackground(pastille);

            // 08 & 09 - styles conditionnels + reinitialisation au recyclage de convertView
            if (!expert.isDisponible() && tarif > 50.0) {
                convertView.setBackgroundColor(Color.parseColor("#E0E0E0"));
                holder.txtTarif.setTextColor(Color.parseColor("#C62828"));
                holder.txtTarif.setPaintFlags(holder.txtTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            } else {
                convertView.setBackgroundColor(Color.TRANSPARENT);
                holder.txtTarif.setTextColor(Color.parseColor("#212121"));
                holder.txtTarif.setPaintFlags(holder.txtTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
            }
        }

        return convertView;
    }
}