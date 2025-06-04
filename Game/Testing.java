package Game;

import Game.Content.DialogManager;
import Game.InformationPrints.*;
import Game.GameGrid.GameGridCommands;
import Game.GameGrid.PlayGrid;

import java.util.Scanner;

/**
 * Testing different functions inside of the game.
 * @author Texas
 */
@SuppressWarnings("unused")
public class Testing {
    
    public static void main(String[] args) {
        
        
        //Test 1: Dialog Manager.
        // try{
        //     DialogManager dm = new DialogManager("KingLines.greeting.neutral");
        //     String temp = dm.getRandomLine();
        //     System.out.println(temp);
        // }
        // catch(Exception e){
        //     System.out.println(e);
        // }

        // Test 2: Moving in a direction
        Scanner testing = new Scanner(System.in);
        String input = "";
        PlayGrid[][] playArea = new PlayGrid[3][3]; // 3 by 3 for testing
        GameGridCommands.GameGridCommands_SetPlayGridToReady(playArea, 3);

        while(input != "quit"){
            input = testing.nextLine();
            System.out.println(input);

            if(input.equals("n") || input.equals("north")){
                GameGridCommands.GameGridCommands_GoNorth(playArea);
            }

            if(input.equals("e") || input.equals("east")){
                GameGridCommands.GameGridCommands_GoEast(playArea);
            }

            if(input.equals("s") || input.equals("south")){
                GameGridCommands.GameGridCommands_GoSouth(playArea);
            }

            if(input.equals("w") || input.equals("west")){
                GameGridCommands.GameGridCommands_GoWest(playArea);
            }
            InformationPrints.InformationPrints_PrintGameField(playArea, 3);
        }
        testing.close();
    }
}
