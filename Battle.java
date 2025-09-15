
/**
 * Write a description of class Battle here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Battle {
    // Private instance variables
    private Fighter attacker;
    private Fighter defender;

    // Parameterized constructor
    public Battle(Fighter attackingFighter, Fighter defendingFighter) {
        attacker = attackingFighter;
        defender = defendingFighter;
    }

    // Accessors
    public Fighter getAttacker() {
        return attacker;
    }

    public Fighter getDefender() {
        return defender;
    }

    // takeTurn method
    public void takeTurn() {
        int amount = attacker.dealDamage();
        defender.takeDamage(amount);
    }
}