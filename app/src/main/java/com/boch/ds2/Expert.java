package com.boch.ds2;

// classe Expert bech n5aznou feha ma3loumet kol intervenant
public class Expert {

    // esm l expert
    private String nom;

    // spécialité mta3 l expert (plombier, serrurier...)
    private String specialite;

    // tarif mta3ou bel sa3a
    private double tarifHoraire;

    // numéro téléphone
    private String telephone;

    // email mta3 l expert
    private String email;

    // latitude mta3 blaset l expert
    private double latitude;

    // longitude mta3 blaset l expert
    private double longitude;

    // true ken disponible / false ken moch disponible
    private boolean estDisponible;

    // image wala icone mta3 spécialité
    private int iconeResId;

    // constructeur bech na3mrou ma3loumet l expert wa9t nsan3ou objet
    public Expert(String nom,
                  String specialite,
                  double tarifHoraire,
                  String telephone,
                  String email,
                  double latitude,
                  double longitude,
                  boolean estDisponible,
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

    // traja3  esm l expert
    public String getNom() {
        return nom;
    }

    // traja3 spécialité
    public String getSpecialite() {
        return specialite;
    }

    // traja3 tarif horaire
    public double getTarifHoraire() {
        return tarifHoraire;
    }

    //  traja3  téléphone
    public String getTelephone() {
        return telephone;
    }

    //  traja3  email
    public String getEmail() {
        return email;
    }

    //  traja3 latitude
    public double getLatitude() {
        return latitude;
    }

    //  longitude
    public double getLongitude() {
        return longitude;
    }

    //  disponibilité
    public boolean isEstDisponible() {
        return estDisponible;
    }

    //  image mta3 spécialité
    public int getIconeResId() {
        return iconeResId;
    }
}