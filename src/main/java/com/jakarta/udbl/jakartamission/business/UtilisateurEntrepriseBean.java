package com.jakarta.udbl.jakartamission.business;

import com.jakarta.udbl.jakartamission.entities.Utilisateur;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import org.mindrot.jbcrypt.BCrypt;

@Stateless
public class UtilisateurEntrepriseBean {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void ajouterUtilisateurEntreprise(String username, String email, String password, String description) {
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        Utilisateur utilisateur = new Utilisateur(username, email, hashedPassword, description);
        em.persist(utilisateur);
    }

    public List<Utilisateur> listerTousLesUtilisateurs() {
        return em.createQuery("SELECT u FROM Utilisateur u", Utilisateur.class).getResultList();
    }

    public Utilisateur trouverUtilisateurParEmail(String email) {
        try {
            return em.createQuery("SELECT u FROM Utilisateur u WHERE TRIM(u.email) = :email", Utilisateur.class)
                     .setParameter("email", email.trim()) 
                     .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } catch (Exception e) {
            System.out.println("Erreur recherche : " + e.getMessage());
            return null;
        }
    }

    public boolean verifierMotDePasse(String password, String hashedPassword) {
        return BCrypt.checkpw(password, hashedPassword);
    }
    
    public Utilisateur authentifier(String email, String password) {
        System.out.println("Tentative de connexion pour : " + email);
        Utilisateur user = trouverUtilisateurParEmail(email);
        
        if (user == null) {
            System.out.println("ÉCHEC : Utilisateur non trouvé en base.");
            return null;
        }
        
        boolean match = verifierMotDePasse(password, user.getPassword());
        System.out.println("Résultat BCrypt : " + match);
        
        if (match) return user;
        return null;
    }

    public void modifierUtilisateur(Utilisateur u) {
        try {
            em.merge(u);
            System.out.println("SUCCÈS : Utilisateur mis à jour en base.");
        } catch (Exception e) {
            System.out.println("ERREUR lors de la mise à jour : " + e.getMessage());
        }
    }
}