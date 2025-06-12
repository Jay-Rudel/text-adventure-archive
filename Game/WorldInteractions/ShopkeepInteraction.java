package Game.WorldInteractions;

// Game Imports
import Game.Player.PlayerCMDS;
import Game.Content.ShopKeepLines;

// Defualt imports
import java.util.Scanner;

public class ShopkeepInteraction {
    public void ShopKeepLoop(PlayerCMDS player, Scanner inputScanner){
        String userInput = "";
        int narrAnnoyance = 0;
        int timesRepeat = 0;

        ShopKeepLines.ShopKeeperLines_Greating(player); // Welcome to the shop.
        ShopKeepLines.ShopKeeperLines_WhatDo(player); // What would you like to do today?
        
        while(!userInput.equals("quit") || !userInput.equals("leave")){
            userInput = readConsole(inputScanner);

            if(userInput.equals("quit") || userInput.equals("leave")){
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

                }
                else if(userInput.equals("buy")){

                }
                else if(userInput.equals("leave"));
                else{
                    System.out.println("That doesn't seem like an option here. Try again.");
                    timesRepeat++;
                }
            }
        }
    }

    private String readConsole(Scanner inputScanner){
        String results = "";


        return results;
    }
}