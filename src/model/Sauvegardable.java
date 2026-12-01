package model;

/**
 * Contrat des objets capables de creer/restaurer des points de restauration.
 * Le Controleur dependra de cette abstraction, pas de Editeur directement.
 */
public interface Sauvegardable {
    Memento sauvegarder();
    void restaurer(Memento memento);
}
