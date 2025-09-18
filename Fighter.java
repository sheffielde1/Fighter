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

    // Default constructor
    public Fighter() {
        name = "Sheffy";
        healthPoints = 100;
        attackDamage = 30;
        rng = new Random();
    }

    // Parameterized constructor
    public Fighter(String fighterName, int hp, int damage) {
        name = fighterName;
        healthPoints = hp;
        attackDamage = damage;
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

    // Modified dealDamage method to generate random damage 1 to attackDamage inclusive
    public int dealDamage() {
        int damage = rng.nextInt(attackDamage) + 1;
        System.out.println(name + " deals " + damage + " damage.");
        return damage;
    }

    public void takeDamage(int amount) {
        healthPoints -= amount;
        System.out.println(name + " was attacked. Now has " + healthPoints + " health.");
    }
}
