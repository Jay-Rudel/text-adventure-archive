package Game.WorldInteractions;

// Game Imports
import Game.Player.PlayerCMDS;
import Game.Content.SmithyLines;

// Defualt imports
import java.util.Scanner;

public class SmithyInteraction {

    public static int SmithyLoop(PlayerCMDS player, Scanner inputScanner){
        int validReturn = 0;



        return validReturn;
    }

    private static String readConsole(Scanner inputScanner){
        String results = "";
        String[] validOptions = {"browse", "buy", "leave", "?"};
        boolean validResult = false;

        while(!validResult){
            results = inputScanner.nextLine();
            for(int i = 0; i < validOptions.length; i++){
                if(results.equals(validOptions[i])){
                    validResult = true;
                    break;
                }
            }
        }

        return results;
    }
}