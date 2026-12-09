package com.example.sosintervention;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.Locale;

public class DetailActivity extends AppCompatActivity {

    // Houni n3arfou el 11 clés exacts bel initiales GJ bech netfehmou m3a Membre 1
    public static final String GJ_EXPERT_NOM = "GJ_EXPERT_NOM";
    public static final String GJ_EXPERT_SPECIALITE = "GJ_EXPERT_SPECIALITE";
    public static final String GJ_EXPERT_TARIF = "GJ_EXPERT_TARIF";
    public static final String GJ_EXPERT_TELEPHONE = "GJ_EXPERT_TELEPHONE";
    public static final String GJ_EXPERT_EMAIL = "GJ_EXPERT_EMAIL";
    public static final String GJ_EXPERT_LATITUDE = "GJ_EXPERT_LATITUDE";
    public static final String GJ_EXPERT_LONGITUDE = "GJ_EXPERT_LONGITUDE";
    public static final String GJ_EXPERT_DISPONIBLE = "GJ_EXPERT_DISPONIBLE";
    public static final String GJ_EXPERT_ICONE = "GJ_EXPERT_ICONE";
    public static final String GJ_EXPERT_POSITION = "GJ_EXPERT_POSITION";
    public static final String GJ_EXPERT_TOTAL = "GJ_EXPERT_TOTAL";

    private TextView tvRang, tvNomExpert, tvSpecialite, tvTarif, tvDisponibilite;
    private TextView tvTelephone, tvEmail, tvCoordonnees;
    private ImageView ivIconeExpert;
    private Button btnAppeler, btnLocaliser, btnDevis;

    // Houni nkhazzou el données elli bech nesta3mlouhom fel boutons (Appeler, Localiser, Devis)
    private String nomExpert = "";
    private String specialiteExpert = "";
    private String telephoneExpert = "";
    private String emailExpert = "";
    private double latitudeExpert = 0.0;
    private double longitudeExpert = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Houni norbtou el classe Java bel fichier XML mte3 el fiche
        setContentView(R.layout.activity_detail);

        // Houni nfa3lou bouton Retour fel barre d'action
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.titre_fiche_detail);
        }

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

        // Houni naqraw el données elli ba3thethom MainActivity fel Intent bel contrat GJ
        Intent intentRecu = getIntent();
        if (intentRecu != null && intentRecu.getExtras() != null) {
            nomExpert = intentRecu.getStringExtra(GJ_EXPERT_NOM);
            specialiteExpert = intentRecu.getStringExtra(GJ_EXPERT_SPECIALITE);
            double tarif = intentRecu.getDoubleExtra(GJ_EXPERT_TARIF, 0.0);
            telephoneExpert = intentRecu.getStringExtra(GJ_EXPERT_TELEPHONE);
            emailExpert = intentRecu.getStringExtra(GJ_EXPERT_EMAIL);
            latitudeExpert = intentRecu.getDoubleExtra(GJ_EXPERT_LATITUDE, 0.0);
            longitudeExpert = intentRecu.getDoubleExtra(GJ_EXPERT_LONGITUDE, 0.0);
            boolean estDispo = intentRecu.getBooleanExtra(GJ_EXPERT_DISPONIBLE, false);
            int iconeResId = intentRecu.getIntExtra(GJ_EXPERT_ICONE, R.mipmap.ic_launcher);
            int position = intentRecu.getIntExtra(GJ_EXPERT_POSITION, 1);
            int total = intentRecu.getIntExtra(GJ_EXPERT_TOTAL, 1);

            // Houni n3abbiw les vues bel valeurs elli wselna bihom
            tvRang.setText("Intervenant n°" + position + " sur " + total);
            ivIconeExpert.setImageResource(iconeResId);
            tvNomExpert.setText(nomExpert != null ? nomExpert : "Expert inconnu");
            tvSpecialite.setText(specialiteExpert != null ? specialiteExpert : "Non précisée");
            tvTarif.setText(String.format(Locale.FRANCE, "%.2f DT/h", tarif));
            if (estDispo) {
                tvDisponibilite.setText(R.string.statut_disponible);
                tvDisponibilite.setTextColor(ContextCompat.getColor(this, R.color.statut_disponible_vert));
            } else {
                tvDisponibilite.setText(R.string.statut_indisponible);
                tvDisponibilite.setTextColor(ContextCompat.getColor(this, R.color.statut_indisponible_rouge));
            }
            tvTelephone.setText("Téléphone : " + (telephoneExpert != null ? telephoneExpert : "Non renseigné"));
            tvEmail.setText("Email : " + (emailExpert != null ? emailExpert : "Non renseigné"));
            tvCoordonnees.setText("Position GPS : " + latitudeExpert + ", " + longitudeExpert);
        } else {
            // Houni ken ma famech extras, naffichiw message d'erreur
            Toast.makeText(this, "Aucune donnée d'intervenant reçue", Toast.LENGTH_SHORT).show();
        }

        // 1. Bouton Appeler : y7ell el composeur téléphonique bel num mte3 l'expert
        btnAppeler.setOnClickListener(v -> {
            if (telephoneExpert != null && !telephoneExpert.isEmpty()) {
                Intent intentAppel = new Intent(Intent.ACTION_DIAL);
                intentAppel.setData(Uri.parse("tel:" + telephoneExpert));
                if (intentAppel.resolveActivity(getPackageManager()) != null) {
                    startActivity(intentAppel);
                } else {
                    Toast.makeText(this, "Aucune application d'appel trouvée", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Numéro de téléphone indisponible", Toast.LENGTH_SHORT).show();
            }
        });

        // 2. Bouton Localiser : y7ell Google Maps 3al position GPS mte3 l'expert
        btnLocaliser.setOnClickListener(v -> {
            String uriGeo = "geo:" + latitudeExpert + "," + longitudeExpert
                    + "?q=" + latitudeExpert + "," + longitudeExpert
                    + "(" + Uri.encode(nomExpert != null ? nomExpert : "Expert") + ")";
            Intent intentMap = new Intent(Intent.ACTION_VIEW, Uri.parse(uriGeo));
            if (intentMap.resolveActivity(getPackageManager()) != null) {
                startActivity(intentMap);
            } else {
                Toast.makeText(this, "Aucune application de carte trouvée", Toast.LENGTH_SHORT).show();
            }
        });

        // 3. Bouton Demander un devis : y7ell l'application Email b sujet w message 7adhrin
        btnDevis.setOnClickListener(v -> {
            if (emailExpert != null && !emailExpert.isEmpty()) {
                Intent intentEmail = new Intent(Intent.ACTION_SENDTO);
                intentEmail.setData(Uri.parse("mailto:"));
                intentEmail.putExtra(Intent.EXTRA_EMAIL, new String[]{emailExpert});
                intentEmail.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - Intervention " + (specialiteExpert != null ? specialiteExpert : ""));
                intentEmail.putExtra(Intent.EXTRA_TEXT, "Bonjour " + (nomExpert != null ? nomExpert : "") + ",\n\nJe souhaite obtenir un devis pour une intervention urgente en " + (specialiteExpert != null ? specialiteExpert : "") + ".\n\nCordialement,\nGhofrane Jelassi");
                if (intentEmail.resolveActivity(getPackageManager()) != null) {
                    startActivity(intentEmail);
                } else {
                    Toast.makeText(this, "Aucune application d'email trouvée", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Adresse email indisponible", Toast.LENGTH_SHORT).show();
            }
        });

        // 4. Clic 3la numéro téléphone : ycopi el num automatiquement fel presse-papiers
        tvTelephone.setOnClickListener(v -> {
            if (telephoneExpert != null && !telephoneExpert.isEmpty()) {
                ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("Téléphone Expert", telephoneExpert);
                if (clipboard != null) {
                    clipboard.setPrimaryClip(clip);
                    Toast.makeText(this, "Numéro copié : " + telephoneExpert, Toast.LENGTH_SHORT).show();
                }
            }
        });
        // 5. Clic 3la email : ycopi l'adresse email automatiquement fel presse-papiers
        tvEmail.setOnClickListener(v -> {
            if (emailExpert != null && !emailExpert.isEmpty()) {
                ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("Email Expert", emailExpert);
                if (clipboard != null) {
                    clipboard.setPrimaryClip(clip);
                    Toast.makeText(this, "Email copié : " + emailExpert, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // Houni ki el utilisateur yenzel 3la flèche Retour fel barre d'action
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}