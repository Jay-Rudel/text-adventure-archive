#include "types.h"
#include <stdlib.h>

void setHomeLocation(PlayGrid **homeGrid, int gameSize){
    // Want to set up the Starting location at the dead center of the board. with a few execeptions
    if(gameSize == 1){ // 1 by 1 grid
        homeGrid[0][0].currentLocation = true;
    }
    if(gameSize == 2){ // 2 by 2 grid
        int spot = rand() % 2;
        int spot2 = rand() % 2;
        homeGrid[spot][spot2].currentLocation = true;
    }
    // odd number
    if(gameSize % 2 == 1){
        //Find the center 
        int center = (gameSize - 1) / 2 + 1; // 5 - 1 = 4 / 2 = 2 + 1 = 3
        homeGrid[center-1][center-1].currentLocation = true;
    }
    else{ // even number

    }
    
}