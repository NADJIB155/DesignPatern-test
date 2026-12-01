package model;

import java.time.LocalDateTime;

/**
 * Entree de l'historique : horodatage + reference OPAQUE au Memento.
 * Les metadonnees (date, description) restent separees de l'etat capture.
 */
public class PointRestauration {

    private final Memento memento;
    private final LocalDateTime horodatage;
    private final String description;

    public PointRestauration(Memento memento, LocalDateTime horodatage, String description) {
        this.memento = memento;
        this.horodatage = horodatage;
        this.description = description;
    }

    Memento getMemento() {
        return memento;
    }

    public LocalDateTime getHorodatage() {
        return horodatage;
    }

    public String getDescription() {
        return description;
    }
}
