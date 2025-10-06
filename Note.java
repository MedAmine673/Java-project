package ecole;

public class Note {
    private int id;
    private Etudiant etudiant;
    private Matiere matiere;
    private double valeur;

    // Constructeurs
    public Note() {}

    public Note(int id, Etudiant etudiant, Matiere matiere, double valeur) {
        this.id = id;
        this.etudiant = etudiant;
        this.matiere = matiere;
        this.valeur = valeur;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public Matiere getMatiere() {
        return matiere;
    }

    public void setMatiere(Matiere matiere) {
        this.matiere = matiere;
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        this.valeur = valeur;
    }

    // Méthode toString()
    @Override
    public String toString() {
        return "Note{" +
                "id=" + id +
                ", etudiant=" + etudiant +
                ", matiere=" + matiere +
                ", valeur=" + valeur +
                '}';
    }
}

