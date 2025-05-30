package Game;

import java.util.Random;
import Game.Types.*;
public class GameSetUp extends PlayGrid{


    private static void GameSetUp_setHomeLocation(PlayGrid[][] homeGrid, int gameSize){
        // Want to set up the Starting location at the dead center of the board. with a few execeptions
        Random rand = new Random();
        if(gameSize == 1){ // 1 by 1 grid
            homeGrid[0][0].setIsCurrentLocation(true);
        }
        else if(gameSize == 2){ // 2 by 2 grid
            int spot = rand.nextInt(2);
            int spot2 = rand.nextInt(2);
            homeGrid[spot][spot2].setIsCurrentLocation(true);
        }
        // odd number
        else if(gameSize % 2 == 1){
            //Find the center 
            int center = (gameSize - 1) / 2 + 1; // 5 - 1 = 4 / 2 = 2 + 1 = 3
            homeGrid[center-1][center-1].setIsCurrentLocation(true);
        }
        else{ // even number spawns you randomly
            int rand1 = rand.nextInt(gameSize);
            int rand2 = rand.nextInt(gameSize);
            homeGrid[rand1][rand2].setIsCurrentLocation(true);
        }  
    }

    private static void GameSetUp_setRandomCastles(PlayGrid[][] homeGrid, int gameSize){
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
    private static void GameSetUp_setRandomTowns(PlayGrid[][] homeGrid, int gameSize){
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

    private static void GameSetUp_setBossMonster(PlayGrid[][] homeGrid, int gameSize){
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

    private static void GameSetUp_setEntireGridUp(PlayGrid[][] homeGrid, int gameSize){
        for(int i = 0; i < gameSize; i++){
            for(int j = 0; j < gameSize; j++){
                homeGrid[i][j].setIsCurrentLocation(false);    
                homeGrid[i][j].setCanMoveNorth(true);
                homeGrid[i][j].setCanMoveEast(true);;
                homeGrid[i][j].setCanMoveSouth(true);
                homeGrid[i][j].setCanMoveWest(true);
                
                homeGrid[i][j].setCastleTile(false);
                homeGrid[i][j].setTownTile(false);
                homeGrid[i][j].setBossTile(false);
                homeGrid[i][j].setHasVisited(false);
    
                if(i == 0){
                    homeGrid[0][j].setCanMoveNorth(true);
                }
                if(i == gameSize - 1){
                    homeGrid[i][j].setCanMoveSouth(true);;
                }
                if(j == 0){
                    homeGrid[i][0].setCanMoveWest(true);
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
    public static void GameSetUp_SetPlayGridToReady(PlayGrid[][] homeGrid, int gameSize){

        // Setting the game up
        for (int i = 0; i < gameSize; i++) {
            for (int j = 0; j < gameSize; j++) {
                homeGrid[i][j] = new PlayGrid();
            }
        }

        GameSetUp_setEntireGridUp(homeGrid, gameSize); // Sets all tiles to empty and what not :)
        GameSetUp_setHomeLocation(homeGrid, gameSize);
        GameSetUp_setRandomCastles(homeGrid, gameSize);
        GameSetUp_setBossMonster(homeGrid, gameSize);
        GameSetUp_setRandomTowns(homeGrid, gameSize);
    }
}