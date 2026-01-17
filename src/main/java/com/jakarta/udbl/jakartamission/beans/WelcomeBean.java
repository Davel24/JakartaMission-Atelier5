package com.jakarta.udbl.jakartamission.beans;

import com.jakarta.udbl.jakartamission.entities.Utilisateur;
import com.jakarta.udbl.jakartamission.business.UtilisateurEntrepriseBean;
import com.jakarta.udbl.jakartamission.business.SessionManager;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;
import org.mindrot.jbcrypt.BCrypt;

@Named(value = "welcomeBean")
@SessionScoped
public class WelcomeBean implements Serializable {

    private String email;
    private String password;
    private String confirmePassword; // Pour la validation
    private String nouveauPassword;  // Pour la modification
    private Utilisateur utilisateurConnecte;

    @Inject
    private UtilisateurEntrepriseBean utilisateurEntrepriseBean;
    
    @Inject
    private SessionManager sessionManager;

    public String sAuthentifier() {
        Utilisateur user = utilisateurEntrepriseBean.authentifier(email, password);
        if (user != null) {
            this.utilisateurConnecte = user;
            sessionManager.createSession("user", user.getEmail());
            return "home?faces-redirect=true";
        } else {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Identifiants incorrects", null));
            return null;
        }
    }

    public String modifierProfil() {
        // 1. Vérification si les champs sont vides
        if (nouveauPassword == null || nouveauPassword.isEmpty() || confirmePassword == null || confirmePassword.isEmpty()) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Veuillez remplir tous les champs de mot de passe", null));
            return null;
        }

        // 2. Vérification de la correspondance
        if (!nouveauPassword.equals(confirmePassword)) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Les mots de passe ne correspondent pas", null));
            return null;
        }

        // 3. Succès : Hachage et mise à jour
        String hash = BCrypt.hashpw(nouveauPassword, BCrypt.gensalt());
        utilisateurConnecte.setPassword(hash);
        utilisateurEntrepriseBean.modifierUtilisateur(utilisateurConnecte);
        
        FacesContext.getCurrentInstance().addMessage(null, 
            new FacesMessage(FacesMessage.SEVERITY_INFO, "Mot de passe mis à jour avec succès !", null));
        
        // Nettoyage des champs
        this.nouveauPassword = "";
        this.confirmePassword = "";
        return null;
    }

    public String deconnecter() {
        sessionManager.invalidateSession();
        return "/index?faces-redirect=true";
    }

    // Getters et Setters complets
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getConfirmePassword() { return confirmePassword; }
    public void setConfirmePassword(String confirmePassword) { this.confirmePassword = confirmePassword; }
    public String getNouveauPassword() { return nouveauPassword; }
    public void setNouveauPassword(String nouveauPassword) { this.nouveauPassword = nouveauPassword; }
    public Utilisateur getUtilisateurConnecte() { return utilisateurConnecte; }
    public void setUtilisateurConnecte(Utilisateur u) { this.utilisateurConnecte = u; }
}