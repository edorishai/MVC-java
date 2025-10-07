package Controler;

import model.DocumentData;
import com.google.zxing.WriterException;
import java.io.IOException;
import java.io.*;

public class PdfController {

    /**
     * Génère un PDF avec QR code, texte, couleur, police et image à partir des données du DocumentData.
     */
	
    public void sauvegarderProjet(DocumentData docData, File fichier) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fichier))) {
            oos.writeObject(docData);
        }
    }

    /** Charge un projet depuis un fichier .dat */
    public DocumentData chargerProjet(File fichier) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichier))) {
            return (DocumentData) ois.readObject();
        }
    }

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
