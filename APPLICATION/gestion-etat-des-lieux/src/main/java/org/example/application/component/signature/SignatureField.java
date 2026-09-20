package org.example.application.component.signature;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SignatureField {
    private String nomSignataire;
    private String role; // "Locataire" ou "Inspecteur"
    private boolean estSigne = false;
    private String horodatage;

    public SignatureField(String role) {
        this.role = role;
    }

    // Simule l'action de signer (comme dessiner sur un écran de smartphone)
    public void signer(String nom) {
        this.nomSignataire = nom;
        this.estSigne = true;
        LocalDateTime maintenant = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy à HH:mm:ss");
        this.horodatage = maintenant.format(formatter);
        System.out.println("✍️ [SIGNATURE] Le " + role + " (" + nom + ") a signé électroniquement le " + horodatage);
    }

    public boolean isSigne() { return estSigne; }
    public String getNomSignataire() { return nomSignataire; }
    public String getRole() { return role; }
    public String getHorodatage() { return horodatage; }
}