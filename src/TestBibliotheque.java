import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

// Classe de test pour la bibliothèque
public class TestBibliotheque {

    public static void main(String[] args) {

        // 1) Liste de tous les médias disponibles
        List<Media> mediasDisponibles = new ArrayList<>();

        // On crée quelques livres
        Livre livre1 = new Livre("Le Seigneur des Anneaux", 1954, "J.R.R. Tolkien", 1200);
        Livre livre2 = new Livre("Harry Potter", 1997, "J.K. Rowling", 500);
        Livre livre3 = new Livre("Clean Code", 2008, "Robert Martin", 450);
        Livre livre4 = new Livre("Effective Java", 2018, "Joshua Bloch", 416);
        Livre livre5 = new Livre("Java Concurrency in Practice", 2006, "Brian Goetz", 432);
        Livre livre6 = new Livre("Design Patterns", 1994, "Erich Gamma", 395);
        Livre livre7 = new Livre("Refactoring", 1999, "Martin Fowler", 460);
        Livre livre8 = new Livre("L'Étranger", 1942, "Albert Camus", 185);
        Livre livre9 = new Livre("1984", 1949, "George Orwell", 328);
        Livre livre10 = new Livre("Le Petit Prince", 1943, "Antoine de Saint-Exupéry", 96);
        Livre livre11 = new Livre("Sapiens", 2011, "Yuval Noah Harari", 512);
        Livre livre12 = new Livre("Inferno", 2013, "Dan Brown", 620);

        // On crée quelques CD
        CD cd1 = new CD("Thriller", 1982, "Michael Jackson", 42);
        CD cd2 = new CD("Random Access Memories", 2013, "Daft Punk", 74);
        CD cd3 = new CD("Back in Black", 1980, "AC/DC", 41);
        CD cd4 = new CD("The Dark Side of the Moon", 1973, "Pink Floyd", 43);
        CD cd5 = new CD("Abbey Road", 1969, "The Beatles", 47);
        CD cd6 = new CD("Future Nostalgia", 2020, "Dua Lipa", 37);
        CD cd7 = new CD("25", 2015, "Adele", 48);

        // On ajoute tous les médias dans la liste
        mediasDisponibles.add(livre1);
        mediasDisponibles.add(livre2);
        mediasDisponibles.add(cd1);
        mediasDisponibles.add(cd2);
        mediasDisponibles.add(livre3);
        mediasDisponibles.add(livre4);
        mediasDisponibles.add(livre5);
        mediasDisponibles.add(livre6);
        mediasDisponibles.add(livre7);
        mediasDisponibles.add(livre8);
        mediasDisponibles.add(livre9);
        mediasDisponibles.add(livre10);
        mediasDisponibles.add(livre11);
        mediasDisponibles.add(livre12);

        mediasDisponibles.add(cd3);
        mediasDisponibles.add(cd4);
        mediasDisponibles.add(cd5);
        mediasDisponibles.add(cd6);
        mediasDisponibles.add(cd7);

        // 2) Set de membres (évite les doublons)
        Set<Membre> membres = new HashSet<>();

        Membre membre1 = new Membre("Alice", 1);
        Membre membre2 = new Membre("Bob", 2);

        membres.add(membre1);
        membres.add(membre2);

        // 3) Map qui associe chaque membre à la liste de ses emprunts
        Map<Membre, List<Media>> emprunts = new HashMap<>();

        // Au début, personne n'a encore emprunté
        emprunts.put(membre1, new ArrayList<>());
        emprunts.put(membre2, new ArrayList<>());

        // --- TESTS D'EMPRUNT ---

        // Alice emprunte "Le Seigneur des Anneaux" et "Thriller"
        emprunterMediaPourMembre(membre1, livre1, mediasDisponibles, emprunts);
        emprunterMediaPourMembre(membre1, cd1, mediasDisponibles, emprunts);

        // Bob emprunte "Harry Potter"
        emprunterMediaPourMembre(membre2, livre2, mediasDisponibles, emprunts);

        // --- AFFICHAGE DES RÉSULTATS ---

        System.out.println("=== Médias encore disponibles ===");
        for (Media media : mediasDisponibles) {
            System.out.println(media + " -> " + media.getDescription());
        }

        System.out.println("\n=== Emprunts par membre (via la Map) ===");
        for (Membre membre : emprunts.keySet()) {
            System.out.println(membre + " a emprunté :");
            List<Media> mediasDuMembre = emprunts.get(membre);
            if (mediasDuMembre.isEmpty()) {
                System.out.println("  Aucun média");
            } else {
                for (Media media : mediasDuMembre) {
                    System.out.println("  - " + media + " -> " + media.getDescription());
                }
            }
        }

        // Filtrage des médias publiés après 2010
        List<Media> mediasRecents = Utils.filtrer(
                mediasDisponibles,
                media -> media.getAnneePublication() > 2010
        );

        System.out.println("=== Médias publiés après 2010 ===");
        Utils.afficherListe(mediasRecents);

        // Conversion du Set en List
        List<Membre> listeMembres = new ArrayList<>(membres);

        // Filtrage des membres dont le nom commence par "A"
        List<Membre> membresAvecA = Utils.filtrer(
                listeMembres,
                membre -> membre.getNom().startsWith("A")
        );

        System.out.println("=== Membres dont le nom commence par A ===");
        Utils.afficherListe(membresAvecA);

        System.out.println("=== Médias avant tri ===");
        Utils.afficherListe(mediasDisponibles);

        // Tri avec le comparateur Media
        mediasDisponibles.sort(Comparateurs.mediaParAnneePuisTitre());

        System.out.println("\n=== Médias triés par année décroissante puis titre ===");
        Utils.afficherListe(mediasDisponibles);

        // Récupération des livres depuis la liste de médias
        List<Livre> livres = new ArrayList<>();

        for (Media media : mediasDisponibles) {
            if (media instanceof Livre) {
                livres.add((Livre) media);
            }
        }

        // Tri des livres par auteur puis titre
        livres.sort(Comparateurs.livreParAuteurPuisTitre());

        System.out.println("\n=== Livres triés (avec auteur affiché) ===");
        for (Livre l : livres) {
            System.out.println(l.getAuteur() + " - " + l);
        }

        // Récupérer tous les médias empruntés sans doublons
        Set<Media> mediasEmpruntesSansDoublons = new HashSet<>();

        for (Membre membre : emprunts.keySet()) {
            List<Media> liste = emprunts.get(membre);
            if (liste != null) {
                mediasEmpruntesSansDoublons.addAll(liste);
            }
        }

        System.out.println("\n=== Médias empruntés (sans doublons) ===");
        for (Media media : mediasEmpruntesSansDoublons) {
            System.out.println(media + " -> " + media.getDescription());
        }

        //Filtrage polymorphe : ne garder que les Livre
        List<Media> seulementLivresMedia = Utils.filtrer(
                mediasDisponibles,
                m -> m instanceof Livre
        );

        System.out.println("\n=== Médias qui sont des Livre (liste de Media) ===");
        Utils.afficherListe(seulementLivresMedia);

        List<Media> copie = new ArrayList<>();
        Utils.copierCollection(mediasDisponibles, copie);

        System.out.println("\n=== Copie de mediasDisponibles ===");
        Utils.afficherListe(copie);

        System.out.println("\n=== Test du polymorphisme avec afficherDetails() ===");
        for (Media media : mediasDisponibles) {
            System.out.print(media + " : ");
            media.afficherDetails();
        }

        System.out.println("\n=== Test de l'interface Empruntable ===");
        for (Media media : mediasDisponibles) {
            if (media instanceof Empruntable) {
                ((Empruntable) media).emprunter();
            }
        }

    }

    /**
     * Méthode utilitaire pour gérer un emprunt :
     * - On enlève le média des disponibles
     * - On ajoute le média dans la liste d'emprunts du membre (Map)
     * - On appelle aussi membre.emprunterMedia(...) pour remplir sa propre liste
     */
    private static void emprunterMediaPourMembre(Membre membre,
                                                 Media media,
                                                 List<Media> mediasDisponibles,
                                                 Map<Membre, List<Media>> emprunts) {

        // Vérifie que le média est disponible
        if (mediasDisponibles.contains(media)) {
            // On enlève le média de la liste des disponibles
            mediasDisponibles.remove(media);

            // On ajoute le média dans la liste d'emprunts dans la Map
            List<Media> listePourMembre = emprunts.get(membre);
            if (listePourMembre == null) {
                // Si le membre n'est pas encore dans la Map (par sécurité)
                listePourMembre = new ArrayList<>();
                emprunts.put(membre, listePourMembre);
            }
            listePourMembre.add(media);

            // On utilise aussi la méthode du Membre (pour sa propre liste interne)
            membre.emprunterMedia(media);

            System.out.println(membre.getNom() + " a emprunté : " + media.getTitre());
        } else {
            System.out.println("Le média \"" + media.getTitre() + "\" n'est plus disponible.");
        }
    }
}
