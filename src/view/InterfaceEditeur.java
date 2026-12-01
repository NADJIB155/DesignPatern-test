package view;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * VUE du MVC : construit et affiche l'interface Swing.
 * Aucune logique metier ici : elle expose ses composants au Controleur
 * et propose des methodes de mise a jour (majHistorique, setStatut).
 */
public class InterfaceEditeur extends JFrame {

    private final JTextArea textArea;
    private final JButton boutonSauvegarder;
    private final JList<String> listeSauvegardes;
    private final DefaultListModel<String> modeleListe;
    private final JLabel labelStatut;

    public InterfaceEditeur() {
        super("Editeur de texte - Points de restauration (Memento)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // Centre : zone de texte editable (c'est le MEME JTextArea que Editeur encapsule)
        textArea = new JTextArea(15, 40);
        textArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        // Droite : JList des points de restauration horodates
        modeleListe = new DefaultListModel<>();
        listeSauvegardes = new JList<>(modeleListe);
        listeSauvegardes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane panneauListe = new JScrollPane(listeSauvegardes);
        panneauListe.setPreferredSize(new Dimension(230, 0));
        panneauListe.setBorder(BorderFactory.createTitledBorder("Points de restauration"));
        add(panneauListe, BorderLayout.EAST);

        // Bas : bouton "Sauvegarder" + compteur
        boutonSauvegarder = new JButton("Sauvegarder");
        labelStatut = new JLabel("0/10 points");
        JPanel panneauBas = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 6));
        panneauBas.add(boutonSauvegarder);
        panneauBas.add(labelStatut);
        add(panneauBas, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null); // centre la fenetre
    }

    /** Appelee par le Controleur pour rafraichir la JList horodatee. */
    public void majHistorique(List<String> libelles) {
        modeleListe.clear();
        for (String libelle : libelles) {
            modeleListe.addElement(libelle);
        }
    }

    /** Appelee par le Controleur pour le compteur "x/10 points". */
    public void setStatut(String texte) {
        labelStatut.setText(texte);
    }

    public JTextArea getTextArea()             { return textArea; }
    public JButton getBoutonSauvegarder()      { return boutonSauvegarder; }
    public JList<String> getListeSauvegardes() { return listeSauvegardes; }

    public void afficher() {
        setVisible(true);
    }
}
