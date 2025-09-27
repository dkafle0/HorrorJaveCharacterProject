import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        HorrorCharacter v = new Vampire("Drake", 80);
        HorrorCharacter z = new Zombie("Crawler", 40);
        HorrorCharacter w = new Werewolf("Lycaon", 100);

        // Put all characters in a list typed to the base class
        List<HorrorCharacter> monsters = new ArrayList<>();
        monsters.add(v);
        monsters.add(z);
        monsters.add(w);

        System.out.println("== Basic attacks via inheritance polymorphism ==");
        for (HorrorCharacter m : monsters) {
            System.out.println(m);
            m.attack();   // runtime dispatch -> subclass implementation
        }

        System.out.println("\n== Transformables (interface polymorphism) ==");
        // Use interface-based polymorphism: treat transformable creatures uniformly
        List<Transformable> shifters = new ArrayList<>();
        for (HorrorCharacter m : monsters) {
            if (m instanceof Transformable) {
                shifters.add((Transformable) m);
            }
        }
        for (Transformable t : shifters) {
            t.transform();
        }

        System.out.println("\n== Attacks after transform ==");
        for (HorrorCharacter m : monsters) m.attack();

        System.out.println("\n== Simple interaction: Vampire attacks Zombie ==");
        // cast to concrete type to demonstrate damage (optional)
        ((Vampire) v).attack();
        z.takeDamage(10);

        System.out.println("\n== Final healths ==");
        for (HorrorCharacter m : monsters) System.out.println(m);
    }
}
