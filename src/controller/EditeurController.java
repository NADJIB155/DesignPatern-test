package controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Timer; // ATTENTION : javax.swing (EDT), PAS java.util.Timer !

import model.GestionHistorique;
import model.Memento;
import model.Sauvegardable;
import view.InterfaceEditeur;

/**
 * CONTROLEUR du MVC : branche la Vue sur le Model.
 * BONUS : sauvegarde automatique toutes les 30 secondes via javax.swing.Timer.
 */
public class EditeurController {

    private static final DateTimeFormatter FORMAT_HEURE = DateTimeFormatter.ofPattern("HH:mm:ss");

    /** BONUS : intervalle de sauvegarde automatique = 30 secondes (30000 ms). */
    private static final int INTERVALLE_MS = 30_000;

    private final Sauvegardable document;       // l'Editeur vu via son contrat d'Originator
    private final GestionHistorique historique; // le Gardien vu via son contrat de Caretaker
    private final InterfaceEditeur vue;

    private Timer timer; // cree au premier demarrage, reutilisable ensuite

    public EditeurController(InterfaceEditeur vue, Sauvegardable document, GestionHistorique historique) {
        this.vue = vue;
        this.document = document;
        this.historique = historique;
        brancherEvenements();
        actualiserHistorique();
    }

    /** Attache les ecouteurs de la Vue aux actions du Controleur. */
    private void brancherEvenements() {
        vue.getBoutonSauvegarder().addActionListener(e -> sauvegarder());

        vue.getListeSauvegardes().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int index = vue.getListeSauvegardes().getSelectedIndex();
                if (index >= 0) {
                    restaurer(index);
                    vue.getListeSauvegardes().clearSelection();
                }
            }
        });
    }

    /** Cree un point de restauration a partir de l'etat courant. */
    public void sauvegarder() {
        Memento memento = document.sauvegarder(); // l'Editeur (Originator) cree le Memento...
        historique.ajouter(memento);              // ...le Gardien (Caretaker) le stocke sans le lire
        actualiserHistorique();
    }

    /** Restaure l'etat correspondant au point demande. */
    public void restaurer(int index) {
        try {
            document.restaurer(historique.obtenirMemento(index));
        } catch (IndexOutOfBoundsException ex) {
            System.err.println("Point de restauration introuvable : " + ex.getMessage());
        }
    }

    /** Met a jour la JList horodatee et le compteur "x/10 points". */
    public void actualiserHistorique() {
        List<String> libelles = new ArrayList<>();
        for (int i = 0; i < historique.getNombre(); i++) {
            libelles.add(historique.getDate(i).format(FORMAT_HEURE) + " - " + historique.getDescription(i));
        }
        vue.majHistorique(libelles);
        vue.setStatut(historique.getNombre() + "/" + historique.getLimite() + " points");
    }

    // ==================== BONUS : sauvegarde automatique ====================

    /**
     * Demarre la sauvegarde automatique : toutes les 30 s, sauvegarder()
     * est appele sur l'EDT (thread de l'interface) -> mises a jour Swing securisees.
     */
    public void demarrerSauvegardeAuto() {
        if (timer == null) {
            timer = new Timer(INTERVALLE_MS, e -> {
                sauvegarder();
                System.out.println("[AUTO] point cree a " + LocalDateTime.now().format(FORMAT_HEURE));
            });
        }
        if (!timer.isRunning()) {
            timer.start();
            System.out.println("[AUTO] sauvegarde automatique activee (toutes les 30 s)");
        }
    }

    /** Arrete la sauvegarde automatique. */
    public void arreterSauvegardeAuto() {
        if (timer != null && timer.isRunning()) {
            timer.stop();
            System.out.println("[AUTO] sauvegarde automatique arretee");
        }
    }

    /** Etat courant de la sauvegarde automatique (utile pour une future case a cocher). */
    public boolean isSauvegardeAutoActivee() {
        return timer != null && timer.isRunning();
    }
}
