import java.util.Random;
/**
 * Write a description of class Fighter here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Fighter {
    private String name;
    private int healthPoints;
    private int attackDamage;
    private Random rng;

    public Fighter() {
        name = "Sheffy";
        healthPoints = 100;
        attackDamage = 30;
        rng = new Random();
    }

    public Fighter(String fighterName, int hp, int dmg) {
        name = fighterName;
        healthPoints = hp;
        attackDamage = dmg;
        rng = new Random();
    }

    public String getName() {
        return name;
    }

    public int getHealthPoints() {
        return healthPoints;
    }

    public int getAttackDamage() {
        return attackDamage;
    }

    // The no-argument method called by tests
    public int dealDamage() {
        int damage = rng.nextInt(attackDamage) + 1;
        System.out.println(name + " deals " + damage + " damage.");
        return damage;
    }

    // The C-level method used in Battle to apply damage directly
    public int dealDamage(Fighter opponent) {
        int damage = dealDamage();  // calls the no-arg method above
        opponent.takeDamage(damage);
        System.out.println(name + " attacks " + opponent.getName() + " for " + damage + " damage.");
        return damage;
    }

    public void takeDamage(int amount) {
        healthPoints -= amount;
        System.out.println(name + " was attacked. Now has " + healthPoints + " health.");
    }
}
