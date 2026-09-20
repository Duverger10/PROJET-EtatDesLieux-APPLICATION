package org.example.application.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.application.data.Session;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FormulaireController {

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // --- 💾 MÉMOIRE DE L'INSPECTION (Garde l'état des tableaux intact) ---
    private Scene sceneInspection;

    // --- 🎛️ Conteneur Principal ---
    @FXML private ScrollPane scrollPanePrincipal;

    // --- 📋 SECTION 1 : Informations générales ---
    @FXML private DatePicker pickerDateEDL;
    @FXML private ToggleGroup typeEDLGroup;
    @FXML private RadioButton radioEntree;
    @FXML private RadioButton radioSortie;

    // --- 🏠 Ligne 1 : Type de Bien ---
    @FXML private ToggleGroup typeBienGroup;
    @FXML private RadioButton radioMaison;
    @FXML private RadioButton radioAppartement;

    // --- 🔑 Ligne 2 : Statut de l'occupant ---
    @FXML private ToggleGroup statutOccupantGroup;
    @FXML private RadioButton radioLocataire;
    @FXML private RadioButton radioProprietaire;

    @FXML private TextField txtAdresseBien;

    // --- 👤 SECTION 2 : Fiche HÉBERGEANT ---
    @FXML private TextField txtNomHebergeant;
    @FXML private DatePicker pickerNaissanceHebergeant;
    @FXML private TextField txtTelHebergeant;
    @FXML private TextField txtEmailHebergeant;

    // --- 👤 SECTION 3 : Fiche HÉBERGÉ ---
    @FXML private TextField txtNomHeberge;
    @FXML private DatePicker pickerNaissanceHeberge;
    @FXML private TextField txtTelHeberge;
    @FXML private TextField txtEmailHeberge;

    // --- 📅 SECTION 4 : Durée de la Cohabitation ---
    @FXML private DatePicker pickerDateEntreeOcc;
    @FXML private DatePicker pickerDateSortieOcc;

    /**
     * Méthode d'initialisation JavaFX : Sélectionne les options par défaut
     * ou restaure les données existantes si l'utilisateur fait marche arrière.
     */
    @FXML
    public void initialize() {
        Session session = Session.getInstance();

        // 1. Initialisation par défaut si la session est neuve
        if (session.getInfosFormulaire().isEmpty()) {
            if (radioMaison != null) radioMaison.setSelected(true);
            if (radioLocataire != null) radioLocataire.setSelected(true);
            if (radioEntree != null) radioEntree.setSelected(true);
        } else {
            // 2. Restauration des données si on revient sur cette page
            restaurerDonneesDepuisSession(session);
        }
    }

    /**
     * ACTION DU BOUTON SUIVANT : Enregistrement en session et changement d'écran sécurisé (Double Mémoire).
     */
    @FXML
    public void onBoutonSuivantClic() {
        try {
            Session session = Session.getInstance();

            // 1. Logement (Adresse)
            session.ajouterInfoFormulaire("Adresse du logement", getTxt(txtAdresseBien));

            // 2. Traitement des Boutons Radio (Type de Bien)
            String typeBien = "Non spécifié";
            if (radioMaison != null && radioMaison.isSelected()) {
                typeBien = "Maison";
            } else if (radioAppartement != null && radioAppartement.isSelected()) {
                typeBien = "Appartement";
            }

            // Statut Occupant
            String statutOccupant = "Non spécifié";
            if (radioLocataire != null && radioLocataire.isSelected()) {
                statutOccupant = "Locataire";
            } else if (radioProprietaire != null && radioProprietaire.isSelected()) {
                statutOccupant = "Propriétaire";
            }

            // Fusion propre envoyée à la session (Ex: "Maison / Locataire")
            String caracteristiques = typeBien + " / " + statutOccupant;
            session.ajouterInfoFormulaire("Caractéristiques du logement", caracteristiques);

            // 3. Type de Constat
            if (radioEntree != null && radioEntree.isSelected()) {
                session.ajouterInfoFormulaire("Type de Constat", "État des lieux d'ENTRÉE");
            } else if (radioSortie != null && radioSortie.isSelected()) {
                session.ajouterInfoFormulaire("Type de Constat", "État des lieux de SORTIE");
            } else {
                session.ajouterInfoFormulaire("Type de Constat", "Non spécifié");
            }

            // 4. Hébergeant
            session.ajouterInfoFormulaire("Hébergeant (Nom/Raison Sociale)", getTxt(txtNomHebergeant));
            session.ajouterInfoFormulaire("Hébergeant (Date Naissance)", getDateStr(pickerNaissanceHebergeant));
            session.ajouterInfoFormulaire("Hébergeant (Téléphone)", getTxt(txtTelHebergeant));
            session.ajouterInfoFormulaire("Hébergeant (Email)", getTxt(txtEmailHebergeant));

            // 5. Hébergé
            session.ajouterInfoFormulaire("Hébergé (Nom/Raison Sociale)", getTxt(txtNomHeberge));
            session.ajouterInfoFormulaire("Hébergé (Date Naissance)", getDateStr(pickerNaissanceHeberge));
            session.ajouterInfoFormulaire("Hébergé (Téléphone)", getTxt(txtTelHeberge));
            session.ajouterInfoFormulaire("Hébergé (Email)", getTxt(txtEmailHeberge));

            // 6. Dates
            session.ajouterInfoFormulaire("Date de l'état des lieux (EDL)", getDateStr(pickerDateEDL));
            session.ajouterInfoFormulaire("Date d'Entrée ", getDateStr(pickerDateEntreeOcc));
            session.ajouterInfoFormulaire("Date de Sortie ", getDateStr(pickerDateSortieOcc));

            // --- ⚡ MÉCANISME DE DOUBLE MÉMOIRE CONVERSATIONNELLE ---
            Stage stage = (Stage) scrollPanePrincipal.getScene().getWindow();

            if (sceneInspection != null) {
                // Si l'écran d'inspection a déjà été visité, on réaffiche l'instance existante intacte !
                stage.setScene(sceneInspection);
            } else {
                // Premier clic : On charge l'écran d'inspection pour la première fois
                URL fxmlLocation = getClass().getResource("/org/example/application/views/inspection.fxml");
                if (fxmlLocation == null) {
                    throw new java.io.FileNotFoundException("Le fichier 'inspection.fxml' est introuvable.");
                }

                FXMLLoader loader = new FXMLLoader(fxmlLocation);
                Parent root = loader.load();

                // Récupération du contrôleur pour lui lier notre formulaire figé
                InspectionController inspectionCtrl = loader.getController();
                inspectionCtrl.setScenePrecedente(stage.getScene());

                // Sauvegarde de cette scène d'inspection dans notre variable de classe globale
                sceneInspection = new Scene(root);
                stage.setScene(sceneInspection);
            }

            stage.setTitle("Dispositif Logement Tripartite — Grille d'Inspection");
            stage.centerOnScreen();

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur de Navigation");
            alert.setHeaderText("Impossible d'ouvrir la page d'inspection");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
            e.printStackTrace();
        }
    }

    /**
     * Injecte à nouveau les valeurs stockées dans la session au sein des composants graphiques.
     */
    private void restaurerDonneesDepuisSession(Session session) {
        // Champs textes
        if (txtAdresseBien != null) txtAdresseBien.setText(session.getInfosFormulaire().getOrDefault("Adresse du logement", ""));
        if (txtNomHebergeant != null) txtNomHebergeant.setText(session.getInfosFormulaire().getOrDefault("Hébergeant (Nom/Raison Sociale)", ""));
        if (txtTelHebergeant != null) txtTelHebergeant.setText(session.getInfosFormulaire().getOrDefault("Hébergeant (Téléphone)", ""));
        if (txtEmailHebergeant != null) txtEmailHebergeant.setText(session.getInfosFormulaire().getOrDefault("Hébergeant (Email)", ""));
        if (txtNomHeberge != null) txtNomHeberge.setText(session.getInfosFormulaire().getOrDefault("Hébergé (Nom/Raison Sociale)", ""));
        if (txtTelHeberge != null) txtTelHeberge.setText(session.getInfosFormulaire().getOrDefault("Hébergé (Téléphone)", ""));
        if (txtEmailHeberge != null) txtEmailHeberge.setText(session.getInfosFormulaire().getOrDefault("Hébergé (Email)", ""));

        // Boutons Radio : Type de constat
        String constat = session.getInfosFormulaire().getOrDefault("Type de Constat", "");
        if (radioEntree != null) radioEntree.setSelected(constat.contains("ENTRÉE"));
        if (radioSortie != null) radioSortie.setSelected(constat.contains("SORTIE"));

        // Boutons Radio : Caractéristiques du Logement (Maison / Appartement et Locataire / Propriétaire)
        String caract = session.getInfosFormulaire().getOrDefault("Caractéristiques du logement", "");
        if (radioMaison != null) radioMaison.setSelected(caract.contains("Maison"));
        if (radioAppartement != null) radioAppartement.setSelected(caract.contains("Appartement"));
        if (radioLocataire != null) radioLocataire.setSelected(caract.contains("Locataire"));
        if (radioProprietaire != null) radioProprietaire.setSelected(caract.contains("Propriétaire"));

        // Dates Pickers
        if (pickerDateEDL != null) pickerDateEDL.setValue(parseDate(session.getInfosFormulaire().get("Date de l'état des lieux (EDL)")));
        if (pickerNaissanceHebergeant != null) pickerNaissanceHebergeant.setValue(parseDate(session.getInfosFormulaire().get("Hébergeant (Date Naissance)")));
        if (pickerNaissanceHeberge != null) pickerNaissanceHeberge.setValue(parseDate(session.getInfosFormulaire().get("Hébergé (Date Naissance)")));
        if (pickerDateEntreeOcc != null) pickerDateEntreeOcc.setValue(parseDate(session.getInfosFormulaire().get("Date d'Entrée ")));
        if (pickerDateSortieOcc != null) pickerDateSortieOcc.setValue(parseDate(session.getInfosFormulaire().get("Date de Sortie ")));
    }

    private String getTxt(TextField field) {
        return (field != null && field.getText() != null) ? field.getText().trim() : "";
    }

    private String getDateStr(DatePicker picker) {
        if (picker != null && picker.getValue() != null) {
            return picker.getValue().format(formatter);
        }
        return "Non renseignée";
    }

    private LocalDate parseDate(String dateStr) {
        if (dateStr == null || dateStr.isEmpty() || dateStr.equals("Non renseignée")) {
            return null;
        }
        try {
            return LocalDate.parse(dateStr, formatter);
        } catch (Exception e) {
            return null;
        }
    }
}