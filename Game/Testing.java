package Game;

import Game.Content.DialogManager;

/**
 * Testing different functions inside of the game.
 * @author Texas
 */
public class Testing {
    
    public static void main(String[] args) {
        
        
        //Test 1: Dialog Manager.
        try{
            DialogManager dm = new DialogManager("KingLines.greeting.neutral");
            String temp = dm.getRandomLine();
            System.out.println(temp);
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
