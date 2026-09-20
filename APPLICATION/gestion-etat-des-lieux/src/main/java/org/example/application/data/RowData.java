package org.example.application.data;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class RowData {
    private final SimpleStringProperty element = new SimpleStringProperty();
    private final SimpleIntegerProperty quantite = new SimpleIntegerProperty();
    private final SimpleStringProperty etat = new SimpleStringProperty();
    private final SimpleStringProperty dateRemise = new SimpleStringProperty();
    private final SimpleStringProperty dateRestitution = new SimpleStringProperty();
    private final SimpleStringProperty observations = new SimpleStringProperty();

    public RowData(String element) {
        this.element.set(element);
        this.quantite.set(1);
        this.etat.set("Bon");
        this.dateRemise.set("");
        this.dateRestitution.set("");
        this.observations.set("");
    }

    // Getters et Setters pour JavaFX et le PDF
    public String getElement() { return element.get(); }

    public int getQuantite() { return quantite.get(); }
    public void setQuantite(int quantite) { this.quantite.set(quantite); }

    public String getEtat() { return etat.get(); }
    public void setEtat(String etat) { this.etat.set(etat); }

    public String getDateRemise() { return dateRemise.get(); }
    public void setDateRemise(String dateRemise) { this.dateRemise.set(dateRemise); }
    public SimpleStringProperty dateRemiseProperty() { return dateRemise; }

    public String getDateRestitution() { return dateRestitution.get(); }
    public void setDateRestitution(String dateRestitution) { this.dateRestitution.set(dateRestitution); }
    public SimpleStringProperty dateRestitutionProperty() { return dateRestitution; }

    public String getObservations() { return observations.get(); }
    public void setObservations(String observations) { this.observations.set(observations); }
}