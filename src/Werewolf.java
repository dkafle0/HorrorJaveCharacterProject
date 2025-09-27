public class Werewolf extends HorrorCharacter implements Transformable {
    private boolean wolfForm = false;

    public Werewolf(String name, int health) {
        super(name, health, new Vulnerability[] { Vulnerability.SILVER });
    }

    @Override
    public void attack() {
        if (wolfForm) {
            System.out.println(name + " pounces and mauls ferociously.");
        } else {
            System.out.println(name + " attacks clumsily as a human.");
        }
    }

    @Override
    public void flee() {
        System.out.println(name + " runs into the woods.");
    }

    @Override
    public void transform() {
        wolfForm = !wolfForm;
        System.out.println(name + (wolfForm ? " becomes wolf." : " returns to human."));
    }
}
