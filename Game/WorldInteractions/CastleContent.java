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

    // utils
import Game.utils.*;

// Defualt imports
import java.util.Scanner;

public class CastleContent {
    // All methods here will include the scanner is how we read the Content.
    public static int CastleLoop(PlayerCMDS player, Scanner inputScanner){
        System.out.println("You have entered the Castle. What would you like to do?");
        String userInput = "";
        boolean inCastle = true;
        int validReturn = 0;

        while(inCastle){
            userInput = inputScanner.nextLine();

            if(userInput.equals("?")){
                System.out.println("Here are the valid options inside of the castle:");
                    System.out.println("\t? -> Shows this menu");
                    System.out.println("\tShop -> Enter a Shopkeeps");
                    System.out.println("\tSmithy -> Enter the smithy");
                    // System.out.println("\tQuest -> Grab a quest from the king."); // TODO: potential future content :)
                    System.out.println("\tLeave -> Leave the Castle and continue on your quest");
                    System.out.println("\tQuit -> Quit the game fully.");
            }
            else if(userInput.toLowerCase().equals("shop")){
                validReturn = ShopkeepInteraction.ShopKeepLoop(player, inputScanner);
                if(validReturn == -1){
                    return validReturn;
                }
            }
            else if(userInput.toLowerCase().equals("smithy")){
                validReturn = SmithyInteraction.SmithyLoop(player, inputScanner);
                if(validReturn == -1){
                    return validReturn;
                }
            }
            // else if(userInput.equals("quest")){
                
            // }
            else if(userInput.toLowerCase().equals("leave")){
                inCastle = false;
                break;
            }
            else if(userInput.toLowerCase().equals("quit")){
                return -1;
            }
        }

        return validReturn;
    }

    private static String CastleConsoleReader(Scanner inputScanner){
        String results = "";

        // TODO: FIx the reader


        return results;
    }
}