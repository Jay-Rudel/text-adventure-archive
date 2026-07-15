package Game;

import Game.InformationPrints.*;

// The GameGrid Items
import Game.GameGrid.GameGridCommands;
import Game.GameGrid.PlayGrid;

// Player Items
import Game.Player.Player;
import Game.Player.PlayerCMDS;

// World Interactions
import Game.WorldInteractions.CastleContent;
import Game.WorldInteractions.EnemyContent;
import Game.WorldInteractions.TownContent;

// Saving
import Game.Saving.SaveAndLoad;

// Utilities
import Game.utils.*;

// Default built in imports used
import java.awt.Point;
import java.util.Scanner;

/**
 * This is the Launcher for the entire text based game. 
 * 
 * @info There is no real "testing" done inside the main branch. Use "dev" to test functions.
 * @author Texas
 */
public class StartGame {
    private static boolean useGUI = false;
    private static Scanner inputScanner;

    public static void main(String[] args) { //TODO: functionality to add GUI
        String load = "";
        String playerName = ""; 
        int validReturn = 0; // Valid Entry is 0 or 1 - 1 is exit. 0 - is default;
        inputScanner = new Scanner(System.in);

        if(SaveAndLoad.returnIfCanLoad()){
            System.out.print("Would you like to load a save? ");
            load = Readers.readersYesNo(inputScanner);
        }

        if(load.equalsIgnoreCase("yes")){
            System.out.print("Please enter a saved username: ");
            //TODO: Add the loadable logic call here.
        }
        else{
            System.out.print("Please enter a username: ");
            playerName = inputScanner.nextLine();
        }

        System.out.print("Please enter today's game size: ");
        int gameSize = -1;

        boolean intVal = false;

        // Value check of the game Size
        while(intVal == false){
            try{
                gameSize = inputScanner.nextInt();
                if(gameSize > 1){
                    intVal = true; 
                }
            }
            catch(Exception e){
                inputScanner.nextLine();
            }
            
            if(gameSize <= 0){
                System.out.println("Please enter a positive integer.");
                System.out.print("Please enter today's game size: ");
            }

            if(gameSize == 1){
                System.out.println("Please choose a larger play grid.");
            }
        }

        String userInput = inputScanner.nextLine();

        // Time to set up the player grid
        PlayGrid[][] playArea = new PlayGrid[gameSize][gameSize];
        GameGridCommands.GameGridCommands_SetPlayGridToReady(playArea);
        
        if(useGUI){
            // TODO: Launch the GUI
        }

        boolean toQuit = false;
        userInput = "";

        PlayerCMDS player = new PlayerCMDS(new Player());

        player.setPlayerName(playerName);

        while(!toQuit && player.getIsAlive() != false){
            System.out.println("What would you like to do?");
            userInput = Readers.gameReader(inputScanner);
            
            if(userInput.equals("north")){
                GameGridCommands.GameGridCommands_GoNorth(playArea);
            }

            if(userInput.equals("east")){
                GameGridCommands.GameGridCommands_GoEast(playArea);
            }

            if(userInput.equals("south")){
                GameGridCommands.GameGridCommands_GoSouth(playArea);
            }

            if(userInput.equals("west")){
                GameGridCommands.GameGridCommands_GoWest(playArea);
            }
            
            if(userInput.equals("quit")){
                toQuit = true;
                break;
            }
            
            if(userInput.equals("print") && !useGUI){
                InformationPrints.InformationPrints_PrintGameField(playArea);
            }

            if(userInput.equals("enter") && GameGridCommands.GameGridCommands_CanEnter(playArea)){
                Point temp = GameGridCommands.GameGridCommands_FindLocation(playArea);
                int x = (int)temp.getX();
                int y = (int)temp.getY();
                if(playArea[x][y].getIsTownTile()){
                    validReturn = TownContent.TownContentLoop(player, inputScanner);
                    if(validReturn == -1){
                        toQuit = true;    
                    }
                }
                else if(playArea[x][y].getIsCastleTile()){
                    validReturn = CastleContent.CastleLoop(player, inputScanner);
                    if(validReturn == -1){
                        toQuit = true;    
                    }
                }
                else if(playArea[x][y].getIsBossTile()){
                    validReturn = EnemyContent.EnemyLoop(player, inputScanner);
                    if(validReturn == -1){
                        toQuit = true;    
                    }
                }
            }

            if(userInput.equals("?") && !useGUI){
                System.out.println("Available options for the start board:");
                    System.out.println("\tPrint -> Prints the game board for easy viewing");
                    System.out.println("\tDirections: ");
                        System.out.println("\t\tNorth -> Move character one space upward");
                        System.out.println("\t\tEast -> Move character one space to the right");
                        System.out.println("\t\tSouth -> Move character one space down");
                        System.out.println("\t\tWest -> Move character one space to the left");
                    System.out.println("\tEnter -> Enterable locations");
                        System.out.println("\t\tCastles");
                        System.out.println("\t\tTowns");
                        System.out.println("\t\tDeep Forests");
                        System.out.println("\t\tEnemy Lairs");
            }   
            else if(userInput.equals("?")){
                System.out.println("Options: ");
            }
        }

        // Final Question before quitting.
        System.out.println("Would you like to save your game?");
        userInput = Readers.readersYesNo(inputScanner);
        if(userInput.equals("yes")){
            SaveAndLoad.Saving(player);
        }
        // Potentially need to close the GUI file if open
        inputScanner.close();
    }

    private static void UpdateGUI(){
        if(useGUI){
            //TODO: Add the functionality here; (probably just call functions in gui class)
        }
        else{
            return;
        }
    }
}