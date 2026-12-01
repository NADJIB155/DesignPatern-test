package model;

/**
 * Interface "etroite" (narrow interface) du pattern Memento.
 * Volontairement VIDE : quiconque manipule un Memento via cette interface
 * (le Gardien) ne peut rien lire de son contenu, meme s'il le voulait.
 */
public interface Memento {
    // vide volontairement - justifier dans le rapport (Q2)
}
