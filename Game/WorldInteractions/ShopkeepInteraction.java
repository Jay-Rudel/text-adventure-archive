package Game.WorldInteractions;

// Game Imports
import Game.Player.PlayerCMDS;
import Game.Content.DialogManager;

// Defualt imports
import java.util.Scanner;

public class ShopkeepInteraction {
    public void ShopKeepLoop(PlayerCMDS player, Scanner inputScanner){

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
}