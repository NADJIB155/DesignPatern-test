package model;

/**
 * Etat courant d'un document. Ne contient aucun composant Swing :
 * Editeur fera le pont avec le JTextArea (voir sauvegarder/restaurer).
 */
public abstract class Document {

    protected String contenu = "";
    protected int positionCurseur = 0;

    public String getContenu() {
        return contenu;
    }

    public abstract String getTypeDocument();
}
