package Game.WorldInteractions;

// Game Imports
import Game.Player.PlayerCMDS;
import Game.Content.SmithyLines;

// Defualt imports
import java.util.Scanner;

public class SmithyInteraction {

    public static int SmithyLoop(PlayerCMDS player, Scanner inputScanner){
        String userInput = "";
        int narrAnnoyance = 0;
        int timesRepeat = 0;
        int timesNonRepeat = 0;
        int validReturn = 0;
        boolean inSmithy = true;

        SmithyLines.SmithyLines_Greating(player); // Welcome to the shop.
        SmithyLines.SmithyLines_WhatDo(player); // What would you like to do today?
        
        while(inSmithy){
            userInput = readConsole(inputScanner);

            if(userInput.equals("quit")){
                return -1;
            }
            else if(userInput.equals("leave")){
                inSmithy = false;
                break;
            }
            else{ 
                if(userInput.equals("?") || timesRepeat == 5){
                    System.out.println("Options: browse, buy, leave");
                    if(timesRepeat == 5){
                        timesRepeat = 0;
                        player.friendly.changeOfLikenessNarrator(-2);
                    }
                }
                else if(userInput.equals("browse")){
                    timesRepeat = 0;
                }
                else if(userInput.equals("buy")){
                    timesRepeat = 0;
                }
                else if(userInput.equals("leave"));
                else{
                    System.out.println("That doesn't seem like an option here. Try again.");
                    timesRepeat++;
                    timesNonRepeat= 0;
                }
            }
        }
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

    private static String SmithyConsoleYorN(Scanner inputScanner){
        String results = "";
        boolean validResult = false;

        String[] validStrings = {"?", "yes", "no", "quit"};
        String[] validReducedStrings = {"n", "y"};

        // while(){

        // }
        return results;
    }
}