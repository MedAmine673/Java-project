package ecole;

public class Matiere {
    private int id;
    private String nom;
    private Enseignant enseignant;

    // Constructeurs
    public Matiere() {}

    public Matiere(int id, String nom, Enseignant enseignant) {
        this.id = id;
        this.nom = nom;
        this.enseignant = enseignant;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public void setEnseignant(Enseignant enseignant) {
        this.enseignant = enseignant;
    }

    // Méthode toString()
    @Override
    public String toString() {
        return "Matiere{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", enseignant=" + enseignant +
                '}';
    }
}
