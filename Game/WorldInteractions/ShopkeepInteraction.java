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
                continue;
                switch(userInput){
                    "shop":{

                        break;
                    }


                    default:{
                        System.out.println("That doesn't seem like an option here. Try again.");
                        timesRepeat++;
                    }
                }
            }
        }
    }

    private void Shopping_buyGoodsMerchant(PlayerCMDS player){
        int annoyLevel = player.friendly.getLikableGoodsMercScore();
        String choice = "";

        if(annoyLevel > 0){
            if(annoyLevel > 50){
                while(choice != "leave"){
            
                }
            }
            else if(annoyLevel > 85){
                while(choice != "leave"){
            
                }
            }
            else if(annoyLevel > 100){
                while(choice != "leave"){
            
                }
            }
        }
        else if(annoyLevel < 0){
            if(annoyLevel < -50){
                while(choice != "leave"){
            
                }
            }
            else if(annoyLevel < -85){
                while(choice != "leave"){
            
                }
            }
            else if(annoyLevel < -100){
                while(choice != "leave"){
                    System.out.println("Well look who it is. What is it that you need today?\n");
                    
                }
            }
        }
    }

    private String readConsole(Scanner inputScanner){
        String results = "";


        return results;
    }
}