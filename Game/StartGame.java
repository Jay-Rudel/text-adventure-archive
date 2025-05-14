package Game;

import Game.Types.*;
import Game.GameSetUp.*;
import Game.PlayerCMDS.*;
import Game.InformationPrints.*;

public class StartGame {
    public static void main(String[] args) {

        int gameSize = 3;

    
        System.out.println("Please enter a size for the play area: ");
        // scanf("%d", &gameSize);

        PlayGrid[][] playArea = new PlayGrid[gameSize][gameSize];

        // User player = new User;

        // PlayerCMDS_Setup(player);
        GameSetUp.GameSetUp_SetPlayGridToReady(playArea, gameSize);
        
        boolean toQuit = false;
        String userInput = "";
        
        // while(!toQuit && player.getisAlive() != false){

        // }
        InformationPrints.InformationPrints_PrintGameField(playArea, gameSize);
    }
}
