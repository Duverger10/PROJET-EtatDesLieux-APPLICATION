package org.example.application.data;

import java.util.LinkedHashMap;
import java.util.Map;

public class Session {

    private static Session instance;

    private final Map<String, String> infosFormulaire = new LinkedHashMap<>();
    private final Map<String, String> commentaires = new LinkedHashMap<>(); // Ajouté

    private Session() {
        // Constructeur privé pour le Singleton
    }

    public static synchronized Session getInstance() {
        if (instance == null) {
            instance = new Session();
        }
        return instance;
    }

    // --- Gestion du Formulaire ---
    public void ajouterInfoFormulaire(String libelle, String valeur) {
        infosFormulaire.put(libelle, valeur);
    }

    public Map<String, String> getInfosFormulaire() {
        return infosFormulaire;
    }

    // --- Gestion des Commentaires d'Inspection ---
    public void ajouterCommentaire(String cle, String valeur) {
        commentaires.put(cle, valeur);
    }

    public Map<String, String> getCommentaires() {
        return commentaires;
    }

    // Optionnel : Pour vider la session lors d'un nouveau constat
    public void réinitialiser() {
        infosFormulaire.clear();
        commentaires.clear();
    }
}