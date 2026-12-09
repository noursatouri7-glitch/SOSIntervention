package com.example.sosintervention;

public class Expert {

    // Esm el expert
    private String nom;

    // E5tisas mta3 el expert
    private String specialite;

    // Soum e se3a bdinar
    private double tarifHoraire;

    // Noumrou telephone mta3 el expert
    private String telephone;

    // Adresse email mta3 el expert
    private String email;

    // Coordonnees GPS bech na3rfou win mawjoud
    private double latitude;
    private double longitude;

    // T9oul ken el expert disponible walla le
    private boolean estDisponible;

    // Identifiant mta3 el icone ta3 e5tisas
    private int iconeResId;
    public Expert(String nom, String specialite,
                  double tarifHoraire, String telephone,
                  String email, double latitude,
                  double longitude, boolean estDisponible,
                  int iconeResId) {

        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }
    // Constructeur bech na3mlou expert jdid

// Getters bech najjmou na9raw
// les informations mta3 el expert

    public String getNom() {
        return nom;
    }

    public String getSpecialite() {
        return specialite;
    }

    public double getTarifHoraire() {
        return tarifHoraire;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getEmail() {
        return email;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    // Nthabtou ken el expert disponible walla le
    public boolean isDisponible() {
        return estDisponible;
    }

    // Nraj3ou el identifiant mta3 el icone
    public int getIconeResId() {
        return iconeResId;
    }


}
