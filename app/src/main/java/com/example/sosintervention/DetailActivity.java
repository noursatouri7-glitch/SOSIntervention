package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    // Houni n3arfou el clés mte3 el Intent bel initiales GJ bech ma ysirch conflit
    public static final String EXTRA_NOM_GJ = "com.example.sosintervention.EXTRA_NOM_GJ";
    public static final String EXTRA_SPECIALITE_GJ = "com.example.sosintervention.EXTRA_SPECIALITE_GJ";
    public static final String EXTRA_TARIF_GJ = "com.example.sosintervention.EXTRA_TARIF_GJ";
    public static final String EXTRA_DISPO_GJ = "com.example.sosintervention.EXTRA_DISPO_GJ";
    public static final String EXTRA_TEL_GJ = "com.example.sosintervention.EXTRA_TEL_GJ";
    public static final String EXTRA_EMAIL_GJ = "com.example.sosintervention.EXTRA_EMAIL_GJ";
    public static final String EXTRA_GPS_GJ = "com.example.sosintervention.EXTRA_GPS_GJ";
    public static final String EXTRA_RANG_GJ = "com.example.sosintervention.EXTRA_RANG_GJ";
    public static final String EXTRA_TOTAL_GJ = "com.example.sosintervention.EXTRA_TOTAL_GJ";
    public static final String EXTRA_ICONE_GJ = "com.example.sosintervention.EXTRA_ICONE_GJ";

    private TextView tvRang, tvNomExpert, tvSpecialite, tvTarif, tvDisponibilite;
    private TextView tvTelephone, tvEmail, tvCoordonnees;
    private ImageView ivIconeExpert;
    private Button btnAppeler, btnLocaliser, btnDevis;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Houni norbtou el classe Java bel fichier XML mte3 el fiche
        setContentView(R.layout.activity_detail);

        // Houni njibou les composants men el layout XML
        tvRang = findViewById(R.id.tvRang);
        ivIconeExpert = findViewById(R.id.ivIconeExpert);
        tvNomExpert = findViewById(R.id.tvNomExpert);
        tvSpecialite = findViewById(R.id.tvSpecialite);
        tvTarif = findViewById(R.id.tvTarif);
        tvDisponibilite = findViewById(R.id.tvDisponibilite);
        tvTelephone = findViewById(R.id.tvTelephone);
        tvEmail = findViewById(R.id.tvEmail);
        tvCoordonnees = findViewById(R.id.tvCoordonnees);

        btnAppeler = findViewById(R.id.btnAppeler);
        btnLocaliser = findViewById(R.id.btnLocaliser);
        btnDevis = findViewById(R.id.btnDevis);

        // Houni naqraw el données elli ba3thethom MainActivity fel Intent
        Intent intentRecu = getIntent();
        if (intentRecu != null && intentRecu.getExtras() != null) {
            String nom = intentRecu.getStringExtra(EXTRA_NOM_GJ);
            String specialite = intentRecu.getStringExtra(EXTRA_SPECIALITE_GJ);
            double tarif = intentRecu.getDoubleExtra(EXTRA_TARIF_GJ, 0.0);
            boolean estDispo = intentRecu.getBooleanExtra(EXTRA_DISPO_GJ, false);
            String tel = intentRecu.getStringExtra(EXTRA_TEL_GJ);
            String email = intentRecu.getStringExtra(EXTRA_EMAIL_GJ);
            String gps = intentRecu.getStringExtra(EXTRA_GPS_GJ);
            int rang = intentRecu.getIntExtra(EXTRA_RANG_GJ, 1);
            int total = intentRecu.getIntExtra(EXTRA_TOTAL_GJ, 1);
            int iconeResId = intentRecu.getIntExtra(EXTRA_ICONE_GJ, R.mipmap.ic_launcher);

            // Houni n3abbiw les vues bel valeurs elli wselna bihom
            tvRang.setText("Intervenant n°" + rang + " sur " + total);
            ivIconeExpert.setImageResource(iconeResId);
            tvNomExpert.setText(nom != null ? nom : "Expert inconnu");
            tvSpecialite.setText(specialite != null ? specialite : "Non précisée");
            tvTarif.setText(tarif + " DT/h");
            tvDisponibilite.setText(estDispo ? "Disponible immédiatement" : "Indisponible actuellement");
            tvTelephone.setText("Téléphone : " + (tel != null ? tel : "Non renseigné"));
            tvEmail.setText("Email : " + (email != null ? email : "Non renseigné"));
            tvCoordonnees.setText("Position GPS : " + (gps != null ? gps : "Non renseignée"));
        } else {
            // Houni ken ma famech extras, naffichiw message w nsakrou el page
            Toast.makeText(this, "Aucune donnée d'intervenant reçue", Toast.LENGTH_SHORT).show();
        }
    }
}