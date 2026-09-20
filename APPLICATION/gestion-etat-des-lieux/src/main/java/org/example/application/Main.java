package org.example.application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class Main extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        primaryStage.setTitle("IMMO-PRO - Constat d'État des Lieux");

        // 🚀 Au lancement de l'application, on affiche le formulaire initial
        changerDEcran("/org/example/application/views/formulaire.fxml");

        primaryStage.show();
    }

    /**
     * Méthode universelle pour changer d'écran dans l'application.
     * Aligne dynamiquement la taille de la fenêtre selon la complexité de la page affichée.
     *
     * @param fxmlPath Chemin de la ressource FXML à charger
     */
    public static void changerDEcran(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource(fxmlPath));
            Parent root = loader.load();

            // Gestion de la scène racine
            if (primaryStage.getScene() == null) {
                Scene scene = new Scene(root);
                primaryStage.setScene(scene);
            } else {
                primaryStage.getScene().setRoot(root);
            }

            // 🖥️ GESTION DYNAMIQUE DE LA TAILLE DE L'ÉCRAN
            if (fxmlPath.contains("inspection") || fxmlPath.contains("gridsComplementaires")) {
                // Pour les grilles d'inspections denses (les tiennes ou le Scan Mathieu), on passe en plein écran maximisé
                primaryStage.setMaximized(true);
            } else {
                // Pour le formulaire d'accueil et la page de récapitulatif, on repasse en taille standard centrée
                primaryStage.setMaximized(false);
                primaryStage.sizeToScene();
                primaryStage.centerOnScreen();
            }

        } catch (Exception e) {
            // Affichage d'une boîte de dialogue descriptive en cas de problème de liaison FXML / ID Controleur
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur de Navigation");
            alert.setHeaderText("La transition vers l'écran demandé a été bloquée.");

            String messageErreur = (e.getCause() != null) ? e.getCause().getMessage() : e.getMessage();
            alert.setContentText("Détail de l'anomalie technique :\n" + messageErreur);
            alert.showAndWait();

            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}