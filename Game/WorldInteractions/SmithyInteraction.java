package Game.WorldInteractions;

// Game Imports
import Game.Player.PlayerCMDS;
import Game.Content.DialogManager;

// Defualt imports
import java.util.Scanner;
public class SmithyInteraction {
    private static String dialogEnters = "Smithy.enters.";
    private static String dialogLeaves = "Smithy.leaves.";
    private static String dialogPur = "Smithy.purchase.";
    private static String dialogOut = "Smithy.backout.";

    public void SmithyLoop(PlayerCMDS player, Scanner inputScanner){
        DialogManager dm;
        SmithyRepLevel(player);

    }

    private static void SmithyRepLevel(PlayerCMDS player){
        int annoyLevel = player.friendly.getLikableSmithyScore();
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
            System.out.println("Error applying annoy level : Smithy");
        }
    
        dialogEnters += leftOvers;
        dialogLeaves += leftOvers;
        dialogOut += leftOvers;
        dialogPur += leftOvers;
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