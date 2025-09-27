public class Zombie extends HorrorCharacter {
    public Zombie(String name, int health) {
        super(name, health, new Vulnerability[] { Vulnerability.FIRE });
    }

    @Override
    public void attack() {
        System.out.println(name + " lunges with a bite.");
    }

    @Override
    public void flee() {
        System.out.println(name + " shambles away slowly.");
    }
}
