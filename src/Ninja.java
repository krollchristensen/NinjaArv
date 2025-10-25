// Superklasse
public class Ninja {
    protected String name; // protected så subklasser kan tilgå det

    public Ninja(String name) {
        this.name = name;
    }

    public void attack() {
        System.out.println(name + " slår med basiskunster");
    }

    public String getName() {
        return name;
    }
}
