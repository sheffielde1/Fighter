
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

        // Simulate one turn
        battle.takeTurn();
    }
}
