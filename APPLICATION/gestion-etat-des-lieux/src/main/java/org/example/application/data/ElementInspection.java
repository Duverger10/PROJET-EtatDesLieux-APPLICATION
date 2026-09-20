package org.example.application.data;

import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ElementInspection {
    private final StringProperty categorie;
    private final StringProperty nomElement;
    private final IntegerProperty quantite;
    private final StringProperty etat; // "Bon", "Moyen", "Mauvais"
    private final StringProperty remarques;
    private final ListProperty<String> photos;

    public ElementInspection(String categorie, String nomElement, int quantite) {
        this.categorie = new SimpleStringProperty(categorie);
        this.nomElement = new SimpleStringProperty(nomElement);
        this.quantite = new SimpleIntegerProperty(quantite);
        this.etat = new SimpleStringProperty("Bon");
        this.remarques = new SimpleStringProperty("");
        this.photos = new SimpleListProperty<>(FXCollections.observableArrayList());
    }

    // Property Getters
    public StringProperty categorieProperty() { return categorie; }
    public StringProperty nomElementProperty() { return nomElement; }
    public IntegerProperty quantiteProperty() { return quantite; }
    public StringProperty etatProperty() { return etat; }
    public StringProperty remarquesProperty() { return remarques; }
    public ListProperty<String> photosProperty() { return photos; }

    // Standard Getters & Setters
    public String getCategorie() { return categorie.get(); }
    public String getNomElement() { return nomElement.get(); }
    public int getQuantite() { return quantite.get(); }
    public void setQuantite(int qte) { this.quantite.set(qte); }
    public String getEtat() { return etat.get(); }
    public void setEtat(String etat) { this.etat.set(etat); }
    public String getRemarques() { return remarques.get(); }
    public void setRemarques(String remarques) { this.remarques.set(remarques); }
    public ObservableList<String> getPhotos() { return photos.get(); }
    public void ajouterPhoto(String path) { this.photos.get().add(path); }
}