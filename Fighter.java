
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

    // Default constructor
    public Fighter() {
        name = "Sheffy";
        healthPoints = 100;
        attackDamage = 30;
    }

    // Parameterized constructor
    public Fighter(String fighterName, int hp, int damage) {
        name = fighterName;
        healthPoints = hp;
        attackDamage = damage;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getHealthPoints() {
        return healthPoints;
    }

    public int getAttackDamage() {
        return attackDamage;
    }

    // dealDamage method
    public int dealDamage() {
        System.out.println(name + " deals " + attackDamage + " damage.");
        return attackDamage;
    }

    // takeDamage method
    public void takeDamage(int amount) {
        healthPoints -= amount;
        System.out.println(name + " was attacked. Now has " + healthPoints + " health.");
    }
}
