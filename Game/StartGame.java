package Game;

import Game.Types.*;
import Game.GameSetUp.*;
import Game.InformationPrints.*;

import Game.PlayerCMDS;

public class StartGame {
    public static void main(String[] args) {
        String playerName = "temp"; // FIXME: Readline for this. -> adding the future Saving 
        PlayerCMDS player = new PlayerCMDS(new Player());
        int gameSize = 3;

    
        System.out.println("Please enter a size for the play area: ");
        // scanf("%d", &gameSize);

        PlayGrid[][] playArea = new PlayGrid[gameSize][gameSize];

        // User player = new User;

        // PlayerCMDS_Setup(player);
        GameSetUp.GameSetUp_SetPlayGridToReady(playArea, gameSize);
        
        boolean toQuit = false;
        String userInput = "";
        
        while(!toQuit && player.getIsAlive() != false){

        }
        InformationPrints.InformationPrints_PrintGameField(playArea, gameSize);
    }
}
