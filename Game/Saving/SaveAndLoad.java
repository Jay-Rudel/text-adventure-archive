package Game.Saving;

import Game.Player.PlayerCMDS;

public class SaveAndLoad {
    private static PlayerCMDS player;
    private String Players = "players";

    public static void Saving(PlayerCMDS player){
        FileCreator();

        System.out.println("Attempting to save to file. Please do not exit.");

        // In the new file we will save it as Name: XXXX Lvl: XX NextLvl: XX CurrXP: XX HP: XX MaxHP: XX etc...
        
        System.out.println("File save complete. Thanks for playing.");
    }

    public static PlayerCMDS loading(String playerName){



        // TODO: Add code to grab the player from the file
        return player;
    }

    private static void FileCreator(){
        if(FileChecker()){
            return;
        }
        // Creates new files
    }

    /**
     * 
     * @return False if doesnt exist true if it does
     */
    private static boolean FileChecker(){
        boolean results = false;



        return results;
    }

    public static boolean returnIfCanLoad(){
        boolean results = FileChecker();

        return results;
    }
}