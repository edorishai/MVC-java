package model;

import java.awt.Color;
import java.io.File;
import java.io.Serializable;

public class DocumentData implements Serializable {
    private static final long serialVersionUID = 1L;

    private String titre;       // Le lien ou titre du document
    private String texte;       // Le texte à afficher dans le PDF
    private String police;      // Nom de la police choisie
    private Color couleur;      // Couleur du texte
    private File image;         // Image choisie par l'utilisateur
    private int imageX;         // Position X de l'image
    private int imageY;         // Position Y de l'image
    private int imageWidth;     // Largeur de l'image
    private int imageHeight;    // Hauteur de l'image

    // Constructeur
    public DocumentData(String titre, String texte, String police, Color couleur,
                        File image, int imageX, int imageY, int imageWidth, int imageHeight) {
        this.titre = titre;
        this.texte = texte;
        this.police = police;
        this.couleur = couleur;
        this.image = image;
        this.imageX = imageX;
        this.imageY = imageY;
        this.imageWidth = imageWidth;
        this.imageHeight = imageHeight;
    }

 // --- Getters & Setters ---
    public String getTitre() { return titre; }
    public String getTexte() { return texte; }
    public String getPolice() { return police; }
    public Color getCouleur() { return couleur; }
    public File getImage() { return image; }
    public int getImageX() { return imageX; }
    public int getImageY() { return imageY; }
    public int getImageWidth() { return imageWidth; }
    public int getImageHeight() { return imageHeight; }

    public void setTitre(String titre) { this.titre = titre; }
    public void setTexte(String texte) { this.texte = texte; }
    public void setPolice(String police) { this.police = police; }
    public void setCouleur(Color couleur) { this.couleur = couleur; }
    public void setImage(File image) { this.image = image; }
}
