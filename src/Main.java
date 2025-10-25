public class Main {
    public static void main(String[] args) {

        System.out.println("Ninja Test");
        Ninja[] team = new Ninja[3]; // arrays i stedet for ArrayList i denne lektion
        team[0] = new Ninja("Kai");
        team[1] = new FireNinja("Ember");
        team[2] = new IceNinja("Frost");

        for (Ninja n : team) {
            n.attack(); // polymorfi: kalder korrekt override i runtime

        }
    }
}