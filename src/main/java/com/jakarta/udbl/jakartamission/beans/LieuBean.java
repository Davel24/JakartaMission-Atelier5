package com.jakarta.udbl.jakartamission.beans;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named("lieuBean")
@RequestScoped
public class LieuBean {
    private String nom;
    private String description;
    private double latitude;
    private double longitude;

    // Getters et Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public String enregistrer() {
        System.out.println("Lieu enregistré : " + nom);
        return "home"; // Retourne à l'accueil après l'ajout
    }
}