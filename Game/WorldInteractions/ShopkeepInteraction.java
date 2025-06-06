package Game.WorldInteractions;

// Game Imports
import Game.Player.PlayerCMDS;
import Game.Content.DialogManager;

// Defualt imports
import java.util.Scanner;

public class ShopkeepInteraction {
    private static String dialogEnters = "ShopKeep.enters.";
    private static String dialogLeaves = "ShopKeep.leaves.";
    private static String dialogPur = "ShopKeep.purchase.";
    private static String dialogOut = "ShopKeep.backout.";

    public void ShopKeepLoop(PlayerCMDS player, Scanner inputScanner){
        DialogManager dm;
        ShopKeepRepLevel(player);
    }

    private void ShopKeepRepLevel(PlayerCMDS player){
        int annoyLevel = player.friendly.getLikableGoodsMercScore();
        String leftOvers = "";

        if (annoyLevel > 100){
            leftOvers = "favors";
        }
        else if(annoyLevel > 50){
            leftOvers = "likes";
        }
        else if(annoyLevel > -50 && annoyLevel < 50){
            leftOvers = "neutral";
        }
        else if(annoyLevel < -50){
            leftOvers = "dislikes";
        }
        else if(annoyLevel < -100){
            leftOvers = "hates";
        }
        else{
            System.out.println("Error applying annoy level : ShopKeep / Merchants");
        }
    
        dialogEnters += leftOvers;
        dialogLeaves += leftOvers;
        dialogOut += leftOvers;
        dialogPur += leftOvers;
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