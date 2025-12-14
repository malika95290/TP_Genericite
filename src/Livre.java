// La classe Livre hérite de la classe Media
public class Livre extends Media implements Empruntable {

    // Champs privés
    private String auteur;
    private int nbPages;

    // Constructeur paramétré
    public Livre(String titre, int anneePublication, String auteur, int nbPages) {
        // On appelle le constructeur de Media (la classe mère)
        super(titre, anneePublication);
        this.auteur = auteur;
        this.nbPages = nbPages;
    }

    public String getAuteur() {
        return auteur;
    }


    // Redéfinition de la méthode abstraite de Media pour afficher description propre à un livre
    @Override
    public String getDescription() {
        return "Livre de " + auteur + ", " + nbPages + " pages.";
    }

    @Override
    public void emprunter() {
        System.out.println("Le livre \"" + getTitre() + "\" a été emprunté.");
    }

}