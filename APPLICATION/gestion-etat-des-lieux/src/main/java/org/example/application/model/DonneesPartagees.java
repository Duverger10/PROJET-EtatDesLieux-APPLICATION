package org.example.application.model;

import java.time.LocalDate;

public class DonneesPartagees {
    // Infos générales & Logement
    public static LocalDate dateEDL;
    public static String typeEDL = "Entrée";
    public static String typeLogement = "Non spécifié";
    public static String adresseBien = "Non renseigné";

    // Fiche Hébergeant (Anciennement Propriétaire/Senior)
    public static String proprietaire = "Non renseigné"; // Gardé pour compatibilité avec le PDF précédent
    public static LocalDate naissanceHebergeant;
    public static String telHebergeant = "";
    public static String emailHebergeant = "";
    public static String adresseHebergeant = "";

    // Fiche Hébergé (Anciennement Locataire/Jeune)
    public static String locataire = "Non renseigné"; // Gardé pour compatibilité avec le PDF précédent
    public static LocalDate naissanceHeberge;
    public static String telHeberge = "";
    public static String emailHeberge = "";
    public static String adresseHeberge = "";

    // Période de cohabitation
    public static LocalDate dateEntreeOcc;
    public static LocalDate dateSortieOcc;

    // Variable générique conservée pour compatibilité
    public static String typeContrat = "Cohabitation";
}