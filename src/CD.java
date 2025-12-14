// La classe CD hérite de Media
public class CD extends Media implements Empruntable {

    // Champs privés
    private String artiste;
    private int duree; // durée en minutes

    // Constructeur paramétré
    public CD(String titre, int anneePublication, String artiste, int duree) {
        super(titre, anneePublication); // Appel du constructeur de Media (classe mère)
        this.artiste = artiste;
        this.duree = duree;
    }

    // Redéfinition de la méthode abstraite getDescription()
    @Override
    public String getDescription() {
        return "CD de " + artiste + ", durée : " + duree + " min.";
    }

    @Override
    public void emprunter() {
        System.out.println("Le CD \"" + getTitre() + "\" a été emprunté.");
    }
}
