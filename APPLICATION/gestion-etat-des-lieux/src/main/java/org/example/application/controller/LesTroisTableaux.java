package org.example.application.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import org.example.application.Main;
import org.example.application.data.ElementInspection;

import java.net.URL;
import java.util.ResourceBundle;

public class LesTroisTableaux implements Initializable {

    @FXML private TableView<ElementInspection> tablePage6;
    @FXML private TableView<ElementInspection> tablePage10;
    @FXML private TableView<ElementInspection> tablePage13;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        configurerColonnesInventaire(tablePage6, genererDonneesPage6());
        configurerColonnesInventaire(tablePage10, genererDonneesPage10());
        configurerColonnesInventaire(tablePage13, genererDonneesPage13());
    }

    private void configurerColonnesInventaire(TableView<ElementInspection> table, ObservableList<ElementInspection> data) {
        table.getColumns().clear();

        TableColumn<ElementInspection, String> colCat = new TableColumn<>("Catégorie");
        colCat.setCellValueFactory(c -> c.getValue().categorieProperty());
        colCat.setPrefWidth(150);

        TableColumn<ElementInspection, String> colNom = new TableColumn<>("Élément");
        colNom.setCellValueFactory(c -> c.getValue().nomElementProperty());
        colNom.setPrefWidth(200);

        TableColumn<ElementInspection, Integer> colQte = new TableColumn<>("Quantité");
        colQte.setPrefWidth(80);
        colQte.setCellFactory(p -> new TableCell<>() {
            private final Spinner<Integer> spinner = new Spinner<>(0, 100, 1);
            {
                spinner.setPrefWidth(70);
                spinner.valueProperty().addListener((obs, ov, nv) -> {
                    if (getTableRow() != null && getTableRow().getItem() != null && nv != null) {
                        getTableRow().getItem().setQuantite(nv);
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

        TableColumn<ElementInspection, String> colEtat = new TableColumn<>("État");
        colEtat.setPrefWidth(260);
        colEtat.setCellFactory(p -> new TableCell<>() {
            private final RadioButton rbTb = new RadioButton("Très Bon");
            private final RadioButton rbB = new RadioButton("Bon");
            private final RadioButton rbM = new RadioButton("Moyen");
            private final RadioButton rbMauvais = new RadioButton("Mauvais");
            private final ToggleGroup group = new ToggleGroup();
            private final HBox hbox = new HBox(8, rbTb, rbB, rbM, rbMauvais);
            {
                rbTb.setToggleGroup(group);
                rbB.setToggleGroup(group);
                rbM.setToggleGroup(group);
                rbMauvais.setToggleGroup(group);
                group.selectedToggleProperty().addListener((obs, ot, nt) -> {
                    if (getTableRow() != null && getTableRow().getItem() != null && nt != null) {
                        getTableRow().getItem().setEtat(((RadioButton) nt).getText());
                    }
                });
            }
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || getTableRow() == null || getTableRow().getItem() == null) {
                    setGraphic(null);
                } else {
                    String state = getTableRow().getItem().getEtat();
                    rbTb.setSelected("Très Bon".equals(state));
                    rbB.setSelected("Bon".equals(state));
                    rbM.setSelected("Moyen".equals(state));
                    rbMauvais.setSelected("Mauvais".equals(state));
                    setGraphic(hbox);
                }
            }
        });

        TableColumn<ElementInspection, String> colRem = new TableColumn<>("Observations");
        colRem.setPrefWidth(220);
        colRem.setCellFactory(p -> new TableCell<>() {
            private final TextField tf = new TextField();
            {
                tf.textProperty().addListener((obs, ot, nt) -> {
                    if (getTableRow() != null && getTableRow().getItem() != null && nt != null) {
                        getTableRow().getItem().setRemarques(nt);
                    }
                });
            }
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || getTableRow() == null || getTableRow().getItem() == null) {
                    setGraphic(null);
                } else {
                    tf.setText(getTableRow().getItem().getRemarques());
                    setGraphic(tf);
                }
            }
        });

        table.getColumns().addAll(colCat, colNom, colQte, colEtat, colRem);
        table.setItems(data);
    }

    @FXML
    private void onBoutonSuivantClic() {
        Main.changerDEcran("/org/example/application/views/recapitulatif.fxml");
    }

    @FXML
    private void onBoutonRetourClic() {
        Main.changerDEcran("/org/example/application/views/inspection.fxml");
    }

    private ObservableList<ElementInspection> genererDonneesPage6() {
        ObservableList<ElementInspection> list = FXCollections.observableArrayList();
        list.add(new ElementInspection("SALON", "Canapé / Fauteuil", 1));
        list.add(new ElementInspection("SALON", "Table basse & Meuble TV", 1));
        list.add(new ElementInspection("SALON", "Télévision & Télécommande", 1));
        list.add(new ElementInspection("SALON", "Détecteur de fumée", 1));
        list.add(new ElementInspection("CUISINE", "Réfrigérateur / Congélateur", 1));
        list.add(new ElementInspection("CUISINE", "Plaques / Four / Micro-ondes", 1));
        list.add(new ElementInspection("CUISINE", "Lave-vaisselle & Hotte", 1));
        list.add(new ElementInspection("CUISINE", "Kit Vaisselle & Ustensiles complets", 1));
        list.add(new ElementInspection("CUISINE", "Poubelle de cuisine", 1));
        return list;
    }

    private ObservableList<ElementInspection> genererDonneesPage10() {
        ObservableList<ElementInspection> list = FXCollections.observableArrayList();
        list.add(new ElementInspection("SANITAIRES", "Lavabo & Robinetterie", 1));
        list.add(new ElementInspection("SANITAIRES", "Douche / Baignoire", 1));
        list.add(new ElementInspection("SANITAIRES", "WC & Brosse", 1));
        list.add(new ElementInspection("ÉQUIPEMENTS", "Miroir & Rangement d'eau", 1));
        list.add(new ElementInspection("ÉQUIPEMENTS", "Lave-linge / Sèche-linge", 1));
        list.add(new ElementInspection("ÉQUIPEMENTS", "Poubelle & Tapis de bain", 1));
        return list;
    }

    private ObservableList<ElementInspection> genererDonneesPage13() {
        ObservableList<ElementInspection> list = FXCollections.observableArrayList();
        list.add(new ElementInspection("LITERIE", "Structure de Lit & Matelas", 1));
        list.add(new ElementInspection("LITERIE", "Oreiller & Couette", 1));
        list.add(new ElementInspection("LITERIE", "Linge de lit fourni", 1));
        list.add(new ElementInspection("MOBILIER", "Bureau & Chaise de bureau", 1));
        list.add(new ElementInspection("MOBILIER", "Table de chevet & Commode / Armoire", 1));
        list.add(new ElementInspection("DIVERS", "Rideaux & Miroir de chambre", 1));
        list.add(new ElementInspection("DIVERS", "Multiprise & Poubelle", 1));
        return list;
    }
}