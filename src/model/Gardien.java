package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * CARETAKER : stocke les mementos sans jamais acceder a leur contenu.
 */
public class Gardien implements GestionHistorique {

    private static final int LIMITE = 10;

    private final List<PointRestauration> historique = new ArrayList<>();
    private int compteur = 0;

    @Override
    public void ajouter(Memento memento) {
        historique.add(new PointRestauration(
                memento, LocalDateTime.now(), "Point n" + (++compteur)));
        if (historique.size() > LIMITE) {
            supprimerAncien();
        }
    }

    private void supprimerAncien() {
        historique.remove(0);
    }

    @Override
    public Memento obtenirMemento(int index) {
        verifierIndex(index);
        return historique.get(index).getMemento();
    }

    @Override
    public LocalDateTime getDate(int index) {
        verifierIndex(index);
        return historique.get(index).getHorodatage();
    }

    public String getDateFormatee(int index) {
        return getDate(index).format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }

    public String getDescription(int index) {
        verifierIndex(index);
        return historique.get(index).getDescription();
    }

    public int getLimite() {
        return LIMITE;
    }

    @Override
    public int getNombre() {
        return historique.size();
    }

    private void verifierIndex(int index) {
        if (index < 0 || index >= historique.size()) {
            throw new IndexOutOfBoundsException("Index invalide : " + index);
        }
    }
}
