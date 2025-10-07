package Controler;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.graphics.image.JPEGFactory;

import com.google.zxing.*;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.qrcode.QRCodeWriter;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PdfGenerator {

    public static void createPdfWithQr(String filePath, String titre, String texte, String qrData,
                                       String police, Color couleur, File image,
                                       int imageX, int imageY, int imageWidth, int imageHeight)
            throws IOException, WriterException {

        PDDocument document = new PDDocument();
        PDPage page = new PDPage(PDRectangle.A4);
        document.addPage(page);

        PDRectangle mediaBox = page.getMediaBox();
        float margin = 50;
        float width = mediaBox.getWidth() - 2 * margin;
        float startY = mediaBox.getHeight() - margin;

        // Police
        PDType0Font font = PDType0Font.load(document, getFontFile(police));

        // Couleur
        float r = couleur.getRed() / 255f;
        float g = couleur.getGreen() / 255f;
        float b = couleur.getBlue() / 255f;

        // QR code
        QRCodeWriter qrWriter = new QRCodeWriter();
        BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(
                qrWriter.encode(qrData == null ? "" : qrData, BarcodeFormat.QR_CODE, 100, 100)
        );

        PDPageContentStream content = new PDPageContentStream(document, page);

        // --- Titre ---
        content.beginText();
        content.setFont(font, 20);
        content.setNonStrokingColor(r, g, b);
        content.newLineAtOffset(margin, startY);
        content.showText(titre);
        content.endText();

        // --- Texte principal avec gestion du wrapping ---
        float fontSize = 12;
        float leading = 1.5f * fontSize; // espace entre lignes
        float currentY = startY - 40;

        List<String> lignes = wrapText(texte, font, fontSize, width);

        for (String ligne : lignes) {
            // Si on dépasse le bas de la page, nouvelle page
            if (currentY <= margin + leading) {
                content.close();
                page = new PDPage(PDRectangle.A4);
                document.addPage(page);
                content = new PDPageContentStream(document, page);
                currentY = mediaBox.getHeight() - margin;
            }

            content.beginText();
            content.setFont(font, fontSize);
            content.setNonStrokingColor(r, g, b);
            content.newLineAtOffset(margin, currentY);
            content.showText(ligne);
            content.endText();

            currentY -= leading;
        }

        // --- QR code ---
        content.drawImage(JPEGFactory.createFromImage(document, qrImage), margin, margin, 100, 100);

        // --- Image utilisateur ---
        if (image != null && image.exists()) {
            BufferedImage userImg = ImageIO.read(image);
            if (userImg != null) {
                content.drawImage(JPEGFactory.createFromImage(document, userImg),
                        imageX, imageY, imageWidth, imageHeight);
            }
        }

        content.close();
        document.save(new File(filePath));
        document.close();
    }

    /**
     * Coupe le texte automatiquement pour ne pas dépasser la largeur donnée.
     */
    private static List<String> wrapText(String text, PDType0Font font, float fontSize, float maxWidth) throws IOException {
        List<String> lines = new ArrayList<>();
        String[] paragraphs = text.split("\n");

        for (String para : paragraphs) {
            String[] words = para.split(" ");
            StringBuilder line = new StringBuilder();

            for (String word : words) {
                String testLine = line + (line.length() > 0 ? " " : "") + word;
                float size = font.getStringWidth(testLine) / 1000 * fontSize;
                if (size > maxWidth) {
                    lines.add(line.toString());
                    line = new StringBuilder(word);
                } else {
                    if (line.length() > 0) line.append(" ");
                    line.append(word);
                }
            }
            lines.add(line.toString());
            lines.add(""); // saut de ligne entre paragraphes
        }

        return lines;
    }

    private static File getFontFile(String fontName) {
        String windowsFonts = System.getenv("WINDIR") + "\\Fonts\\";
        if (fontName == null) fontName = "arial";
        File f = new File(windowsFonts + fontName + ".ttf");
        if (f.exists()) return f;
        return new File(windowsFonts + "arial.ttf");
    }
}
