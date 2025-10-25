public class IceNinja extends Ninja {
    public IceNinja(String name) {
        super(name);
    }

    @Override
    public void attack() {

        System.out.println(getName() + " fryser fjenden");
    }
}
