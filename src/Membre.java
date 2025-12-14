import java.util.ArrayList;
import java.util.List;

// Classe Membre qui représente une personne pouvant emprunter des médias
public class Membre {

    // Champs privés
    private String nom;
    private int id;
    private List<Media> mediasEmpruntes;

    // Constructeur paramétré
    public Membre(String nom, int id) {
        this.nom = nom;
        this.id = id;
        // On initialise la liste pour éviter les erreurs
        this.mediasEmpruntes = new ArrayList<>();
    }

    // Getter pour le nom
    public String getNom() {
        return nom;
    }

    // Getter pour l'id
    public int getId() {
        return id;
    }

    // Ajoute un media à la liste d'emprunts
    public void emprunterMedia(Media media) {
        mediasEmpruntes.add(media);
    }

    // toString pour afficher un membre simplement
    @Override
    public String toString() {
        return "Membre {" + nom + ", " + id + "}";
    }
}
