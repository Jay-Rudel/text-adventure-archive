package Game.WorldInteractions;

// Game imports
    // Content
import Game.Content.ShopKeepLines;
import Game.Content.SmithyLines;

    // Player
import Game.Player.PlayerCMDS;

    // WorldInteractions
import Game.WorldInteractions.SmithyInteraction;
import Game.WorldInteractions.ShopkeepInteraction;


// Default imports
import java.util.Scanner;

public class TownContent {

    public static void TownContent(PlayerCMDS player, Scanner inputScanner){
        System.out.println("You have entered the town. What would you like to do?");
        String userInput = "";
        boolean inTown = true;

        while(inTown && !userInput.equals("quit")){
            userInput = townConsoleRead(inputScanner);

            if(userInput.equals("?")){
                System.out.println("Options: ?, smithy, shop, leave, quit"); 
            }
            else if(userInput.equals("smithy")){
                SmithyInteraction.SmithyLoop(player, inputScanner);
            }
            else if(userInput.equals("shop")){
                ShopkeepInteraction.ShopKeepLoop(player, inputScanner);
            }
            else if(userInput.equals("leave")){
                inTown = false;
                break;
            }
            else if(userInput.equals("quit")){
                // TODO: allow the entire program to exit any time quit happens.
            }
        }
    }

    private static String townConsoleRead(Scanner inputScanner){
        String results = "";
        boolean validResult = false;
        String[] validStrings = {"?","smithy", "shop", "leave", "quit"};




        return results;
    }

    private static String townConsoleYorN(Scanner inputScanner){
        String results = "";
        boolean validResult = false;

        String[] validStrings = {"?", "yes", "no", "quit"};
        String[] validReducedStrings = {"n", "y"};

        // while(){

        // }
    }
}