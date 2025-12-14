public abstract class Media {

    private String titre;
    private int anneePublication;

    // Constructeur par défaut
    public Media() {
        this.titre = "";
        this.anneePublication = 0;
    }

    // Constructeur avec paramètres
    public Media(String titre, int anneePublication) {
        this.titre = titre;
        this.anneePublication = anneePublication;
    }

    // Getter pour le titre
    public String getTitre() {
        return titre;
    }

    // Getter pour l'année
    public int getAnneePublication() {
        return anneePublication;
    }

    // Méthode abstraite
    public abstract String getDescription();

    // Affiche le titre et l'année du média
    @Override
    public String toString() {
        return titre + " (" + anneePublication + ")";
    }

    // Méthode non abstraite qui utilise le polymorphisme
    public void afficherDetails() {
        System.out.println(getDescription());
    }

}
