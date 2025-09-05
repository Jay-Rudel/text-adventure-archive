package Game.WorldInteractions;

// Game imports
    // Content
import Game.Content.ShopKeepLines;
import Game.Content.SmithyLines;
import Game.Content.TownLines;

    // Player
import Game.Player.PlayerCMDS;

    // WorldInteractions
import Game.WorldInteractions.SmithyInteraction;
import Game.WorldInteractions.ShopkeepInteraction;

// Default imports
import java.util.Scanner;

public class TownContent {

    public static int TownContentLoop(PlayerCMDS player, Scanner inputScanner){
        System.out.println("You have entered the town. What would you like to do?");
        String userInput = "";
        boolean inTown = true;
        int validReturn = 0;

        while(inTown){
            userInput = townConsoleRead(inputScanner);

            if(userInput.equals("?")){
                System.out.println("Here are the valid options inside of the Town:");
                    System.out.println("\t? -> Will show this menu");
                    System.out.println("\tSmithy -> Will enter the smithy");
                    System.out.println("\tShop -> Will enter the shop");
                    System.out.println("\tLeave -> Leave the town and continue on your quest ");
                    System.out.println("\tQuit -> Quit the game fully.");
            }
            else if(userInput.equals("smithy")){
                validReturn = SmithyInteraction.SmithyLoop(player, inputScanner);
                if(validReturn == -1){
                    return validReturn;
                }
            }
            else if(userInput.equals("shop")){
                validReturn = ShopkeepInteraction.ShopKeepLoop(player, inputScanner);
                if(validReturn == -1){
                    return validReturn;
                }
            }
            else if(userInput.equals("leave")){
                inTown = false;
                break;
            }
            else if(userInput.equals("quit")){
                return -1;
            }
        }
        
        return validReturn;
    }

    private static String townConsoleRead(Scanner inputScanner){
        String results = "";
        boolean validResult = false;
        String[] validStrings = {"?", "smithy", "shop", "leave", "quit"};

        while(!validResult){
            results = inputScanner.nextLine().toLowerCase();
            for(int i = 0; i < validStrings.length; i++){
                if(validStrings[i].equals(results)){
                    validResult = true;
                    break;
                }
            }
        }

        return results;
    }
}