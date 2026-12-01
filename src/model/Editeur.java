package model;

import javax.swing.JTextArea;

/**
 * ORIGINATOR du pattern Memento.
 * Seule classe autorisee a creer un memento et a relire son contenu,
 * grace a sa classe interne privee MementoTexte.
 */
public class Editeur extends Document implements Sauvegardable {

    private final JTextArea zoneTexte;

    public Editeur(JTextArea zoneTexte) {
        this.zoneTexte = zoneTexte;
    }

    @Override
    public Memento sauvegarder() {
        this.contenu = zoneTexte.getText();
        this.positionCurseur = zoneTexte.getCaretPosition();
        return new MementoTexte(contenu, positionCurseur);
    }

    @Override
    public void restaurer(Memento memento) {
        if (!(memento instanceof MementoTexte)) {
            throw new IllegalArgumentException("Memento inconnu : " + memento);
        }
        MementoTexte snapshot = (MementoTexte) memento;
        this.contenu = snapshot.contenu;
        this.positionCurseur = snapshot.positionCurseur;
        zoneTexte.setText(snapshot.contenu);
        zoneTexte.setCaretPosition(snapshot.positionCurseur);
    }

    @Override
    public String getTypeDocument() {
        return "TEXTE";
    }

    /**
     * Classe interne PRIVEE et IMMUTABLE (champs final, pas d'accesseurs).
     * Visible uniquement de Editeur -> le Gardien ne peut ni la nommer, ni la lire.
     */
    private final class MementoTexte implements Memento {
        private final String contenu;
        private final int positionCurseur;

        private MementoTexte(String contenu, int positionCurseur) {
            this.contenu = contenu;
            this.positionCurseur = positionCurseur;
        }
    }
}
