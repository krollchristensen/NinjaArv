// Subklasser med overriding
public class FireNinja extends Ninja {
    public FireNinja(String name) {
        super(name);
    }

    @Override
    public void attack() {
        // Vi bruger overridden adfærd i stedet for super.attack()
        System.out.println(getName() + " kaster ildkugle");
    }
}
