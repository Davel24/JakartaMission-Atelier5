package com.jakarta.udbl.jakartamission.beans;

import com.jakarta.udbl.jakartamission.entities.Lieu;
import com.jakarta.udbl.jakartamission.business.LieuEntrepriseBean;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("lieuBean")
@SessionScoped
public class LieuBean implements Serializable {

    private String nom;
    private String description;
    private double longitude;
    private double latitude;
    private Lieu lieuSelectionne = new Lieu();

    @Inject
    private LieuEntrepriseBean lieuEntrepriseBean;

    public List<Lieu> getLieux() {
        return lieuEntrepriseBean.listerTousLesLieux();
    }

    public void enregistrer() {
        if (this.lieuSelectionne.getId() == 0) {
            // Création
            lieuEntrepriseBean.ajouterLieuEntreprise(nom, description, latitude, longitude);
        } else {
            // Modification
            lieuSelectionne.setNom(nom);
            lieuSelectionne.setDescription(description);
            lieuSelectionne.setLatitude(latitude);
            lieuSelectionne.setLongitude(longitude);
            lieuEntrepriseBean.modifierLieu(lieuSelectionne);
        }
        reinitialiser();
    }

    public void preparerModification(Lieu l) {
        this.lieuSelectionne = l;
        this.nom = l.getNom();
        this.description = l.getDescription();
        this.latitude = l.getLatitude();
        this.longitude = l.getLongitude();
    }

    public void supprimer(int id) {
        lieuEntrepriseBean.supprimerLieu(id);
    }

    public void reinitialiser() {
        this.nom = "";
        this.description = "";
        this.latitude = 0;
        this.longitude = 0;
        this.lieuSelectionne = new Lieu();
    }

    // Getters et Setters nécessaires pour le formulaire
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public Lieu getLieuSelectionne() { return lieuSelectionne; }
}