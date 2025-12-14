import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;

// Classe utilitaire contenant des méthodes génériques
public class Utils {

    // 1) Méthode générique pour afficher une liste
    // <T> signifie que la méthode fonctionne avec n'importe quel type
    public static <T> void afficherListe(List<T> liste) {
        for (T element : liste) {
            // toString() est appelé automatiquement
            System.out.println(element);
        }
    }

    // 2) Méthode générique pour filtrer une liste avec un critère
    public static <T> List<T> filtrer(List<T> liste, Predicate<T> critere) {
        List<T> resultat = new ArrayList<>();

        for (T element : liste) {
            // test() retourne true ou false selon le critère
            if (critere.test(element)) {
                resultat.add(element);
            }
        }

        return resultat;
    }

    public static <T> void copierCollection(Collection<T> source, Collection<T> destination) {
        // On copie chaque élément dans la destination
        for (T element : source) {
            destination.add(element);
        }
    }
}
