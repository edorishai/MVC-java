package Controler;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.graphics.image.JPEGFactory;

import com.google.zxing.*;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.qrcode.QRCodeWriter;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class PdfGenerator {

    /**
     * Crée un PDF avec texte, QR code, couleur, police et image utilisateur.
     */
    public static void createPdfWithQr(String filePath, String titre, String texte, String qrData,
                                       String police, Color couleur, File image,
                                       int imageX, int imageY, int imageWidth, int imageHeight)
            throws IOException, WriterException {

        PDDocument document = new PDDocument();
        PDPage page = new PDPage();
        document.addPage(page);

        // Génération du QR code
        QRCodeWriter qrWriter = new QRCodeWriter();
        BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(
                qrWriter.encode(qrData, BarcodeFormat.QR_CODE, 100, 100)
        );

        // Chargement de la police TTF depuis le système
        PDType0Font font = PDType0Font.load(document, getFontFile(police));

        // Conversion couleur Java -> PDFBox
        float r = couleur.getRed() / 255f;
        float g = couleur.getGreen() / 255f;
        float b = couleur.getBlue() / 255f;

        try (PDPageContentStream content = new PDPageContentStream(document, page)) {

            // Titre
            content.beginText();
            content.setFont(font, 18);
            content.setNonStrokingColor(r, g, b);
            content.newLineAtOffset(50, 700);
            content.showText(titre);
            content.endText();

            // Texte
            content.beginText();
            content.setFont(font, 14);
            content.setNonStrokingColor(r, g, b);
            content.newLineAtOffset(50, 650);
            content.showText(texte);
            content.endText();

            // QR code
            content.drawImage(JPEGFactory.createFromImage(document, qrImage), 50, 500, 100, 100);

            // Image utilisateur
            if (image != null && image.exists()) {
                BufferedImage img = ImageIO.read(image);
                if (img != null) {
                    content.drawImage(JPEGFactory.createFromImage(document, img),
                                      imageX, imageY, imageWidth, imageHeight);
                } else {
                    System.out.println("Erreur : impossible de lire l'image " + image.getAbsolutePath());
                }
            } else {
                System.out.println("Aucune image sélectionnée ou fichier inexistant");
            }
        }

        document.save(new File(filePath));
        document.close();
    }

    /**
     * Récupère le fichier TTF correspondant au nom de police choisi.
     * Si la police n’existe pas, renvoie Arial par défaut.
     */
    private static File getFontFile(String fontName) {
        String windowsFonts = System.getenv("WINDIR") + "\\Fonts\\";
        File fontFile = new File(windowsFonts + fontName + ".ttf");

        if (!fontFile.exists()) {
            // fallback si la police n’est pas trouvée
            fontFile = new File(windowsFonts + "arial.ttf");
        }
        return fontFile;
    }
}
