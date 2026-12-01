package model;

import java.time.LocalDateTime;

/**
 * Contrat de l'historique vu par le Controleur.
 * Aucune methode ne permet d'acceder au contenu d'un Memento (opacite preservee).
 * NB : supprimerAncien() n'y figure pas - politique interne PRIVEE du Gardien.
 */
public interface GestionHistorique {
    void ajouter(Memento memento);
    Memento obtenirMemento(int index);
    LocalDateTime getDate(int index);
    String getDescription(int index);
    int getNombre();
    int getLimite();
}
