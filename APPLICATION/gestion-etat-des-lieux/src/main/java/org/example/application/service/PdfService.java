package org.example.application.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import org.example.application.data.RowData;
import org.example.application.data.Session;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.List;

public class PdfService {

    public static void genererConstatFinal(File fichier, Session session,
                                           List<RowData> acces,
                                           List<RowData> salonCuisine,
                                           List<RowData> sanitaires,
                                           List<RowData> chambre) throws Exception {

        // Marge basse (95) pour empêcher le texte de chevaucher les 7 logos
        Document document = new Document(PageSize.A4, 36, 36, 40, 95);
        PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(fichier));

        // Force l'affichage en "Une seule page entière" à l'ouverture
        writer.setViewerPreferences(PdfWriter.PageModeUseNone | PdfWriter.PageLayoutSinglePage);

        // --- GESTION DU PIED DE PAGE (7 LOGOS BLINDÉS ET ALIGNÉS EN STREAM) ---
        writer.setPageEvent(new PdfPageEventHelper() {
            @Override
            public void onEndPage(PdfWriter writer, Document document) {
                PdfContentByte cb = writer.getDirectContent();

                // Ligne de délimitation fine au-dessus des logos
                cb.setLineWidth(0.8f);
                cb.setColorStroke(new Color(200, 210, 220));
                cb.moveTo(36, 85);
                cb.lineTo(559, 85);
                cb.stroke();

                try {
                    PdfPTable footerTable = new PdfPTable(7);
                    footerTable.setWidthPercentage(100);
                    footerTable.setTotalWidth(523);
                    footerTable.setLockedWidth(true);
                    footerTable.setWidths(new float[]{1.0f, 1.6f, 1.6f, 1.0f, 1.6f, 0.9f, 1.0f});

                    String[] logos = {
                            "/images/IJ_Label_RF_OK.jpg",
                            "/images/Logo Cohabilis HDF.png",
                            "/images/Logo_CARSAT_Hauts-de-France_RVB.png",
                            "/images/Mutualite_sociale_agricole_logo.png",
                            "/images/Logo membre du réseau Cohabilis.png",
                            "/images/aisne logo.png",
                            "/images/LAON OK 2022.jpg"
                    };

                    for (int i = 0; i < logos.length; i++) {
                        PdfPCell cell = new PdfPCell();
                        cell.setBorder(PdfPCell.NO_BORDER);
                        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cell.setPaddingLeft(4f);
                        cell.setPaddingRight(4f);

                        try (InputStream is = PdfService.class.getResourceAsStream(logos[i])) {
                            if (is != null) {
                                byte[] bytes = is.readAllBytes();
                                Image img = Image.getInstance(bytes);

                                if (i == 1 || i == 2 || i == 4) {
                                    img.scaleToFit(80, 26);
                                } else {
                                    img.scaleToFit(50, 28);
                                }

                                if (i == 0) {
                                    cell.setPaddingLeft(0);
                                    img.setAlignment(Element.ALIGN_LEFT);
                                    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
                                } else if (i == logos.length - 1) {
                                    cell.setPaddingRight(0);
                                    img.setAlignment(Element.ALIGN_RIGHT);
                                    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
                                } else {
                                    img.setAlignment(Element.ALIGN_CENTER);
                                    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                                }
                                cell.addElement(img);
                            } else {
                                System.err.println("ERREUR CRITIQUE : Le fichier logo suivant n'existe pas dans le dossier resources " + logos[i]);
                            }
                        }
                        footerTable.addCell(cell);
                    }

                    footerTable.writeSelectedRows(0, -1, 36, 75, cb);

                } catch (Exception e) {
                    System.err.println("Erreur footer : " + e.getMessage());
                    e.printStackTrace();
                }

                Font fontFooter = FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 7.5f, Color.GRAY);
                ColumnText.showTextAligned(cb, Element.ALIGN_LEFT,
                        new Phrase("Dispositif Centre Information Jeunesse — Constat d'État des Lieux Officiel", fontFooter), 36, 22, 0);
                ColumnText.showTextAligned(cb, Element.ALIGN_RIGHT,
                        new Phrase("Page " + writer.getPageNumber(), fontFooter), 559, 22, 0);
            }
        });

        document.open();

        // --- CHARTE GRAPHIQUE ---
        Font fontTitrePrincipal = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 15, new Color(26, 54, 93));
        Font fontSousTitre = FontFactory.getFont(FontFactory.HELVETICA, 9.5f, Color.GRAY);
        Font fontSection = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11, new Color(26, 54, 93));
        Font fontBold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9.5f, Color.DARK_GRAY);
        Font fontNormal = FontFactory.getFont(FontFactory.HELVETICA, 9.5f, Color.BLACK);
        Font fontCadreLegal = FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 8.5f, Color.DARK_GRAY);

        // --- CORRECTION LOGO CIJ EN HAUT ---
        try (InputStream logoIs = PdfService.class.getResourceAsStream("/images/logo-cij.png")) {
            if (logoIs != null) {
                byte[] logoBytes = logoIs.readAllBytes();
                Image logoPdf = Image.getInstance(logoBytes);
                logoPdf.scaleToFit(400, 80);
                logoPdf.setAlignment(Element.ALIGN_CENTER);
                document.add(logoPdf);
            }
        }

        document.add(new Paragraph("\n"));

        // --- TITRES ---
        Paragraph titreDocument = new Paragraph("CONSTAT D'ÉTAT DES LIEUX RÉGLEMENTAIRE", fontTitrePrincipal);
        titreDocument.setAlignment(Element.ALIGN_CENTER);
        document.add(titreDocument);

        Paragraph sousTitreDocument = new Paragraph("Dispositif d'Accompagnement Tripartite au Logement", fontSousTitre);
        sousTitreDocument.setAlignment(Element.ALIGN_CENTER);
        document.add(sousTitreDocument);

        document.add(new Paragraph("\n"));

        // --- BLOC TRIPARTITE ---
        PdfPTable triTable = new PdfPTable(3);
        triTable.setWidthPercentage(100);

        String infoSuivi = "🏢 DISPOSITIF DE SUIVI\n\n" +
                "Centre Information Jeunesse - Aisne\n" +
                "Accompagnement logement intergenerationnel\n";
        PdfPCell c1 = new PdfPCell(new Phrase(infoSuivi, fontNormal));
        c1.setBackgroundColor(new Color(245, 247, 250));
        c1.setPadding(8);

        String infoHeb = "👤 L'HÉBERGEANT\n\nNom : " + recupSession(session, "Hébergeant (Nom/Raison Sociale)") + "\n" +
                "Tél : " + recupSession(session, "Hébergeant (Téléphone)") + "\n" +
                "Email : " + recupSession(session, "Hébergeant (Email)");
        PdfPCell c2 = new PdfPCell(new Phrase(infoHeb, fontNormal));
        c2.setPadding(8);

        String infoHbg = "👤 L'HÉBERGÉ\n\nNom : " + recupSession(session, "Hébergé (Nom/Raison Sociale)") + "\n" +
                "Tél : " + recupSession(session, "Hébergé (Téléphone)") + "\n" +
                "Email : " + recupSession(session, "Hébergé (Email)");
        PdfPCell c3 = new PdfPCell(new Phrase(infoHbg, fontNormal));
        c3.setPadding(8);

        triTable.addCell(c1);
        triTable.addCell(c2);
        triTable.addCell(c3);
        document.add(triTable);

        String dateSignature = session.getInfosFormulaire().get("Date de Signature");
        if (dateSignature == null || dateSignature.isEmpty()) {
            dateSignature = recupSession(session, "Date du Constat (EDL)");
        }

        // --- SYNTHÈSE LOGEMENT ---
        document.add(new Paragraph("\n🔍 SPÉCIFICATIONS DU LOGEMENT & CONTRAT", fontSection));
        document.add(new Paragraph("Type de Constat : " + recupSession(session, "Type de Constat") + "  |  Date de Signature : " + dateSignature, fontBold));
        document.add(new Paragraph("Adresse du logement : " + recupSession(session, "Adresse du Bien"), fontNormal));
        document.add(new Paragraph("Caractéristiques du logement : " + recupSession(session, "Caractéristiques du logement"), fontNormal));
        document.add(new Paragraph("Période de Cohabitation : Du " + recupSession(session, "Date d'Entrée ") + " au " + recupSession(session, "Date de Sortie"), fontNormal));

        // --- SECTIONS (MODIFIÉ POUR PASSER LE DRAPEAU DE LA SECTION 1) ---
        ajouterTableauPdf(document, "🔑 SECTION 1 : ACCÈS AU LOGEMENT", acces, fontSection, new Color(13, 110, 253), true);

        ajouterTableauPdf(document, "🛋️ SECTION 2 : ESPACES COMMUNS (SALON / CUISINE)", salonCuisine, fontSection, new Color(25, 135, 84), false);
        ajouterBlocsStructurePdf(document, session, "Espaces Communs", fontBold, fontNormal);
        String commSec2 = session.getCommentaires().get("Espaces Communs");
        if (commSec2 != null && !commSec2.isEmpty()) document.add(new Paragraph("Commentaires Généraux : " + commSec2, fontNormal));

        ajouterTableauPdf(document, "🚿 SECTION 3 : SANITAIRES", sanitaires, fontSection, new Color(13, 148, 136), false);
        ajouterBlocsStructurePdf(document, session, "Sanitaires", fontBold, fontNormal);

        String commSec3 = session.getCommentaires().get("Sanitaires");
        if (commSec3 == null || commSec3.isEmpty()) {
            commSec3 = session.getCommentaires().get("Observations Sanitaires");
        }
        if (commSec3 != null && !commSec3.isEmpty()) {
            document.add(new Paragraph("Commentaires Généraux : " + commSec3, fontNormal));
        }

        ajouterTableauPdf(document, "🛏️ SECTION 4 : CHAMBRE PRIVÉE", chambre, fontSection, new Color(230, 126, 34), false);
        ajouterBlocsStructurePdf(document, session, "Chambre Privée", fontBold, fontNormal);
        String commChambre = session.getCommentaires().get("Chambre Privée");
        if (commChambre == null || commChambre.isEmpty()) {
            commChambre = session.getCommentaires().get("Observations Chambre");
        }
        if (commChambre != null && !commChambre.isEmpty()) {
            document.add(new Paragraph("Commentaires Généraux : " + commChambre, fontNormal));
        }

        // --- CADRE LÉGAL ---
        PdfPTable tableLegalGlobale = new PdfPTable(1);
        tableLegalGlobale.setWidthPercentage(100);
        tableLegalGlobale.setSpacingBefore(15);
        tableLegalGlobale.setKeepTogether(true);

        Paragraph pTitreLegal = new Paragraph("⚖️ CADRE LÉGAL", fontSection);
        PdfPCell cellTitreLegal = new PdfPCell();
        cellTitreLegal.addElement(pTitreLegal);
        cellTitreLegal.setBorder(PdfPCell.NO_BORDER);
        cellTitreLegal.setPaddingBottom(5);
        tableLegalGlobale.addCell(cellTitreLegal);

        String texteLegal = "L'état des lieux est établi conformément à l’article 3-2 de la loi n° 89-462 du 6 juillet 1989. " +
                "L'état des lieux est établi lors de la remise des clés et lors de leur restitution. Il est établi contradictoirement et " +
                "amiablement par les parties ou par un tiers mandaté. Il est joint au contrat de cohabitation intergénérationnelle " +
                "solidaire. Il est établi sur support papier ou sous forme électronique et signé par le bailleur, le locataire ou leurs " +
                "mandataires et la structure porteuse du projet. Chaque partie en conserve un exemplaire.";

        PdfPCell cellContenuLegal = new PdfPCell(new Phrase(texteLegal, fontCadreLegal));
        cellContenuLegal.setBackgroundColor(new Color(248, 249, 250));
        cellContenuLegal.setBorderColor(new Color(220, 224, 230));
        cellContenuLegal.setPadding(8);
        cellContenuLegal.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
        tableLegalGlobale.addCell(cellContenuLegal);
        document.add(tableLegalGlobale);

        // --- BLOC EXPLICATION SIGNATURES ---
        PdfPTable tableExpliSign = new PdfPTable(1);
        tableExpliSign.setWidthPercentage(100);
        tableExpliSign.setSpacingBefore(12);
        tableExpliSign.setKeepTogether(true);

        String texteExpli = "Les parties soussignées reconnaissent l'exactitude des constatations relatives à l’état du logement telles que décrites dans le présent état des lieux. " +
                "Le présent document est établi contradictoirement et accepté par l’ensemble des parties. Il est indissociable du contrat de cohabitation intergénérationnelle solidaire auquel il est annexé et dont il fait partie intégrante.\n\n" +
                "🔒 Confidentialité des données : Les parties acceptent expressément que leurs données à caractère personnel recueillies dans ce document soient utilisées exclusivement pour la complétion et la gestion du contrat de cohabitation intergénérationnelle solidaire, sans faire l'objet d'aucune diffusion publique ni transmission à des tiers non autorisés.";

        PdfPCell cellExpli = new PdfPCell(new Phrase(texteExpli, fontCadreLegal));
        cellExpli.setBackgroundColor(new Color(240, 244, 248));
        cellExpli.setBorderColor(new Color(180, 195, 210));
        cellExpli.setPadding(10);
        cellExpli.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
        tableExpliSign.addCell(cellExpli);
        document.add(tableExpliSign);

        // --- CLÔTURE & SIGNATURES ---
        document.add(new Paragraph("\n"));

        PdfPTable blockSignatures = new PdfPTable(1);
        blockSignatures.setWidthPercentage(100);
        blockSignatures.setKeepTogether(true);

        PdfPCell cellTitreSignatures = new PdfPCell(new Paragraph("✍️ CLÔTURE ET SIGNATURES DES PARTIES\n", fontSection));
        cellTitreSignatures.setBorder(PdfPCell.NO_BORDER);
        blockSignatures.addCell(cellTitreSignatures);

        PdfPCell cellDetailCloture = new PdfPCell(new Paragraph("Fait à : " + recupSession(session, "Fait à") + " | Date de Signature : " + dateSignature + "\n\n", fontBold));
        cellDetailCloture.setBorder(PdfPCell.NO_BORDER);
        blockSignatures.addCell(cellDetailCloture);

        PdfPTable signTable = new PdfPTable(3);
        signTable.setWidthPercentage(100);

        PdfPCell s1 = new PdfPCell(new Phrase("Pour Centre Information Jeunesse :\n", fontBold));
        PdfPCell s2 = new PdfPCell(new Phrase("L'Hébergeant :\n" + recupSession(session, "Hébergeant (Nom/Raison Sociale)") + "\n", fontBold));
        PdfPCell s3 = new PdfPCell(new Phrase("L'Hébergé :\n" + recupSession(session, "Hébergé (Nom/Raison Sociale)") + "\n", fontBold));

        s1.setPadding(8); s2.setPadding(8); s3.setPadding(8);
        s1.setMinimumHeight(110f); s2.setMinimumHeight(110f); s3.setMinimumHeight(110f);

        signTable.addCell(s1); signTable.addCell(s2); signTable.addCell(s3);

        PdfPCell cellGrilleSignatures = new PdfPCell();
        cellGrilleSignatures.addElement(signTable);
        cellGrilleSignatures.setBorder(PdfPCell.NO_BORDER);
        blockSignatures.addCell(cellGrilleSignatures);

        document.add(blockSignatures);

        document.close();
    }

    // --- LOGIQUE INJECTÉE ET ADAPTATIVE DU TABLEAU (4 ou 6 COLONNES POUR LE RENDU PDF) ---
    private static void ajouterTableauPdf(Document doc, String titreSection, List<RowData> liste, Font fontSec, Color couleurSection, boolean isSection1) throws DocumentException {
        doc.add(new Paragraph("\n" + titreSection, fontSec));

        PdfPTable pdfTable;
        if (isSection1) {
            // Configuration adaptative pour la Section 1 (6 colonnes avec les dates)
            pdfTable = new PdfPTable(6);
            pdfTable.setWidthPercentage(100);
            pdfTable.setSpacingBefore(5);
            pdfTable.setWidths(new float[]{3.2f, 0.8f, 1.8f, 1.8f, 1.8f, 2.6f});
        } else {
            // Configuration classique (4 colonnes d'origine pour les autres sections)
            pdfTable = new PdfPTable(4);
            pdfTable.setWidthPercentage(100);
            pdfTable.setSpacingBefore(5);
            pdfTable.setWidths(new float[]{4f, 1f, 2f, 4f});
        }

        Font fHead = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, Color.WHITE);

        // Définition conditionnelle des en-têtes
        String[] headers = isSection1
                ? new String[]{"Élément", "Qté", "État", "Date Remise", "Date Restit.", "Observations"}
                : new String[]{"Élément", "Qté", "État", "Observations"};

        for (String h : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(h, fHead));
            cell.setBackgroundColor(couleurSection);
            cell.setPadding(5);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            pdfTable.addCell(cell);
        }

        Font fRow = FontFactory.getFont(FontFactory.HELVETICA, 9, Color.BLACK);
        for (RowData item : liste) {
            pdfTable.addCell(new PdfPCell(new Phrase(item.getElement(), fRow)));

            PdfPCell cellQty = new PdfPCell(new Phrase(String.valueOf(item.getQuantite()), fRow));
            cellQty.setHorizontalAlignment(Element.ALIGN_CENTER);
            pdfTable.addCell(cellQty);

            pdfTable.addCell(new PdfPCell(new Phrase(item.getEtat(), fRow)));

            // Injection exclusive des dates si nous traitons la Section 1
            if (isSection1) {
                String remise = (item.getDateRemise() == null || item.getDateRemise().isEmpty()) ? "-" : item.getDateRemise();
                String restit = (item.getDateRestitution() == null || item.getDateRestitution().isEmpty()) ? "-" : item.getDateRestitution();

                PdfPCell cellRemise = new PdfPCell(new Phrase(remise, fRow));
                cellRemise.setHorizontalAlignment(Element.ALIGN_CENTER);
                pdfTable.addCell(cellRemise);

                PdfPCell cellRestit = new PdfPCell(new Phrase(restit, fRow));
                cellRestit.setHorizontalAlignment(Element.ALIGN_CENTER);
                pdfTable.addCell(cellRestit);
            }

            pdfTable.addCell(new PdfPCell(new Phrase(item.getObservations() == null || item.getObservations().isEmpty() ? "-" : item.getObservations(), fRow)));
        }
        doc.add(pdfTable);
    }

    private static void ajouterBlocsStructurePdf(Document doc, Session session, String prefixeSection, Font fontBold, Font fontNormal) throws DocumentException {
        String[] rubriques = {"État du sol", "État de la menuiserie", "État du mur", "État du plafond", "État du chauffage"};
        boolean afficherTitre = false;

        for (String rub : rubriques) {
            String val = session.getCommentaires().get(prefixeSection + " - " + rub);
            if (val != null && !val.isEmpty()) {
                afficherTitre = true;
                break;
            }
        }

        if (afficherTitre) {
            doc.add(new Paragraph("📋 États de structure :", fontBold));
            for (String rub : rubriques) {
                String val = session.getCommentaires().get(prefixeSection + " - " + rub);
                if (val != null && !val.isEmpty()) {
                    Paragraph p = new Paragraph();
                    p.add(new Chunk("  • " + rub + " : ", fontBold));
                    p.add(new Chunk(val, fontNormal));
                    doc.add(p);
                }
            }
            doc.add(new Paragraph(" "));
        }
    }

    private static String recupSession(Session s, String key) {
        if (s != null && s.getInfosFormulaire() != null) {
            String val = s.getInfosFormulaire().get(key);
            return (val != null && !val.isEmpty()) ? val : "Non renseigné";
        }
        return "Non renseigné";
    }
}