package Game.WorldInteractions;

// Game Imports
import Game.Player.PlayerCMDS;
import Game.Content.ShopKeepLines;

// Defualt imports
import java.util.Scanner;

public class ShopkeepInteraction {
    public static int ShopKeepLoop(PlayerCMDS player, Scanner inputScanner){
        String userInput = "";
        int narrAnnoyance = 0;
        int timesRepeat = 0;
        int validReturn = 0;

        ShopKeepLines.ShopKeeperLines_Greating(player); // Welcome to the shop.
        ShopKeepLines.ShopKeeperLines_WhatDo(player); // What would you like to do today?
        
        while(!userInput.equals("quit") && !userInput.equals("leave")){
            userInput = readConsole(inputScanner);

            if(userInput.equals("quit")){
                return -1;
            }
            else if(userInput.equals("leave")){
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

    private static String SKConsoleYorN(Scanner inputScanner){
        String results = "";
        boolean validResult = false;

        String[] validStrings = {"?", "yes", "no", "quit", "n", "y"};
        String[] validReducedStrings = {"n", "y"};
        String[] fixer = {"no", "yes"};

        while(!validResult){
            results = inputScanner.nextLine();
            for(int i = 0; i < validStrings.length; i++){
                if(){
                    validResult = true;
                    if(validReducedStrings[i].equals(results)){
                        results = fixer[i];
                    }
                    break;
                }
            }
        // TODO: Fix this function to check to see and its valid and if not to fix it.
        }

        return results;
    }
}