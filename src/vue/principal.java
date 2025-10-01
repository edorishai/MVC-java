package vue;

import com.google.zxing.WriterException;
import Controler.PdfController;
import model.DocumentData;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class principal extends JFrame {

    private JPanel contentPane;
    private JTextField textField;   // texte
    private JTextField textField_1; // lien
    private JComboBox<String> policeCombo;
    private Color selectedColor = Color.BLACK;
    private File selectedImage = null;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                principal frame = new principal();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public principal() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 600);
        contentPane = new JPanel();
        contentPane.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Champs texte et lien
        textField_1 = new JTextField();
        textField_1.setBounds(100, 38, 250, 25);
        contentPane.add(textField_1);

        textField = new JTextField();
        textField.setBounds(100, 80, 250, 25);
        contentPane.add(textField);

        JLabel lblLien = new JLabel("Lien :");
        lblLien.setBounds(28, 38, 70, 25);
        contentPane.add(lblLien);

        JLabel lblTexte = new JLabel("Texte :");
        lblTexte.setBounds(28, 80, 70, 25);
        contentPane.add(lblTexte);

        // Choix de police
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        String[] fonts = ge.getAvailableFontFamilyNames();
        policeCombo = new JComboBox<>(fonts);
        policeCombo.setBounds(100, 120, 200, 25);
        contentPane.add(policeCombo);

        JLabel lblPolice = new JLabel("Police :");
        lblPolice.setBounds(28, 120, 70, 25);
        contentPane.add(lblPolice);

        // Choix de couleur
        JButton couleurButton = new JButton("Choisir couleur");
        couleurButton.setBounds(100, 160, 200, 25);
        contentPane.add(couleurButton);

        couleurButton.addActionListener(e -> {
            Color couleur = JColorChooser.showDialog(this, "Choisir une couleur", selectedColor);
            if (couleur != null) {
                selectedColor = couleur;
            }
        });

        // Choix de l'image
        JButton imageButton = new JButton("Choisir image");
        imageButton.setBounds(100, 200, 200, 25);
        contentPane.add(imageButton);

        imageButton.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            int result = fc.showOpenDialog(this);
            if(result == JFileChooser.APPROVE_OPTION) {
                selectedImage = fc.getSelectedFile();
                JOptionPane.showMessageDialog(this, "Image sélectionnée : " + selectedImage.getName());
            }
        });

        // Coordonnées et taille image
        JLabel lblX = new JLabel("X :");
        lblX.setBounds(28, 240, 30, 25);
        contentPane.add(lblX);
        JTextField xField = new JTextField("50");
        xField.setBounds(60, 240, 50, 25);
        contentPane.add(xField);

        JLabel lblY = new JLabel("Y :");
        lblY.setBounds(120, 240, 30, 25);
        contentPane.add(lblY);
        JTextField yField = new JTextField("500");
        yField.setBounds(150, 240, 50, 25);
        contentPane.add(yField);

        JLabel lblWidth = new JLabel("Largeur :");
        lblWidth.setBounds(220, 240, 60, 25);
        contentPane.add(lblWidth);
        JTextField widthField = new JTextField("100");
        widthField.setBounds(280, 240, 50, 25);
        contentPane.add(widthField);

        JLabel lblHeight = new JLabel("Hauteur :");
        lblHeight.setBounds(350, 240, 60, 25);
        contentPane.add(lblHeight);
        JTextField heightField = new JTextField("100");
        heightField.setBounds(410, 240, 50, 25);
        contentPane.add(heightField);

        // Bouton Valider pour générer le PDF
        JButton validerButton = new JButton("Générer PDF");
        validerButton.setBounds(150, 500, 200, 30);
        contentPane.add(validerButton);

        validerButton.addActionListener(e -> {
            try {
                String texte = textField.getText();
                String lien = textField_1.getText();
                String policeChoisie = (String) policeCombo.getSelectedItem();
                Color couleurChoisie = selectedColor;
                File imageChoisie = selectedImage;
                int imgX = Integer.parseInt(xField.getText());
                int imgY = Integer.parseInt(yField.getText());
                int imgW = Integer.parseInt(widthField.getText());
                int imgH = Integer.parseInt(heightField.getText());

                DocumentData docData = new DocumentData(
                        lien, texte, policeChoisie, couleurChoisie,
                        imageChoisie, imgX, imgY, imgW, imgH
                );

                PdfController pdfCtrl = new PdfController();
                pdfCtrl.genererPdf(docData);
                JOptionPane.showMessageDialog(this, "PDF généré dans Téléchargements !");
            } catch (IOException | WriterException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erreur lors de la génération du PDF : " + ex.getMessage());
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Coordonnées ou taille de l'image incorrectes !");
            }
        });
    }
}
