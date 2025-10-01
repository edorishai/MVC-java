package Controler;

import model.DocumentData;
import com.google.zxing.WriterException;
import java.io.IOException;

public class PdfController {

    /**
     * Génère un PDF avec QR code, texte, couleur, police et image à partir des données du DocumentData.
     */
    public void genererPdf(DocumentData docData) throws IOException, WriterException {
        // On peut définir le chemin de sauvegarde dans le dossier Téléchargements de l'utilisateur
        String home = System.getProperty("user.home");
        String chemin = home + "\\Downloads\\document.pdf";

        // Appel de la méthode du générateur PDF avec toutes les informations
        PdfGenerator.createPdfWithQr(
                chemin,
                docData.getTitre(),       // titre ou lien pour le QR code
                docData.getTexte(),       // texte à afficher
                docData.getTitre(),       // données à encoder dans le QR code (ici titre)
                docData.getPolice(),      // police choisie
                docData.getCouleur(),     // couleur choisie
                docData.getImage(),       // image choisie
                docData.getImageX(),      // position X de l'image
                docData.getImageY(),      // position Y de l'image
                docData.getImageWidth(),  // largeur de l'image
                docData.getImageHeight()  // hauteur de l'image
        );
    }
}
