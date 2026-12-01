import javax.swing.SwingUtilities;

import controller.EditeurController;
import model.Editeur;
import model.Gardien;
import view.InterfaceEditeur;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            InterfaceEditeur vue = new InterfaceEditeur();
            Editeur editeur = new Editeur(vue.getTextArea());
            Gardien gardien = new Gardien();

            EditeurController controleur = new EditeurController(vue, editeur, gardien);
            controleur.demarrerSauvegardeAuto(); // BONUS : un point toutes les 30 s

            vue.afficher();
        });
    }
}
