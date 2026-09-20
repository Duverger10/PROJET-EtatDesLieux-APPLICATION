package org.example.application.service;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class AlerteService {

    // Pour une erreur (Titre + Message)
    public static void afficherErreur(String titre, String message) {
        afficher(AlertType.ERROR, titre, message);
    }

    // Pour une info (Titre + Message)
    public static void afficherInfo(String titre, String message) {
        afficher(AlertType.INFORMATION, titre, message);
    }

    // Pour une alerte avec en-tête personnalisée (3 arguments)
    public static void afficherAvertissement(String titre, String entete, String message) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle(titre);
        alert.setHeaderText(entete);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private static void afficher(AlertType type, String titre, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(titre);
        alert.setHeaderText(null); // Plus propre sans en-tête répétitif
        alert.setContentText(message);
        alert.showAndWait();
    }
}