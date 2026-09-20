package org.example.application.views;

import org.example.application.component.button.Button;
import org.example.application.component.html.H2;
import org.example.application.component.html.H3;
import org.example.application.component.orderedlayout.VerticalLayout;
import org.example.application.component.select.Select;
import org.example.application.component.textfield.TextField;
import org.example.application.data.EtatDesLieuxData;
import org.example.application.data.Room;
import org.example.application.data.Item;
import org.example.application.Main;

public class InspectionPiecesView extends VerticalLayout {

    public InspectionPiecesView() {
        setAlignItems(Alignment.CENTER);
        setMaxWidth("500px");

        add(new H2("Inspection des Pièces"));
        System.out.println("⚙️ [MOTEUR] Lecture du modèle de données relationnel...");

        // Boucle 1 : On parcourt chaque pièce en mémoire (Cuisine, Salon, SDB)
        for (Room piece : EtatDesLieuxData.piecesInspectees) {
            System.out.println("🏠 Affichage visuel de la pièce : " + piece.getName());
            add(new H3("=== " + piece.getName() + " ==="));

            // Boucle 2 : Pour la pièce en cours, on affiche tous ses éléments à inspecter
            for (Item element : piece.getItems()) {
                System.out.println("  └─ Génération de l'élément : " + element.getName());

                TextField labelElement = new TextField("Composant : " + element.getName());
                labelElement.setPlaceholder("État par défaut : " + element.getState());

                Select<String> etatSelect = new Select<>();
                etatSelect.setLabel("État de : " + element.getName());
                etatSelect.setItems("Très Bon état", "Bon état", "État Moyen", "Mauvais état");
                etatSelect.setValue(element.getState());

                TextField commentaireField = new TextField("Observations pour " + element.getName());
                commentaireField.setPlaceholder("Ex: RAS, rayures, fissures...");

                // ÉCOUTEURS : Si une modification survient, elle est enregistrée dans l'objet Item correspondant
                etatSelect.addValueChangeListener(event -> element.setState(etatSelect.getValue()));
                commentaireField.addValueChangeListener(event -> element.setComment(commentaireField.getValue()));

                add(labelElement, etatSelect, commentaireField);
            }
        }

        // Bouton pour valider l'inspection globale et aller au bilan
        Button boutonValider = new Button("Générer le récapitulatif");
        boutonValider.addClickListener(click -> Main.changerDEcran("recapitulatif"));

        add(boutonValider);
    }
}