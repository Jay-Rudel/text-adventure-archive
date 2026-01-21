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
    private String rights = "none"; // Unused unless in dev branch.
    private static Scanner inputScanner;

    public static void main(String[] args) { //TODO: functionality to add GUI
        boolean loadable = false;
        String load = "";
        String playerName = ""; 
        int validReturn = 0; // Valid Entry is 0+, 1 is exit. 0 - is default;
        inputScanner = new Scanner(System.in);

        if(SaveAndLoad.returnIfCanLoad()){
            loadable = true;
            System.out.print("Would you like to load a save? ");
        }
        if(loadable){
            load = ConsoleYorN(inputScanner);
            System.out.print("Please enter a saved username: ");

        }
        else{
            System.out.print("Please enter a username: ");
            playerName = inputScanner.nextLine();
        }

        System.out.print("Please enter today's game size: ");
        int gameSize = -1; // Game size?

        boolean intVal = false;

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
            userInput = GameConsoleReading(inputScanner);
            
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
        userInput = ConsoleYorN(inputScanner);
        if(userInput.equals("yes")){
            SaveAndLoad.Saving(player);
        }
        // Potentially need to close the GUI file if open
        inputScanner.close();
    }

    /**
     * Reads from the console line and removes hanging space
     * @returns Cut version of console line (input: "go north" returns: north);
     */
    private static String GameConsoleReading(Scanner inputScanner){
        String returnString = "";
        String[] ValidArray = {"north", "south", "east", "west", "?", "print", "enter", "quit"};
        String[] lettersExpand = {"n", "s", "e", "w", "p", "q"}; // All these will be expanded into the ones above.
        boolean validResult = false;
        
        while(!validResult){
            returnString = inputScanner.nextLine().toLowerCase();

            for(int i = 0; i < ValidArray.length; i++){
                if(returnString.equals(ValidArray[i])){
                    validResult = true;
                    break;
                }
                if(!validResult){
                    for(int j = 0; j < lettersExpand.length; j++){
                        if(returnString.equals(lettersExpand[j])){
                            returnString = ExpandString(returnString);
                            validResult = true;
                            break;
                        }
                    }
                }
            }
        }

        return returnString;
    }

    private static String ExpandString(String string){
        String result = "";

        if(string.equals("n")){
            result = "north";
        }
        else if(string.equals("e")){
            result = "east";
        }
        else if(string.equals("s")){
            result = "south";
        }
        else if(string.equals("w")){
            result = "west";
        }
        else if(string.equals("p")){
            result = "print";
        }
        else if(string.equals("q")){
            result = "quit";
        }

        return result;
    }

    /*
     * Returns Yes or No
     */
    private static String ConsoleYorN(Scanner inputScanner){
        String returnString = "";
        boolean answered = false;
        while(!answered){
            returnString = inputScanner.nextLine().toLowerCase();
            if(returnString.equals("n")){
                returnString = "no";
            }
            else if (returnString.equals("y")){
                returnString = "yes";
            }

            if(returnString.equals("no") || returnString.equals("yes")){
                answered = true;
            }
            else{
                System.out.println("That doesnt seem like a valid choice. Please say <Yes> or <No>.");
            }
        }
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
}