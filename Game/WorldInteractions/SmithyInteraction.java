package Game.WorldInteractions;

// Game Imports
import Game.Player.PlayerCMDS;
import Game.Content.DialogManager;

// Defualt imports
import java.util.Scanner;
public class SmithyInteraction {

    public void SmithyLoop(PlayerCMDS player, Scanner inputScanner){


    }

    private void Shopping_buyFromSmithy(PlayerCMDS player){
        int annoyLevel = player.friendly.getLikableSmithyScore();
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
            
                }
            }
        }
    }
}