import java.util.Random;
/**
 * Write a description of class Fighter here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Fighter {
    // Instance variables
    private String name;
    private int healthPoints;
    private int attackDamage;
    private Random rng;
    // Default constructor
    public Fighter() {
        name = "Sheffy";
        healthPoints = 100;
        attackDamage = 30;
        rng = new Random();
    }
    // Parameterized constructor
    public Fighter(String fighterName, int hp, int dmg) {
        name = fighterName;
        healthPoints = hp;
        attackDamage = dmg;
        rng = new Random();
    }
    // Getter methods
    public String getName() {
        return name;
    }

    public int getHealthPoints() {
        return healthPoints;
    }

    public int getAttackDamage() {
        return attackDamage;
    }
    // Deal random damage to opponent
    public int dealDamage(Fighter opponent) {
        int damage = rng.nextInt(attackDamage) + 1; // Random 1 to attackDamage
        opponent.takeDamage(damage);
        System.out.println(name + " attacks " + opponent.getName() + " for " + damage + " damage.");
        return damage;
    }
    // Take damage
    public void takeDamage(int amount) {
        healthPoints -= amount;
        System.out.println(name + " was attacked. Now has " + healthPoints + " health.");
    }
}
