
/**
 * Write a description of class Battle here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Battle {
    // Instance variables
    private Fighter attacker;
    private Fighter defender;
    private int numRounds;
    // Constructor
    public Battle(Fighter attackingFighter, Fighter defendingFighter) {
        attacker = attackingFighter;
        defender = defendingFighter;
        numRounds = 0;
    }

    public Fighter getAttacker() {
        return attacker;
    }

    public Fighter getDefender() {
        return defender;
    }

    public int getNumRounds() {
        return numRounds;
    }
    // Each takeTurn increases numRounds by 1 after defender takes damage
    public void takeTurn() {
        int damage = attacker.dealDamage();
        defender.takeDamage(damage);
        numRounds++;
    }
    // Swap attacker and defender
    public void swapFighters() {
        Fighter temp = attacker;
        attacker = defender;
        defender = temp;
    }
    // Print round number and health points of attacker and defender
    public void printRoundUpdate() {
        System.out.println("Round " + numRounds);
        System.out.println(attacker.getName() + ": " + attacker.getHealthPoints()
                         + "     " + defender.getName() + ": " + defender.getHealthPoints());
    }
}