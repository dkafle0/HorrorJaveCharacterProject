public class Vampire extends HorrorCharacter implements Transformable {
    private boolean batForm = false;

    public Vampire(String name, int health) {
        super(name, health, new Vulnerability[] { Vulnerability.SUNLIGHT, Vulnerability.HOLY_WATER });
    }

    @Override
    public void attack() {
        if (batForm) {
            System.out.println(getName() + " swoops as a bat and scratches.");
        } else {
            System.out.println(getName() + " bites to drain blood.");
        }
    }

    @Override
    public void flee() {
        System.out.println(getName() + " melts into the shadows and flees.");
    }

    @Override
    public void transform() {
        batForm = !batForm;
        System.out.println(getName() + (batForm ? " transforms into bat form."
                : " returns to vampire form."));
    }

    public boolean isBatForm() {
        return batForm;
    }
}
