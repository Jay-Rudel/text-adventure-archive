package Game.WorldInteractions;
import Game.Types.*;
import Game.Content.ShopKeepLines;
import Game.Content.SmithyLines;
import Game.Player.Player;

public class TownContent {
    public void Shopping_buyGoodsMerchant(Player player){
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

    public void Shopping_buyFromSmithy(Player player){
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

    public void Shopping_buyFromKing(Player player){

    }
}