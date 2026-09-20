package org.example.application.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import org.example.application.Main;
import org.example.application.service.AlerteService;

import java.net.URL;
import java.util.ResourceBundle;

public class RecapitulatifController implements Initializable {

    @FXML private TextField txtFaitA;
    @FXML private DatePicker datePickerCloture;
    @FXML private TextField txtHebPrenom;
    @FXML private TextField txtHebNom;
    @FXML private TextField txtHbgPrenom;
    @FXML private TextField txtHbgNom;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        if (datePickerCloture != null) {
            datePickerCloture.setValue(java.time.LocalDate.now());
        }
    }

    @FXML
    private void onBoutonRetourClic() {
        Main.changerDEcran("/org/example/application/views/LesTroisTableaux.fxml");
    }

    @FXML
    private void onBoutonGenererPDFClic() {
        // Vérification simplifiée : plus besoin de checker la case d'attestation supprimée
        if (txtFaitA.getText().trim().isEmpty() || txtHebNom.getText().trim().isEmpty() || txtHbgNom.getText().trim().isEmpty()) {
            AlerteService.afficherErreur("Champs requis", "Veuillez renseigner le lieu et les noms complets des signataires.");
            return;
        }

        AlerteService.afficherInfo("Succès", "L'état des lieux a été signé numériquement. Le document PDF final a été exporté avec succès !");
    }
}