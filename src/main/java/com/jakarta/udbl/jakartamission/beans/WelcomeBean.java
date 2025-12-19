package com.jakarta.udbl.jakartamission.beans;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@RequestScoped
@Named
public class WelcomeBean {
    private String nom;
    private String message;
    
    // Nouveaux champs pour les calculs de l'image
    private double montantUSD;
    private double resultatIDR;
    
    private double montantIDR;
    private double resultatUSD;

    // Taux de conversion
    private final double TAUX = 15500.0; // À ajuster selon le souhait du prof

    // --- Méthodes d'action ---
    
    public void convertirEnIDR() {
        this.resultatIDR = this.montantUSD * TAUX;
    }

    public void convertirEnUSD() {
        this.resultatUSD = this.montantIDR / TAUX;
    }

    public void afficher() {
        this.message = "Bienvenue en Indonésie " + this.nom;
    }

    // --- Getters et Setters ---
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public double getMontantUSD() { return montantUSD; }
    public void setMontantUSD(double montantUSD) { this.montantUSD = montantUSD; }

    public double getResultatIDR() { return resultatIDR; }

    public double getMontantIDR() { return montantIDR; }
    public void setMontantIDR(double montantIDR) { this.montantIDR = montantIDR; }

    public double getResultatUSD() { return resultatUSD; }
}