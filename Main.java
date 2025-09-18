
/**
 * 
 */
public class Main
{
    public static void main(String[] args) {
        // Create Fighter with default constructor
        Fighter fighter1 = new Fighter();

        // Create Fighter with parameterized constructor (using recommended values)
        Fighter fighter2 = new Fighter("Rexxar", 100, 30);

        // Create Battle object using the two fighters
        Battle battle = new Battle(fighter1, fighter2);

        // Simulate a full battle: both fighters take turns until one is defeated
        while (fighter1.getHealthPoints() > 0 && fighter2.getHealthPoints() > 0) {
            battle.printRoundUpdate(); // Show current round + HP info
            battle.takeTurn();         // Attacker deals random damage

            // Stop if someone is knocked out
            if (fighter1.getHealthPoints() <= 0 || fighter2.getHealthPoints() <= 0) {
                break;
            }

            battle.swapFighters();     // Switch attacker and defender
        }

        // Print the final result
        System.out.println("Battle Over!");
        if (fighter1.getHealthPoints() <= 0 && fighter2.getHealthPoints() <= 0) {
            System.out.println("It's a draw!");
        } else if (fighter1.getHealthPoints() <= 0) {
            System.out.println(fighter2.getName() + " wins!");
        } else {
            System.out.println(fighter1.getName() + " wins!");
        }
    }
}


