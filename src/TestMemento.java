import java.lang.reflect.Modifier;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import javax.swing.JTextArea;

import model.Editeur;
import model.Gardien;
import model.Memento;

/**
 * Suite de tests du pattern Memento (sans GUI).
 * Excecution : java -cp out TestMemento
 */
public class TestMemento {

    private static int reussis = 0;
    private static int echoues = 0;

    public static void main(String[] args) {
        System.out.println("===== TESTS DU MODEL (pattern Memento) =====\n");

        testRestaurationTexteEtCurseur();
        testLimiteDixEtFIFO();
        testHorodatages();
        testOpaciteMemento();

        System.out.println("\n===== RESULTAT : " + reussis + " reussis, "
                + echoues + " echoues =====");
        if (echoues > 0) System.exit(1);
    }

    private static void verifier(boolean condition, String nomTest) {
        if (condition) { reussis++; System.out.println("[OK]    " + nomTest); }
        else           { echoues++; System.out.println("[ECHEC] " + nomTest); }
    }

    private static void testRestaurationTexteEtCurseur() {
        System.out.println("--- Test 1 : restauration du texte ET du curseur ---");
        JTextArea zone = new JTextArea();
        Editeur editeur = new Editeur(zone);
        Gardien gardien = new Gardien();

        zone.setText("Version 1");
        zone.setCaretPosition(4);
        gardien.ajouter(editeur.sauvegarder()); // index 0

        zone.setText("Version 2 - beaucoup plus longue");
        zone.setCaretPosition(20);
        gardien.ajouter(editeur.sauvegarder()); // index 1

        editeur.restaurer(gardien.obtenirMemento(0));
        verifier("Version 1".equals(zone.getText()), "le texte est restaure");
        verifier(zone.getCaretPosition() == 4, "la position du curseur est restauree (4)");

        editeur.restaurer(gardien.obtenirMemento(0));
        verifier("Version 1".equals(zone.getText()),
                "restauration reproductible (le Memento est immuable)");
    }

    private static void testLimiteDixEtFIFO() {
        System.out.println("--- Test 2 : limite de 10 et eviction FIFO ---");
        JTextArea zone = new JTextArea();
        Editeur editeur = new Editeur(zone);
        Gardien gardien = new Gardien();

        for (int i = 1; i <= 12; i++) {
            zone.setText("Version " + i);
            zone.setCaretPosition(zone.getText().length()); // curseur a la fin
            gardien.ajouter(editeur.sauvegarder());
        }

        verifier(gardien.getNombre() == 10, "l'historique est limite a 10 points");
        verifier(gardien.getLimite() == 10, "la constante LIMITE vaut 10");

        editeur.restaurer(gardien.obtenirMemento(0));
        verifier("Version 3".equals(zone.getText())
                && zone.getCaretPosition() == "Version 3".length(),
                "le point le plus ancien conserve est la Version 3 (FIFO) + curseur");

        editeur.restaurer(gardien.obtenirMemento(9));
        verifier("Version 12".equals(zone.getText())
                && zone.getCaretPosition() == "Version 12".length(),
                "le dernier point conserve est la Version 12 + curseur");
    }

    private static void testHorodatages() {
        System.out.println("--- Test 3 : horodatage des points de restauration ---");
        JTextArea zone = new JTextArea();
        Editeur editeur = new Editeur(zone);
        Gardien gardien = new Gardien();

        LocalDateTime debut = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);
        zone.setText("A"); gardien.ajouter(editeur.sauvegarder());
        zone.setText("B"); gardien.ajouter(editeur.sauvegarder());
        LocalDateTime fin = LocalDateTime.now();

        verifier(!gardien.getDate(0).isBefore(debut) && !gardien.getDate(0).isAfter(fin),
                "la date du point 1 est bien l'horodatage de la sauvegarde");
        verifier(!gardien.getDate(0).isAfter(gardien.getDate(1)),
                "les dates sont dans l'ordre chronologique");
        verifier(gardien.getDateFormatee(0).length() == 8,
                "le format HH:mm:ss est applique (8 caracteres)");
        verifier(gardien.getDescription(0).startsWith("Point"),
                "chaque point porte une description");
    }

    private static void testOpaciteMemento() {
        System.out.println("--- Test 4 : opacite du Memento vis-a-vis du Gardien ---");
        verifier(Memento.class.getDeclaredMethods().length == 0,
                "l'interface Memento est vide : aucune methode de lecture n'existe");
        verifier(Memento.class.getMethods().length == 0,
                "aucune methode publique accessible non plus");

        Class<?> interne = Arrays.stream(Editeur.class.getDeclaredClasses())
                .filter(c -> c.getSimpleName().equals("MementoTexte"))
                .findFirst().orElse(null);
        verifier(interne != null, "MementoTexte est bien une classe imbriquee de Editeur");
        if (interne != null) {
            verifier(Modifier.isPrivate(interne.getModifiers()),
                    "MementoTexte est PRIVEE : le Gardien ne peut meme pas la nommer");
            verifier(Arrays.stream(interne.getDeclaredFields())
                            .allMatch(f -> Modifier.isPrivate(f.getModifiers())),
                    "tous les champs du Memento sont PRIVES");
        }
    }
}
