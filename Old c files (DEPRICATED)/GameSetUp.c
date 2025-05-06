#include "types.h"
#include <stdlib.h>
#include <time.h>
#include <stdio.h>

static void GameSetUp_setHomeLocation(PlayGrid **homeGrid, int gameSize){
    // Want to set up the Starting location at the dead center of the board. with a few execeptions
    srand(time(NULL));
    if(gameSize == 1){ // 1 by 1 grid
        homeGrid[0][0].isCurrentLocation = true;
    }
    else if(gameSize == 2){ // 2 by 2 grid
        int spot = rand() % 2;
        int spot2 = rand() % 2;
        homeGrid[spot][spot2].isCurrentLocation = true;
    }
    // odd number
    else if(gameSize % 2 == 1){
        //Find the center 
        int center = (gameSize - 1) / 2 + 1; // 5 - 1 = 4 / 2 = 2 + 1 = 3
        homeGrid[center-1][center-1].isCurrentLocation = true;
    }
    else{ // even number spawns you randomly
        int rand1 = rand() % (gameSize - 1);
        int rand2 = rand() % (gameSize - 1);
        homeGrid[rand1][rand2].isCurrentLocation = true;
    }  
}

static void GameSetUp_setRandomCastles(PlayGrid **homeGrid, int gameSize){
    srand(time(NULL));
    if(gameSize == 1){ // 1 by 1 grid
        printf("PlayGrid is too small to be able to add more items. No more space for a Castle.\n");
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
            int rand1 = rand() % gameSize;
            int rand2 = rand() % gameSize;
            if(!homeGrid[rand1][rand2].isCurrentLocation){
                homeGrid[rand1][rand2].isCastleTile = true;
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
static void GameSetUp_setRandomTowns(PlayGrid **homeGrid, int gameSize){
    srand(time(NULL));
    
    if(gameSize == 1){ // 1 by 1 grid
        printf("PlayGrid is too small to be able to add more items. No more space for a Town.\n");
    }
    else{
        int numberTownsToPlace = (gameSize * gameSize) / 9;
        while(numberTownsToPlace > 0){
            int rand1 = rand() % gameSize;
            int rand2 = rand() % gameSize;
            if(!homeGrid[rand1][rand2].isCastleTile && 
                !homeGrid[rand1][rand2].isCurrentLocation && 
                !homeGrid[rand1][rand2].isBossTile){
                    
                homeGrid[rand1][rand2].isTownTile = true;
                numberTownsToPlace--;
            }
        }
    }
}

static void GameSetUp_setBossMonster(PlayGrid **homeGrid, int gameSize){
    srand(time(NULL));
    
    if(gameSize == 1){ // 1 by 1 grid
        printf("PlayGrid is too small to be able to add more items. No more space for a Boss.\n");
    }
    else{
        int rand1 = rand() % gameSize;
        int rand2 = rand() % gameSize;
        if(!homeGrid[rand1][rand2].isCastleTile && !homeGrid[rand1][rand2].isCurrentLocation){
            homeGrid[rand1][rand2].isBossTile = true;
        }
    }
}

void GameSetUp_SetPlayGridToReady(PlayGrid **homeGrid, int gameSize){
    GameSetUp_setHomeLocation(homeGrid, gameSize);
    GameSetUp_setRandomCastles(homeGrid, gameSize);
    GameSetUp_setBossMonster(homeGrid, gameSize);
    GameSetUp_setRandomTowns(homeGrid, gameSize);
}