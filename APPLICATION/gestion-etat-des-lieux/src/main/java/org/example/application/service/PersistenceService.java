package org.example.application.service;

import org.example.application.data.EtatDesLieuxData;
import org.example.application.data.Room;
import org.example.application.data.Item;
import java.io.*;
import java.time.LocalDate;

public class PersistenceService {
    private static final String SVD_FILE = "sauvegarde_inspection.edl";

    public static void sauvegarderDonnees() {
        try (PrintWriter w = new PrintWriter(new FileWriter(SVD_FILE))) {
            w.println("TYPE:" + EtatDesLieuxData.typeEDL);
            w.println("LOCATAIRE:" + EtatDesLieuxData.nomLocataire);
            w.println("ADRESSE:" + EtatDesLieuxData.adresseBien);
            w.println("DATE:" + (EtatDesLieuxData.dateVisite != null ? EtatDesLieuxData.dateVisite.toString() : ""));

            for (Room r : EtatDesLieuxData.piecesInspectees) {
                w.println("PIECE:" + r.getName());
                for (Item i : r.getItems()) {
                    w.println("ELEMENT:" + i.getName() + "&&" + i.getState() + "&&" + i.getComment() + "&&" + i.getPhotoPath());
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static boolean chargerDonnees() {
        File f = new File(SVD_FILE);
        if (!f.exists()) return false;

        try (BufferedReader r = new BufferedReader(new FileReader(f))) {
            String l; Room pr = null; EtatDesLieuxData.piecesInspectees.clear();
            while ((l = r.readLine()) != null) {
                if (l.startsWith("TYPE:")) EtatDesLieuxData.typeEDL = l.substring(5);
                else if (l.startsWith("LOCATAIRE:")) EtatDesLieuxData.nomLocataire = l.substring(10);
                else if (l.startsWith("ADRESSE:")) EtatDesLieuxData.adresseBien = l.substring(8);
                else if (l.startsWith("DATE:")) {
                    String val = l.substring(5);
                    EtatDesLieuxData.dateVisite = val.isEmpty() ? LocalDate.now() : LocalDate.parse(val);
                }
                else if (l.startsWith("PIECE:")) {
                    pr = new Room(l.substring(6)); EtatDesLieuxData.piecesInspectees.add(pr);
                } else if (l.startsWith("ELEMENT:") && pr != null) {
                    String[] s = l.substring(8).split("&&");
                    if (s.length >= 2) {
                        Item i = new Item(s[0]); i.setState(s[1]);
                        if (s.length >= 3) i.setComment(s[2]);
                        if (s.length == 4) i.setPhotoPath(s[3]);
                        pr.addItem(i);
                    }
                }
            }
            return true;
        } catch (Exception e) { return false; }
    }
}