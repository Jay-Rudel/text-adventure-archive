package Game.GameGrid;

import java.util.Random;
import java.awt.Point;

public class GameGridCommands extends PlayGrid{

    private static void GameGridCommands_setHomeLocation(PlayGrid[][] homeGrid){
        // Want to set up the Starting location at the dead center of the board. with a few execeptions
        Random rand = new Random();
        int gameSize = homeGrid.length;
        if(gameSize == 1){ // 1 by 1 grid
            homeGrid[0][0].setIsCurrentLocation(true);
        }
        else if(gameSize == 2){ // 2 by 2 grid
            int spot = rand.nextInt(2);
            int spot2 = rand.nextInt(2);
            homeGrid[spot][spot2].setIsCurrentLocation(true);
            homeGrid[spot][spot2].setHasVisited(true);
        }
        // odd number
        else if(gameSize % 2 == 1){
            //Find the center 
            int center = (gameSize - 1) / 2 + 1; // 5 - 1 = 4 / 2 = 2 + 1 = 3
            homeGrid[center-1][center-1].setIsCurrentLocation(true);
            homeGrid[center-1][center-1].setHasVisited(true);
        }
        else{ // even number spawns you randomly
            int rand1 = rand.nextInt(gameSize);
            int rand2 = rand.nextInt(gameSize);
            homeGrid[rand1][rand2].setIsCurrentLocation(true);
            homeGrid[rand1][rand2].setHasVisited(true);
        }  
    }

    private static void GameGridCommands_setRandomCastles(PlayGrid[][] homeGrid){
        int gameSize = homeGrid.length;
        Random rand = new Random();
        if(gameSize == 1){ // 1 by 1 grid
            System.out.println("PlayGrid is too small to be able to add more items. No more space for a Castle.\n");
        }
        else{
            int CastlesToPlace;
        
            if(1.0 > (gameSize * gameSize) / 60){
                CastlesToPlace = 1;
            }
            else{
                CastlesToPlace =  (gameSize * gameSize) / 60;
            }
    
            while(CastlesToPlace > 0){
                int rand1 = rand.nextInt(gameSize);
                int rand2 = rand.nextInt(gameSize);
                if(!homeGrid[rand1][rand2].getIsCurrentLocation() && !homeGrid[rand1][rand2].getIsCastleTile()){
                    homeGrid[rand1][rand2].setCastleTile(true);
                    CastlesToPlace--;
                }
            }
        }
    }

    /**
     * Creates town(s) into the play grid depending on how many squares there are.
     * Every 9 squares will give 1 town.
     * Grid 3x3 = 1
     * Grid 5x5 = 2.77 rounded down so 2
     */
    private static void GameGridCommands_setRandomTowns(PlayGrid[][] homeGrid){
        int gameSize = homeGrid.length;
        Random rand = new Random();
        
        if(gameSize == 1){ // 1 by 1 grid
            System.out.println("PlayGrid is too small to be able to add more items. No more space for a Town.\n");
        }
        else{
            int numberTownsToPlace = (gameSize * gameSize) / 9;
            while(numberTownsToPlace > 0){
                int rand1 = rand.nextInt(gameSize);
                int rand2 = rand.nextInt(gameSize);
                if(!homeGrid[rand1][rand2].getIsCastleTile() && 
                    !homeGrid[rand1][rand2].getIsCurrentLocation() && 
                    !homeGrid[rand1][rand2].getIsBossTile()){
                        
                    homeGrid[rand1][rand2].setTownTile(true);
                    numberTownsToPlace--;
                }
            }
        }
    }

    private static void GameGridCommands_setBossMonster(PlayGrid[][] homeGrid){
        int gameSize = homeGrid.length;
        Random rand = new Random();
        
        if(gameSize == 1){ // 1 by 1 grid
            System.out.println("PlayGrid is too small to be able to add more items. No more space for a Boss.\n");
        }
        else{
            int rand1 = rand.nextInt(gameSize);
            int rand2 = rand.nextInt(gameSize);;
            if(!homeGrid[rand1][rand2].getIsCastleTile() && !homeGrid[rand1][rand2].getIsTownTile() && !homeGrid[rand1][rand2].getIsCurrentLocation()){
                homeGrid[rand1][rand2].setBossTile(true);;
            }
        }
    }

    private static void GameGridCommands_setConditionals(PlayGrid[][] homeGrid){
        int gameSize = homeGrid.length;
        for(int i = 0; i < gameSize; i++){
            for(int j = 0; j < gameSize; j++){
    
                if(i == 0){
                    homeGrid[0][j].setCanMoveNorth(false);
                }
                if(i == gameSize - 1){
                    homeGrid[i][j].setCanMoveSouth(false);;
                }
                if(j == 0){
                    homeGrid[i][0].setCanMoveWest(false);
                }
                if(j == gameSize - 1){
                    homeGrid[i][j].setCanMoveEast(false);
                }
            }
        }
    }

    /**
     * 
     * @param homeGrid the main grid :) 
     * @param gameSize size of the grid
     */
    public static void GameGridCommands_SetPlayGridToReady(PlayGrid[][] homeGrid){
        int gameSize = homeGrid.length;

        // Setting the game up
        for (int i = 0; i < gameSize; i++) {
            for (int j = 0; j < gameSize; j++) {
                homeGrid[i][j] = new PlayGrid();
            }
        }

        GameGridCommands_setConditionals(homeGrid); // Sets all tiles to empty and what not :)
        GameGridCommands_setHomeLocation(homeGrid);
        GameGridCommands_setRandomCastles(homeGrid);
        GameGridCommands_setBossMonster(homeGrid);
        GameGridCommands_setRandomTowns(homeGrid);
    }

    public static void GameGridCommands_GoNorth(PlayGrid[][] homeGrid){
        Point holderPoint = GameGridCommands_FindLocation(homeGrid);
        int x = (int)holderPoint.getX();
        int y = (int)holderPoint.getY();

        if(homeGrid[x][y].getCanMoveNorth()){
            homeGrid[x-1][y].setIsCurrentLocation(true);

            // Removing old current location
            homeGrid[x][y].setIsCurrentLocation(false);
            GameGridCommands_FoundEnterableLocation(homeGrid);

            homeGrid[x-1][y].setHasVisited(true);
        }
        else{
            System.out.println("You are unable to move North.");
        }
    }

    public static void GameGridCommands_GoEast(PlayGrid[][] homeGrid){
        Point holderPoint = GameGridCommands_FindLocation(homeGrid);
        int x = (int)holderPoint.getX();
        int y = (int)holderPoint.getY();

        if(homeGrid[x][y].getCanMoveEast()){
            homeGrid[x][y+1].setIsCurrentLocation(true);

            // Removing old current location
            homeGrid[x][y].setIsCurrentLocation(false);
            GameGridCommands_FoundEnterableLocation(homeGrid);

            homeGrid[x][y+1].setHasVisited(true);
        }
        else{
            System.out.println("You are unable to move East.");
        }
    }

    public static void GameGridCommands_GoSouth(PlayGrid[][] homeGrid){
        Point holderPoint = GameGridCommands_FindLocation(homeGrid);
        int x = (int)holderPoint.getX();
        int y = (int)holderPoint.getY();

        if(homeGrid[x][y].getCanMoveSouth()){
            homeGrid[x+1][y].setIsCurrentLocation(true);

            // Removing old current location
            homeGrid[x][y].setIsCurrentLocation(false);
            GameGridCommands_FoundEnterableLocation(homeGrid);

            homeGrid[x+1][y].setHasVisited(true);
        }
        else{
            System.out.println("You are unable to move South.");
        }
    }

    public static void GameGridCommands_GoWest(PlayGrid[][] homeGrid){
        Point holderPoint = GameGridCommands_FindLocation(homeGrid);
        int x = (int)holderPoint.getX();
        int y = (int)holderPoint.getY();

        if(homeGrid[x][y].getCanMoveWest()){
            homeGrid[x][y-1].setIsCurrentLocation(true);

            // Removing old current location
            homeGrid[x][y].setIsCurrentLocation(false);
            GameGridCommands_FoundEnterableLocation(homeGrid);

            homeGrid[x][y-1].setHasVisited(true);
        }
        else{
            System.out.println("You are unable to move West.");
        }
    }

    private static Point GameGridCommands_FindLocation(PlayGrid[][] homeGrid){
        Point temp = new Point();

        for(int i = 0; i < homeGrid.length; i++){
            for(int j = 0; j < homeGrid[i].length; j++){

                if(homeGrid[i][j].getIsCurrentLocation()){
                    temp.x = i;
                    temp.y = j;
                    return temp;
                }
            }
        }

        return null;
    }
    
    public static boolean GameGridCommands_CanEnter(PlayGrid[][] homeGrid){
        boolean results = false;
        Point cords = GameGridCommands_FindLocation(homeGrid);
        int x = (int)cords.getX();
        int y = (int)cords.getY();

        if(homeGrid[x][y].getIsBossTile()){
            results = true;
        }
        else if(homeGrid[x][y].getIsCastleTile()){
            results = true;
        }
        else if(homeGrid[x][y].getIsTownTile()){
            results = true;
        }

        return results;
    }

    private static void GameGridCommands_FoundEnterableLocation(PlayGrid[][] homeGrid){
        Point cords = GameGridCommands_FindLocation(homeGrid);
        int x = (int)cords.getX();
        int y = (int)cords.getY();

        if(homeGrid[x][y].getIsCurrentLocation() && !homeGrid[x][y].getHasVisited()){
            if(homeGrid[x][y].getIsBossTile()){
                System.out.println("You have found an enemy lair.");
            }
            else if(homeGrid[x][y].getIsTownTile()){
                System.out.println("You have found a new town. Congrats.");
            }
            else if(homeGrid[x][y].getIsCastleTile()){
                System.out.println("You have found a majestic castle. Wonder what secrets it holds?");
            }
        }
    }
}