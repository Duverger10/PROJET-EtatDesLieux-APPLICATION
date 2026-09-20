package org.example.application.data;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EtatDesLieuxData {

    // --- DONNÉES ÉCRAN 1 : FORMULAIRE ---
    // Section Propriétaire / Hébergeant
    public static String nomProprio;
    public static LocalDate dateNaissanceProprio;
    public static String telProprio;
    public static String emailProprio;
    public static String adresseProprio;

    // Section Locataire / Hébergé
    public static String nomLocataire;
    public static LocalDate dateNaissanceLocataire;
    public static String telLocataire;
    public static String emailLocataire;
    public static String adresseLocataire;

    // Section Logement et Dates d'occupation
    public static String adresseBien;
    public static String typeLogement;
    public static String typeEDL;
    public static LocalDate dateVisite;
    public static LocalDate dateEntreeOccupation;
    public static LocalDate dateSortieOccupation;

    // --- DONNÉES ÉCRAN 2 : INSPECTION ---
    public static List<Room> piecesInspectees = new ArrayList<>();


    public static String etatCuisine;
    public static String commentaireCuisine;
    public static File photoCuisine;

    public static String etatSejour;
    public static String commentaireSejour;
    public static File photoSejour;

    /**
     * Initialise et nettoie les variables au lancement de l'application
     */
    public static void initialiserDonneesParDefaut() {
        nomProprio = "";
        dateNaissanceProprio = LocalDate.of(1980, 1, 1);
        telProprio = "";
        emailProprio = "";
        adresseProprio = "";

        nomLocataire = "";
        dateNaissanceLocataire = LocalDate.of(1990, 1, 1);
        telLocataire = "";
        emailLocataire = "";
        adresseLocataire = "";

        adresseBien = "";
        typeLogement = "Appartement";
        typeEDL = "Entrée";
        dateVisite = LocalDate.now();
        dateEntreeOccupation = LocalDate.now(); // Initialisé par défaut à aujourd'hui
        dateSortieOccupation = null;

        piecesInspectees.clear();

        etatCuisine = "Bon";
        commentaireCuisine = "";
        photoCuisine = null;

        etatSejour = "Bon";
        commentaireSejour = "";
        photoSejour = null;
    }
}