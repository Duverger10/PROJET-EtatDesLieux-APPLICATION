package org.example.application.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.example.application.data.RowData;
import org.example.application.data.Session;
import org.example.application.service.PdfService;

import java.io.File;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class InspectionController implements Initializable {

    // --- 💾 MEMOIRE DE NAVIGATION ---
    private Scene scenePrecedente;

    // --- 🖼️ LOGO INTERFACE ---
    @FXML private ImageView imgLogoCIJ;

    // --- ⏳ OVERLAY DE CHARGEMENT INTÉGRÉ ---
    @FXML private VBox overlayChargement;

    // --- 📊 TABLEAUX D'INSPECTION ---
    @FXML private TableView<RowData> tableAcces;
    @FXML private TableView<RowData> tableSalonCuisine;
    @FXML private TableView<RowData> tableSanitaires;
    @FXML private TableView<RowData> tableChambre;

    // --- 🏗️ ÉTATS DE STRUCTURE SECTION 2 (ESPACES COMMUNS) ---
    @FXML private TextField txtSolSec2;
    @FXML private TextField txtMenuiserieSec2;
    @FXML private TextField txtMurSec2;
    @FXML private TextField txtPlafondSec2;
    @FXML private TextField txtChauffageSec2;

    // --- 🏗️ ÉTATS DE STRUCTURE SECTION 3 (SANITAIRES) ---
    @FXML private TextField txtSolSec3;
    @FXML private TextField txtMenuiserieSec3;
    @FXML private TextField txtMurSec3;
    @FXML private TextField txtPlafondSec3;
    @FXML private TextField txtChauffageSec3;

    // --- 🏗️ ÉTATS DE STRUCTURE SECTION 4 (CHAMBRE PRIVÉE) ---
    @FXML private TextField txtSolSec4;
    @FXML private TextField txtMenuiserieSec4;
    @FXML private TextField txtMurSec4;
    @FXML private TextField txtPlafondSec4;
    @FXML private TextField txtChauffageSec4;

    // --- ✍️ REMARQUES ET COMMENTAIRES GÉNÉRAUX ---
    @FXML private TextArea txtCommentaireSec2;
    @FXML private TextArea txtCommentaireSec3;
    @FXML private TextArea txtRemarquesStructures;

    // --- 📝 CLÔTURE & SIGNATURES ---
    @FXML private TextField txtFaitA;
    @FXML private DatePicker datePickerCloture;
    @FXML private TextField txtHebNom;
    @FXML private TextField txtHebPrenom;
    @FXML private TextField txtHbgNom;
    @FXML private TextField txtHbgPrenom;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        initLogo();
        initTables();
    }

    public void setScenePrecedente(Scene scene) {
        this.scenePrecedente = scene;
    }

    private void initLogo() {
        try {
            URL url = getClass().getResource("/images/logo-cij.png");
            if (url != null && imgLogoCIJ != null) {
                imgLogoCIJ.setImage(new Image(url.toExternalForm()));
            }
        } catch (Exception e) {
            System.err.println("Note : Impossible de charger le logo dans l'interface : " + e.getMessage());
        }
    }

    private void initTables() {
        // 1. On configure d'abord le tableau d'accès avec la méthode standard
        configurerEtRemplirTableau(tableAcces, genererDonneesAcces());

        // ─── INTERVENTION CHIRURGICALE PROPRE : SECTION 1 AVEC DATEPICKER ───

        // Format pour convertir la date du calendrier en texte pour RowData
        DateTimeFormatter extraFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // On récupère proprement la colonne "Observations" par son libellé pour la replacer à la fin
        TableColumn<RowData, ?> colObs = tableAcces.getColumns().stream()
                .filter(c -> "Observations".equalsIgnoreCase(c.getText()))
                .findFirst()
                .map(c -> {
                    tableAcces.getColumns().remove(c);
                    return c;
                }).orElse(null);

        // Création de la colonne DATE DE REMISE (avec DatePicker)
        TableColumn<RowData, String> colRemise = new TableColumn<>("DATE DE REMISE");
        colRemise.setPrefWidth(140);
        colRemise.setCellFactory(param -> new TableCell<>() {
            private final DatePicker datePicker = new DatePicker();
            {
                datePicker.setPromptText("Sélectionner...");
                datePicker.setPrefWidth(130);

                // Écouteur en temps réel : met à jour l'objet RowData à chaque clic calendrier
                datePicker.valueProperty().addListener((obs, oldDate, newDate) -> {
                    RowData row = getTableRow() != null ? getTableRow().getItem() : null;
                    if (row != null) {
                        if (newDate != null) {
                            row.setDateRemise(newDate.format(extraFormatter));
                        } else {
                            row.setDateRemise("");
                        }
                    }
                });
            }
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                RowData row = getTableRow() != null ? getTableRow().getItem() : null;
                if (empty || row == null) {
                    setGraphic(null);
                } else {
                    // Restauration de la valeur textuelle vers le calendrier lors du scroll
                    String txtDate = row.getDateRemise();
                    if (txtDate != null && !txtDate.isEmpty()) {
                        try {
                            datePicker.setValue(LocalDate.parse(txtDate, extraFormatter));
                        } catch (Exception e) {
                            datePicker.setValue(null);
                        }
                    } else {
                        datePicker.setValue(null);
                    }
                    setGraphic(datePicker);
                }
            }
        });

        // Création de la colonne DATE DE RESTITUTION (avec DatePicker)
        TableColumn<RowData, String> colRestitution = new TableColumn<>("DATE DE RESTITUTION");
        colRestitution.setPrefWidth(140);
        colRestitution.setCellFactory(param -> new TableCell<>() {
            private final DatePicker datePicker = new DatePicker();
            {
                datePicker.setPromptText("Sélectionner...");
                datePicker.setPrefWidth(130);

                // Écouteur en temps réel : met à jour l'objet RowData à chaque clic calendrier
                datePicker.valueProperty().addListener((obs, oldDate, newDate) -> {
                    RowData row = getTableRow() != null ? getTableRow().getItem() : null;
                    if (row != null) {
                        if (newDate != null) {
                            row.setDateRestitution(newDate.format(extraFormatter));
                        } else {
                            row.setDateRestitution("");
                        }
                    }
                });
            }
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                RowData row = getTableRow() != null ? getTableRow().getItem() : null;
                if (empty || row == null) {
                    setGraphic(null);
                } else {
                    // Restauration de la valeur textuelle vers le calendrier lors du scroll
                    String txtDate = row.getDateRestitution();
                    if (txtDate != null && !txtDate.isEmpty()) {
                        try {
                            datePicker.setValue(LocalDate.parse(txtDate, extraFormatter));
                        } catch (Exception e) {
                            datePicker.setValue(null);
                        }
                    } else {
                        datePicker.setValue(null);
                    }
                    setGraphic(datePicker);
                }
            }
        });

        // On réinsère dans l'ordre parfait : Remise, Restitution, puis Observations tout à la fin
        tableAcces.getColumns().add(colRemise);
        tableAcces.getColumns().add(colRestitution);
        if (colObs != null) {
            tableAcces.getColumns().add(colObs);
        }
        // ────────────────────────────────────────────────────────

        // 2. Les autres sections conservent strictement la configuration à 4 colonnes d'origine
        configurerEtRemplirTableau(tableSalonCuisine, genererDonneesSalonCuisine());
        configurerEtRemplirTableau(tableSanitaires, genererDonneesSanitaires());
        configurerEtRemplirTableau(tableChambre, genererDonneesChambre());
    }

    private void configurerEtRemplirTableau(TableView<RowData> table, ObservableList<RowData> data) {
        table.getColumns().clear();

        // 1. Colonne Élément
        TableColumn<RowData, String> colElement = new TableColumn<>("Élément inspecté");
        colElement.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getElement()));
        colElement.setPrefWidth(180);

        // 2. Colonne Quantité
        TableColumn<RowData, Integer> colQuantite = new TableColumn<>("Qté");
        colQuantite.setPrefWidth(70);
        colQuantite.setCellFactory(param -> new TableCell<>() {
            private final Spinner<Integer> spinner = new Spinner<>(0, 50, 1);
            {
                spinner.setEditable(true);
                spinner.setPrefWidth(60);
                spinner.valueProperty().addListener((obs, oldVal, newVal) -> {
                    if (getTableRow() != null && getTableRow().getItem() != null) {
                        getTableRow().getItem().setQuantite(newVal);
                    }
                });
            }
            @Override
            protected void updateItem(Integer item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || getTableRow() == null || getTableRow().getItem() == null) {
                    setGraphic(null);
                } else {
                    spinner.getValueFactory().setValue(getTableRow().getItem().getQuantite());
                    setGraphic(spinner);
                }
            }
        });

        // 3. Colonne État
        TableColumn<RowData, String> colEtat = new TableColumn<>("État du composant");
        colEtat.setPrefWidth(320);
        colEtat.setCellFactory(param -> new TableCell<>() {
            private final RadioButton rbTresBon = new RadioButton("Très bon");
            private final RadioButton rbBon = new RadioButton("Bon");
            private final RadioButton rbMoyen = new RadioButton("Moyen");
            private final RadioButton rbMauvais = new RadioButton("Mauvais");
            private final ToggleGroup group = new ToggleGroup();
            private final HBox layout = new HBox(8, rbTresBon, rbBon, rbMoyen, rbMauvais);
            {
                rbTresBon.setToggleGroup(group);
                rbBon.setToggleGroup(group);
                rbMoyen.setToggleGroup(group);
                rbMauvais.setToggleGroup(group);
                group.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
                    if (getTableRow() != null && getTableRow().getItem() != null && newToggle != null) {
                        getTableRow().getItem().setEtat(((RadioButton) newToggle).getText());
                    }
                });
            }
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || getTableRow() == null || getTableRow().getItem() == null) {
                    setGraphic(null);
                } else {
                    String currentEtat = getTableRow().getItem().getEtat();
                    rbTresBon.setSelected("Très bon".equals(currentEtat));
                    rbBon.setSelected("Bon".equals(currentEtat));
                    rbMoyen.setSelected("Moyen".equals(currentEtat));
                    rbMauvais.setSelected("Mauvais".equals(currentEtat));
                    setGraphic(layout);
                }
            }
        });

        // 4. Colonne Observations
        TableColumn<RowData, String> colObs = new TableColumn<>("Observations");
        colObs.setPrefWidth(200);
        colObs.setCellFactory(param -> new TableCell<>() {
            private final TextField textField = new TextField();
            {
                textField.setPromptText("Saisir une remarque...");
                textField.textProperty().addListener((obs, oldText, newText) -> {
                    if (getTableRow() != null && getTableRow().getItem() != null) {
                        getTableRow().getItem().setObservations(newText);
                    }
                });
            }
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || getTableRow() == null || getTableRow().getItem() == null) {
                    setGraphic(null);
                } else {
                    textField.setText(getTableRow().getItem().getObservations());
                    setGraphic(textField);
                }
            }
        });

        table.getColumns().addAll(colElement, colQuantite, colEtat, colObs);
        table.setItems(data);
    }

    @FXML
    public void retourFormulaire() {
        try {
            updateSession();
            if (scenePrecedente != null) {
                Stage stage = (Stage) tableAcces.getScene().getWindow();
                stage.setScene(scenePrecedente);
                stage.setTitle("Dispositif Logement Tripartite — Saisie des Informations");
                stage.centerOnScreen();
            } else {
                throw new IllegalStateException("Impossible de reculer : l'instance de la page précédente n'a pas été transmise.");
            }
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur de Navigation");
            alert.setHeaderText("Impossible de revenir en arrière");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
            e.printStackTrace();
        }
    }

    @FXML
    public void signerEtExporter() {
        FileChooser fc = new FileChooser();
        fc.setTitle("Enregistrer le Constat d'État des Lieux Officiel");
        fc.setInitialFileName("Constat_Officiel_InfoJeunesse.pdf");
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Document PDF (*.pdf)", "*.pdf"));

        Stage stage = (Stage) tableAcces.getScene().getWindow();
        File destination = fc.showSaveDialog(stage);

        if (destination != null) {
            try {
                updateSession();

                if (overlayChargement != null) {
                    overlayChargement.setVisible(true);
                }

                ObservableList<RowData> itemsAcces = FXCollections.observableArrayList(tableAcces.getItems());
                ObservableList<RowData> itemsSalon = FXCollections.observableArrayList(tableSalonCuisine.getItems());
                ObservableList<RowData> itemsSanitaires = FXCollections.observableArrayList(tableSanitaires.getItems());
                ObservableList<RowData> itemsChambre = FXCollections.observableArrayList(tableChambre.getItems());

                Task<Void> pdfTask = new Task<>() {
                    @Override
                    protected Void call() throws Exception {
                        PdfService.genererConstatFinal(
                                destination,
                                Session.getInstance(),
                                itemsAcces,
                                itemsSalon,
                                itemsSanitaires,
                                itemsChambre
                        );
                        return null;
                    }
                };

                pdfTask.setOnSucceeded(event -> {
                    Platform.runLater(() -> {
                        if (overlayChargement != null) overlayChargement.setVisible(false);

                        Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                        successAlert.setTitle("Export Réussi");
                        successAlert.setHeaderText("Rapport d'État des Lieux Tripartite Généré !");
                        successAlert.setContentText("Le fichier PDF officiel a été créé avec succès.");
                        successAlert.initOwner(stage);
                        successAlert.showAndWait();
                    });
                });

                pdfTask.setOnFailed(event -> {
                    Platform.runLater(() -> {
                        if (overlayChargement != null) overlayChargement.setVisible(false);

                        Throwable exception = pdfTask.getException();
                        Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                        errorAlert.setTitle("Échec de génération");
                        errorAlert.setHeaderText("Une erreur est survenue lors de l'écriture du PDF");
                        errorAlert.setContentText(exception != null ? exception.getMessage() : "Erreur fatale inconnue.");
                        errorAlert.initOwner(stage);
                        errorAlert.showAndWait();

                        if (exception != null) exception.printStackTrace();
                    });
                });

                Thread backgroundThread = new Thread(pdfTask);
                backgroundThread.setDaemon(true);
                backgroundThread.start();

            } catch (Exception e) {
                if (overlayChargement != null) overlayChargement.setVisible(false);
                Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                errorAlert.setTitle("Erreur Globale");
                errorAlert.setContentText("Impossible d'initialiser le processus d'export : " + e.getMessage());
                errorAlert.initOwner(stage);
                errorAlert.showAndWait();
                e.printStackTrace();
            }
        }
    }

    private void updateSession() {
        Session s = Session.getInstance();

        if (txtFaitA != null) s.ajouterInfoFormulaire("Fait à", txtFaitA.getText().trim());

        String dateFormatee = "Non renseignée";
        if (datePickerCloture != null && datePickerCloture.getValue() != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            dateFormatee = datePickerCloture.getValue().format(formatter);
        }
        s.ajouterInfoFormulaire("Date de Signature", dateFormatee);

        String hebPrenom = (txtHebPrenom != null && txtHebPrenom.getText() != null) ? txtHebPrenom.getText().trim() : "";
        String hebNom = (txtHebNom != null && txtHebNom.getText() != null) ? txtHebNom.getText().trim() : "";
        s.ajouterInfoFormulaire("Hébergeant (Nom/Raison Sociale)", (hebPrenom + " " + hebNom).trim());

        String hbgPrenom = (txtHbgPrenom != null && txtHbgPrenom.getText() != null) ? txtHbgPrenom.getText().trim() : "";
        String hbgNom = (txtHbgNom != null && txtHbgNom.getText() != null) ? txtHbgNom.getText().trim() : "";
        s.ajouterInfoFormulaire("Hébergé (Nom/Raison Sociale)", (hbgPrenom + " " + hbgNom).trim());

        s.ajouterInfoFormulaire("Dispositif Suivi Organisme", "Centre Information Jeunesse - Aisne");
        s.ajouterInfoFormulaire("Dispositif Suivi Programme", "Accompagnement logement intergenerationnel");

        if (txtSolSec2 != null) s.ajouterCommentaire("Espaces Communs - État du sol", txtSolSec2.getText());
        if (txtMenuiserieSec2 != null) s.ajouterCommentaire("Espaces Communs - État de la menuiserie", txtMenuiserieSec2.getText());
        if (txtMurSec2 != null) s.ajouterCommentaire("Espaces Communs - État du mur", txtMurSec2.getText());
        if (txtPlafondSec2 != null) s.ajouterCommentaire("Espaces Communs - État du plafond", txtPlafondSec2.getText());
        if (txtChauffageSec2 != null) s.ajouterCommentaire("Espaces Communs - État du chauffage", txtChauffageSec2.getText());

        if (txtSolSec3 != null) s.ajouterCommentaire("Sanitaires - État du sol", txtSolSec3.getText());
        if (txtMenuiserieSec3 != null) s.ajouterCommentaire("Sanitaires - État de la menuiserie", txtMenuiserieSec3.getText());
        if (txtMurSec3 != null) s.ajouterCommentaire("Sanitaires - État du mur", txtMurSec3.getText());
        if (txtPlafondSec3 != null) s.ajouterCommentaire("Sanitaires - État du plafond", txtPlafondSec3.getText());
        if (txtChauffageSec3 != null) s.ajouterCommentaire("Sanitaires - État du chauffage", txtChauffageSec3.getText());

        if (txtSolSec4 != null) s.ajouterCommentaire("Chambre Privée - État du sol", txtSolSec4.getText());
        if (txtMenuiserieSec4 != null) s.ajouterCommentaire("Chambre Privée - État de la menuiserie", txtMenuiserieSec4.getText());
        if (txtMurSec4 != null) s.ajouterCommentaire("Chambre Privée - État du mur", txtMurSec4.getText());
        if (txtPlafondSec4 != null) s.ajouterCommentaire("Chambre Privée - État du plafond", txtPlafondSec4.getText());
        if (txtChauffageSec4 != null) s.ajouterCommentaire("Chambre Privée - État du chauffage", txtChauffageSec4.getText());

        if (txtCommentaireSec2 != null) {
            s.ajouterCommentaire("Espaces Communs", txtCommentaireSec2.getText());
            s.ajouterCommentaire("Observations Espaces Communs", txtCommentaireSec2.getText());
        }
        if (txtCommentaireSec3 != null) {
            s.ajouterCommentaire("Sanitaires", txtCommentaireSec3.getText());
            s.ajouterCommentaire("Observations Sanitaires", txtCommentaireSec3.getText());
        }
        if (txtRemarquesStructures != null) {
            s.ajouterCommentaire("Chambre Privée", txtRemarquesStructures.getText());
            s.ajouterCommentaire("Observations Chambre", txtRemarquesStructures.getText());
        }
    }

    private ObservableList<RowData> genererDonneesAcces() {
        return FXCollections.observableArrayList(
                new RowData("Clé de la porte principale"), new RowData("Clé de la chambre privée"),
                new RowData("Clé de la boite aux lettres (si accès)"), new RowData("Badges / Digicode (si applicable)")
        );
    }

    private ObservableList<RowData> genererDonneesSalonCuisine() {
        return FXCollections.observableArrayList(
                new RowData("Canapé"), new RowData("Détecteur de fumée"), new RowData("Fauteuil"),
                new RowData("Table basse"), new RowData("Meuble TV"), new RowData("Télévision"),
                new RowData("Télécommande"), new RowData("Lampe / applique"), new RowData("Table à manger"),
                new RowData("Chaises"), new RowData("Nappes / sets de table"), new RowData("Vaisselier / rangement"),
                new RowData("Réfrigérateur"), new RowData("Congélateur"), new RowData("Plaques de cuisson"),
                new RowData("Four"), new RowData("Micro-ondes"), new RowData("Lave-vaisselle"),
                new RowData("Hotte aspirante"), new RowData("Autres..."), new RowData("Assiettes"),
                new RowData("Verres"), new RowData("Couverts"), new RowData("Tasses / bols"),
                new RowData("Casseroles / poêles"), new RowData("Louche / spatule / cuillère..."),
                new RowData("Planche à découper"), new RowData("Passoire"), new RowData("Saladier / plats"),
                new RowData("Poubelle"), new RowData("Balayette + pelle")
        );
    }

    private ObservableList<RowData> genererDonneesSanitaires() {
        return FXCollections.observableArrayList(
                new RowData("Lavabo"), new RowData("Robinet du lavabo"), new RowData("Douche / baignoire"),
                new RowData("Robinet de douche"), new RowData("WC"), new RowData("Armoires / placards"),
                new RowData("Étagères"), new RowData("Patères / accroches"), new RowData("Porte serviettes"),
                new RowData("Tapis de bain"), new RowData("Brosse WC"), new RowData("Poubelle de salle de bain"),
                new RowData("Miroir"), new RowData("Gobelet / porte brosse à dents"), new RowData("Lave-linge"),
                new RowData("Serviettes de toilette"), new RowData("Rideau de douche")
        );
    }

    private ObservableList<RowData> genererDonneesChambre() {
        return FXCollections.observableArrayList(
                new RowData("Lit (structure)"), new RowData("Matelas"), new RowData("Oreiller(s)"),
                new RowData("Couette / couverture"), new RowData("Linge de lit"), new RowData("Bureau"),
                new RowData("Chaise de bureau"), new RowData("Table de chevet"), new RowData("Armoire..."),
                new RowData("Commode"), new RowData("Luminaire sur pied"), new RowData("Plafonnier"),
                new RowData("Miroir"), new RowData("Rideaux..."), new RowData("Tapis"),
                new RowData("Multiprise / rallonge"), new RowData("Poubelle de chambre"),
                new RowData("Objets décoratifs")
        );
    }
}