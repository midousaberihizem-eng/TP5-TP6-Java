package heritage;

public class Adulte extends Personne implements Identifiable {
    private String profession;

    public Adulte(String nom, int age, String profession) {
        this(nom, age, "", profession);
    }

    public Adulte(String nom, int age, String telephone, String profession) {
        super(nom, age, telephone);
        this.profession = profession;
    }

    public String getProfession() { return profession; }
    public void setProfession(String profession) { this.profession = profession; }

    @Override
    public void afficherIdentite() {
        System.out.println("Adulte : " + getNom());
    }

    @Override
    public String toString() {
        return super.toString() + ", profession : " + profession;
    }
}
