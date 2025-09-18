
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

    // Accessors
    public Fighter getAttacker() {
        return attacker;
    }

    public Fighter getDefender() {
        return defender;
    }

    public int getNumRounds() {
        return numRounds;
    }

    // Take one turn of the battle
    public void takeTurn() {
        attacker.dealDamage(defender);
        numRounds++;
    }

    // Swap attacker and defender
    public void swapFighters() {
        Fighter temp = attacker;
        attacker = defender;
        defender = temp;
    }

    // Print round update
    public void printRoundUpdate() {
        System.out.println("Round " + (numRounds + 1));
        System.out.println(attacker.getName() + ": " + attacker.getHealthPoints()
                         + "     " + defender.getName() + ": " + defender.getHealthPoints());
    }
}