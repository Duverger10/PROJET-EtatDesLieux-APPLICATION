package org.example.application.service;

import org.example.application.data.EtatDesLieuxData;
import org.example.application.data.Room;
import org.example.application.data.Item;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class RapportPdfService {
    public static void genererRapportHtml() {
        String dateDoc = EtatDesLieuxData.dateVisite != null ? EtatDesLieuxData.dateVisite.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) : "Non spécifiée";
        String couleur = "Sortie".equalsIgnoreCase(EtatDesLieuxData.typeEDL) ? "#e67e22" : "#1676f3";
        File fRapport = new File("Rapport_Etat_Des_Lieux.html");

        try (FileWriter ecrivain = new FileWriter(fRapport)) {
            ecrivain.write("<!DOCTYPE html>\n<html>\n<head>\n<meta charset='UTF-8'>\n");
            ecrivain.write("<style>\n body{font-family:Arial,sans-serif;margin:30px;color:#2c3e50;}\n");
            ecrivain.write(" .header{background-color:" + couleur + ";color:white;padding:20px;border-radius:5px;text-align:center;}\n");
            ecrivain.write(" table{width:100%;border-collapse:collapse;margin-top:15px;}\n");
            ecrivain.write(" th,td{padding:10px;border-bottom:1px solid #ddd;text-align:left;}\n");
            ecrivain.write(" th{background-color:#f8f9fa;}\n");
            ecrivain.write(" .img-preview{max-width:100px;max-height:80px;border-radius:4px;}\n</style>\n</head>\n<body>\n");

            ecrivain.write("<div class='header'><h1>CONSTAT D'ÉTAT DES LIEUX D'" + EtatDesLieuxData.typeEDL.toUpperCase() + "</h1></div>\n");
            ecrivain.write("<p><strong>Locataire :</strong> " + EtatDesLieuxData.nomLocataire + "</p>\n");
            ecrivain.write("<p><strong>Adresse :</strong> " + EtatDesLieuxData.adresseBien + "</p>\n");
            ecrivain.write("<p><strong>Date :</strong> " + dateDoc + "</p>\n");

            for (Room p : EtatDesLieuxData.piecesInspectees) {
                ecrivain.write("<h3>📍 " + p.getName() + "</h3>\n<table>\n<thead><tr><th>Élément</th><th>État</th><th>Observations</th><th>Photo</th></tr></thead>\n<tbody>\n");
                for (Item i : p.getItems()) {
                    String cellPhoto = "<em>Aucune</em>";
                    if (!i.getPhotoPath().isEmpty()) {
                        cellPhoto = "<img class='img-preview' src='" + new File(i.getPhotoPath()).toURI().toString() + "' />";
                    }
                    ecrivain.write("<tr><td><strong>" + i.getName() + "</strong></td><td>" + i.getState() + "</td><td>" + (i.getComment().isEmpty() ? "-" : i.getComment()) + "</td><td>" + cellPhoto + "</td></tr>\n");
                }
                ecrivain.write("</tbody></table>\n");
            }
            ecrivain.write("</body>\n</html>");
        } catch (IOException e) { e.printStackTrace(); }
    }
}