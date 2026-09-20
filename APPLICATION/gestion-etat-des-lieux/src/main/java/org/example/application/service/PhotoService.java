package org.example.application.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PhotoService {

    private static final String DOSSIER_PHOTOS = "exports/photos/";

    /**
     * Copie une photo sélectionnée vers le dossier de l'application et lui donne un nom propre.
     * @return Le chemin absolu de la nouvelle image stockée.
     */
    public static String copierEtRenommerPhoto(File fichierSource, String categorie, String nomElement) throws IOException {
        // 1. Créer le dossier de destination s'il n'existe pas
        File dossier = new File(DOSSIER_PHOTOS);
        if (!dossier.exists()) {
            dossier.mkdirs();
        }

        // 2. Nettoyer les noms pour éviter les espaces et caractères bizarres dans le nom du fichier
        String catNettoyee = nettoyerNomFichier(categorie);
        String elemNettoye = nettoyerNomFichier(nomElement);

        // 3. Ajouter un timestamp pour que chaque photo soit unique (ex: _20260602_153022)
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmssSSS").format(new Date());

        // 4. Récupérer l'extension d'origine (.jpg, .png...)
        String extension = "";
        String nomFichierSource = fichierSource.getName();
        int indexPoint = nomFichierSource.lastIndexOf('.');
        if (indexPoint > 0) {
            extension = nomFichierSource.substring(indexPoint);
        }

        // 5. Construire le nouveau fichier de destination
        String nouveauNom = catNettoyee + "_" + elemNettoye + "_" + timestamp + extension;
        File fichierDestination = new File(dossier, nouveauNom);

        // 6. Copie physique du fichier
        Files.copy(fichierSource.toPath(), fichierDestination.toPath(), StandardCopyOption.REPLACE_EXISTING);

        // Retourne le chemin absolu pour que l'application sache toujours la retrouver
        return fichierDestination.getAbsolutePath();
    }

    /**
     * Supprime les accents, espaces et caractères spéciaux d'une chaîne
     */
    private static String nettoyerNomFichier(String texte) {
        if (texte == null) return "element";
        return texte.toLowerCase()
                .replaceAll("[âäà]", "a")
                .replaceAll("[éèêë]", "e")
                .replaceAll("[îï]", "i")
                .replaceAll("[ôö]", "o")
                .replaceAll("[ûü]", "u")
                .replaceAll("[ç]", "c")
                .replaceAll("[^a-z0-9]", "_") // Remplace tout le reste par des underscores
                .replaceAll("_+", "_");        // Évite les doubles underscores successifs
    }
}