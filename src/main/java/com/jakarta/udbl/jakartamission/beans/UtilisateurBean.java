package com.jakarta.udbl.jakartamission.beans;

import com.jakarta.udbl.jakartamission.entities.Utilisateur;
import com.jakarta.udbl.jakartamission.business.UtilisateurEntrepriseBean;
import jakarta.inject.Inject; // Utilisation de @Inject pour le CDI
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.validation.constraints.*;
import java.io.Serializable;

@Named(value = "utilisateurBean")
@SessionScoped 
public class UtilisateurBean implements Serializable {

    @NotBlank(message = "Le nom d'utilisateur est obligatoire")
    @Size(min = 3, max = 50)
    private String username;

    @NotBlank(message = "L'email est obligatoire")
    @Email
    private String email;

    @NotBlank(message = "Le mot de passe est obligatoire")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{6,}$")
    private String password;

    @NotBlank(message = "Veuillez confirmer votre mot de passe")
    private String confirmPassword;

    private String description;

    @Inject // Injection de la logique entreprise
    private UtilisateurEntrepriseBean utilisateurEntrepriseBean;

    public void ajouterUtilisateur() {
        FacesContext context = FacesContext.getCurrentInstance();

        // 1. Vérification correspondance
        if (!password.equals(confirmPassword)) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Les mots de passe ne correspondent pas", null));
            return;
        }

        // 2. TP : Vérifier si l'utilisateur existe déjà
        if (utilisateurEntrepriseBean.trouverUtilisateurParEmail(email) != null) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ce nom d'utilisateur et cette adresse existent déjà.", null));
            return;
        }

        try {
            // 3. Appel de la logique entreprise (qui gère le hachage)
            utilisateurEntrepriseBean.ajouterUtilisateurEntreprise(username, email, password, description);

            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Utilisateur ajouté avec succès", null));

            // Réinitialisation
            this.username = ""; this.email = ""; this.password = ""; this.confirmPassword = ""; this.description = "";

        } catch (Exception e) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erreur lors de l'insertion en base", null));
        }
    }
    
    public String connecter() {
    FacesContext context = FacesContext.getCurrentInstance();
    
    // 1. Chercher l'utilisateur par son email
    Utilisateur u = utilisateurEntrepriseBean.trouverUtilisateurParEmail(this.email);
    
    if (u != null) {
        // 2. Vérifier si le mot de passe saisi correspond au mot de passe haché en base
        boolean match = utilisateurEntrepriseBean.verifierMotDePasse(this.password, u.getPassword());
        
        if (match) {
            // Succès : Redirection vers la page d'accueil (ou une autre page existante)
            return "home?faces-redirect=true"; 
        }
    }
    
    // 3. Échec : Message d'erreur
    context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, 
        "Email ou mot de passe incorrect.", null));
    return null;
}
    // Getters et Setters...
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}