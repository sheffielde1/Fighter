
/**
 * 
 */
public class Main {
    public static void main(String[] args) {
        Fighter fighter1 = new Fighter();
        Fighter fighter2 = new Fighter("Rexxar", 100, 30);

        Battle battle = new Battle(fighter1, fighter2);
        // Fighters take two turns each (4 turns total)
        for (int i = 0; i < 4; i++) {
            battle.printRoundUpdate();
            battle.takeTurn();
            battle.swapFighters();
        }
    }
}


