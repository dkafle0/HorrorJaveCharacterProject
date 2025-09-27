public abstract class HorrorCharacter {
    protected String name;
    protected int health;
    protected Vulnerability[] vulnerabilities;

    public HorrorCharacter(String name, int health, Vulnerability[] vulnerabilities) {
        this.name = name;
        this.health = health;
        this.vulnerabilities = vulnerabilities == null ? new Vulnerability[0] : vulnerabilities.clone();
    }

    // Abstract methods to be implemented by subclasses
    public abstract void attack();
    public abstract void flee();

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public Vulnerability[] getVulnerabilities() {
        return vulnerabilities.clone();
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHealth(int health) {
        this.health = Math.max(0, health); // ensure non-negative
    }

    public void setVulnerabilities(Vulnerability[] vulnerabilities) {
        this.vulnerabilities = vulnerabilities == null ? new Vulnerability[0] : vulnerabilities.clone();
    }

    // Other methods
    public void takeDamage(int dmg) {
        health = Math.max(0, health - dmg);
        System.out.printf("%s takes %d damage (health=%d)%n", name, dmg, health);
    }

    @Override
    public String toString() {
        return name + " (health=" + health + ")";
    }
}
