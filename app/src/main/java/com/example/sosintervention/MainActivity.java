package com.example.sosintervention;
import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
public class MainActivity extends AppCompatActivity {
    // CheckBox bech nfiltriw les experts disponibles
    private CheckBox checkDisponible;

    // Lista bech naffichiw les experts
    private ListView listeViewExperts;

    // Liste feha les 12 experts
    private ArrayList<Expert> listeExperts;

    // Liste ta3 les experts ba3d l filtre
    private ArrayList<Expert> listeAffichee;

    // Adapter bech norbtou les experts bel ListView
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // Nrecuperiw el CheckBox mel interface
        checkDisponible = findViewById(R.id.idcheckdisponible);
        // Nrecuperiw el ListView mel interface
        listeViewExperts = findViewById(R.id.idlisteexperts);
        // N7adhrou liste feha les 12 experts
        listeExperts = ExpertData.getExperts();
        // Na3mlou copie mel liste originale bech nesta3mlouha fel filtre
        listeAffichee = new ArrayList<>(listeExperts);
        // N7adhrou adapter mta3 les experts
        adapter = new ExpertAdapter(this, listeAffichee);
        // Norbtou el adapter bel ListView
        listeViewExperts.setAdapter(adapter);
        // nchoufou ken el utilisateur coche wala decoche el CheckBox
        checkDisponible.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // Na3mlou liste jdida bech n7ottou feha les experts filtres
            ArrayList<Expert> listeFiltree = new ArrayList<>();

            // Ndourou 3al les experts lkol
            for (Expert expert : listeExperts) {
                if (!isChecked || expert.isDisponible()) {
                    listeFiltree.add(expert);
                }
            }

            // N7addthou el affichage bla ma na3mlou adapter jdid
            adapter.updateExperts(listeFiltree);


        });
        // Nchoufou 3la anehi expert cliqua el utilisateur
        listeViewExperts.setOnItemClickListener((parent, view, position, id) -> {
            // Njibou el expert elli cliqua 3lih el utilisateur
            Expert expert = listeAffichee.get(position);

             // N7adhrou Intent explicite bech n7ellou DetailActivity
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            // Nba3thou les informations mta3 el expert
            intent.putExtra(DetailActivity.GJ_EXPERT_NOM, expert.getNom());
            intent.putExtra(DetailActivity.GJ_EXPERT_SPECIALITE, expert.getSpecialite());
            intent.putExtra(DetailActivity.GJ_EXPERT_TARIF, expert.getTarifHoraire());
            intent.putExtra(DetailActivity.GJ_EXPERT_TELEPHONE, expert.getTelephone());
            intent.putExtra(DetailActivity.GJ_EXPERT_EMAIL, expert.getEmail());
            // Nba3thou les coordonnees GPS
            intent.putExtra(DetailActivity.GJ_EXPERT_LATITUDE, expert.getLatitude());
            intent.putExtra(DetailActivity.GJ_EXPERT_LONGITUDE, expert.getLongitude());
            // Nba3thou disponibilite w icone
            intent.putExtra(DetailActivity.GJ_EXPERT_DISPONIBLE, expert.isDisponible());
            intent.putExtra(DetailActivity.GJ_EXPERT_ICONE, expert.getIconeResId());
            // Nba3thou rang el expert w nombre total affiche
            intent.putExtra(DetailActivity.GJ_EXPERT_POSITION, position + 1);
            intent.putExtra(DetailActivity.GJ_EXPERT_TOTAL, listeAffichee.size());
            // N7ellou la fiche detail
            startActivity(intent);
        });

    }
}