package Game.Saving;


import Game.*;
import Game.Player.PlayerCMDS;

public class SaveAndLoad {
    private PlayerCMDS player;

    public void Saving(PlayerCMDS player){
        FileChecker();

        System.out.println("Saving to file. Please do not exit");

        // In the new file we will save it as Name: XXXX Lvl: XX NextLvl: XX CurrXP: XX HP: XX MaxHP: XX etc...
        
    }

    public PlayerCMDS loading(String playerName){



        // TODO: Add code to grab the player from the file
        return player;
    }

    private void FileChecker(){
        // TODO: Add the code to make sure the file is infact there if not create it
    }
}
