package Game;

import Game.Types.*;
import Game.InformationPrints.*;

// The GameGrid Items
import Game.GameGrid.GameSetUp;
import Game.GameGrid.PlayGrid;

// Player Items
import Game.Player.Player;
import Game.Player.PlayerCMDS;

// Default built in imports used
import java.util.Scanner;


/**
 * This is the Launcher for the entire text based game. 
 * 
 * @info There is no real "testing" done inside the main branch. Use "dev" to test functions.
 * @author Texas
 */
public class StartGame {
    private static boolean useGUI = false;
    private String rights = "none"; // Unused unless in dev branch.

    public static void main(String[] args) { //TODO: functionality to add GUI

        Scanner inputScanner = new Scanner(System.in);

        System.out.print("Please enter a username: ");
        String playerName = inputScanner.nextLine();

        System.out.print("Please enter the game size: ");
        int gameSize = inputScanner.nextInt();

        inputScanner.close();

        // Time to set up the player grid
        PlayGrid[][] playArea = new PlayGrid[gameSize][gameSize];
        GameSetUp.GameSetUp_SetPlayGridToReady(playArea, gameSize);
        
        if(useGUI){
            // TODO: Launch the GUI
        }

        boolean toQuit = false;
        String userInput = "";

        PlayerCMDS player = new PlayerCMDS(new Player());

        player.setPlayerName(playerName);

        while(!toQuit && player.getIsAlive() != false){

            userInput = ConsoleReading();
            
            if(userInput == "n" || userInput == "north"){

            }

            if(userInput == "e" || userInput == "east"){

            }

            if(userInput == "s" || userInput == "south"){

            }

            if(userInput == "w" || userInput == "west"){

            }


            InformationPrints.InformationPrints_PrintGameField(playArea, gameSize);
        }

        if(!useGUI){
            InformationPrints.InformationPrints_PrintGameField(playArea, gameSize);
        }
        else{
            UpdateGUI();
        }
    }

    /**
     * Reads from the console line and removes hanging space
     * @returns Cut version of console line (input: "go north" returns: north);
     */
    private static String ConsoleReading(){
        String returnString = "";
        Scanner inputScanner = new Scanner(System.in);





        inputScanner.close();
        return returnString;
    }

    private static void UpdateGUI(){
        if(useGUI){
            //TODO: Add the functionality here; (probably just call functions in gui class)
        }
        else{
            return;
        }
    }

    private void goNorth(){ // Up by one
        
    }

    private void goSouth(){ // Down by one

    }

    private void goEast(){ // Right by one

    }

    private void goWest(){ // Left by one

    }
}