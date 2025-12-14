import java.util.Comparator;

public class Comparateurs {

    // Media : année décroissante puis titre
    public static Comparator<Media> mediaParAnneePuisTitre() {
        return Comparator
                .comparing(Media::getAnneePublication)
                .reversed()
                .thenComparing(Media::getTitre);
    }

    // Livre : auteur puis titre
    public static Comparator<Livre> livreParAuteurPuisTitre() {
        return Comparator
                .comparing(Livre::getAuteur)
                .thenComparing(Livre::getTitre);
    }
}
