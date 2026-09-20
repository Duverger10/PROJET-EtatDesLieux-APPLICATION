package org.example.application.views;

import org.example.application.component.button.Button;
import org.example.application.component.button.ButtonVariant;
import org.example.application.component.datepicker.DatePicker;
import org.example.application.component.html.H2;
import org.example.application.component.notification.Notification;
import org.example.application.component.orderedlayout.VerticalLayout;
import org.example.application.component.select.Select;
import org.example.application.component.textfield.TextField;
import org.example.application.data.EtatDesLieuxData;
import org.example.application.Main;

import java.time.LocalDate;


public class FormulaireInitialView extends VerticalLayout {

    public FormulaireInitialView() {
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        setMaxWidth("450px");

        H2 titre = new H2("Nouvel État des Lieux");
        TextField nomLocataire = new TextField("Nom du locataire");
        TextField adresseBien = new TextField("Adresse");

        DatePicker dateVisite = new DatePicker("Date");
        dateVisite.setValue(LocalDate.now());

        Select<String> typeEDL = new Select<>();
        typeEDL.setLabel("Type");
        typeEDL.setItems("Entrée", "Sortie");
        typeEDL.setValue("Entrée");

        Button boutonSuivant = new Button("Commencer l'inspection");

        boutonSuivant.addClickListener(clic -> {
            if (nomLocataire.isEmpty() || adresseBien.isEmpty()) {
                Notification.show("⚠️ Erreur : Veuillez remplir tous les champs !");
            } else {
                // ÉTAPE A : Sauvegarde des informations de base
                EtatDesLieuxData.typeEDL = typeEDL.getValue();
                EtatDesLieuxData.nomLocataire = nomLocataire.getValue();
                EtatDesLieuxData.adresseBien = adresseBien.getValue();
                EtatDesLieuxData.dateVisite = dateVisite.getValue();

                // ÉTAPE B : Génération automatique de la grille des pièces de la Mission 1
                EtatDesLieuxData.initialiserDonneesParDefaut();

                // ÉTAPE C : Basculement virtuel vers la page d'inspection des pièces
                Main.changerDEcran("inspection");
            }
        });

        add(titre, typeEDL, nomLocataire, adresseBien, dateVisite, boutonSuivant);
    }
}