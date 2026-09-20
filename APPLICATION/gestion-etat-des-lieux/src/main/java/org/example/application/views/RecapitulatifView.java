package org.example.application.views;

import org.example.application.component.html.H2;
import org.example.application.component.orderedlayout.VerticalLayout;
import org.example.application.component.notification.Notification;
import org.example.application.component.button.Button;
import org.example.application.component.signature.SignatureField;
import org.example.application.data.EtatDesLieuxData;
import org.example.application.data.Room;
import org.example.application.data.Item;
import org.example.application.Main;

public class RecapitulatifView extends VerticalLayout {

    private SignatureField signatureInspecteur;
    private SignatureField signatureLocataire;

    public RecapitulatifView() {
        setAlignItems(Alignment.CENTER);
        setMaxWidth("500px");

        add(new H2("Récapitulatif Global de l'EDL"));

        // 1. AFFICHAGE DES INFOS GÉNÉRALES
        System.out.println("\n--- SYNTHÈSE DU DOCUMENT ---");
        System.out.println("📄 Type : " + EtatDesLieuxData.typeEDL);
        System.out.println("👤 Locataire : " + EtatDesLieuxData.nomLocataire);
        System.out.println("📍 Bien concerné : " + EtatDesLieuxData.adresseBien);
        System.out.println("📅 Date de visite : " + EtatDesLieuxData.dateVisite);

        // 2. PARCOURS DE TOUTES LES PIÈCES POUR LE BILAN
        System.out.println("\n--- ÉTAT DES LIEUX DÉTAILLÉ ---");
        for (Room piece : EtatDesLieuxData.piecesInspectees) {
            System.out.println("[" + piece.getName() + "]");

            for (Item element : piece.getItems()) {
                String icone = element.getState().contains("Mauvais") ? "❌" : "✅";
                String commentaire = element.getComment().isEmpty() ? "RAS" : element.getComment();

                // Affichage propre dans la console
                System.out.println("  " + icone + " " + element.getName() + " : " + element.getState() + " (Note : " + commentaire + ")");
            }
        }

        // 3. INITIALISATION DES SIGNATURES (Jour 18-20 de votre plan)
        signatureInspecteur = new SignatureField("Inspecteur / Agent");
        signatureLocataire = new SignatureField("Locataire entrant");

        // Bouton final pour valider la signature et passer à la génération finale
        Button boutonCloturer = new Button("Clôturer le document et préparer l'impression");
        boutonCloturer.addClickListener(click -> {
            if (!signatureInspecteur.isSigne() || !signatureLocataire.isSigne()) {
                Notification.show("⚠️ Erreur : Les deux signatures sont obligatoires avant clôture !");
            } else {
                Notification.show("🔒 Document verrouillé avec succès !");
                // Mission suivante : Passage à la génération du fichier papier
                Main.changerDEcran("generation_papier");
            }
        });

        add(boutonCloturer);
    }

    // Getters outils pour le simulateur Main
    public SignatureField getSignatureInspecteur() { return signatureInspecteur; }
    public SignatureField getSignatureLocataire() { return signatureLocataire; }
}