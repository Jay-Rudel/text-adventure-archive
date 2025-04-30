// This will be the main file for the game :)
// #include "EnemyTypes.c"
// #include "ClassTypes.c"
// #include "EnemyFight.c"
#include "types.h"

#include <stdlib.h>
#include <stdio.h>

int main(){
    int gameSize;
    
    printf("Please enter a size for the play area:");
    scanf("%d", &gameSize);
    PlayGrid playArea[gameSize][gameSize];

    for(int i = 0; i < gameSize - 1; i++){
        for(int j = 0; j < gameSize - 1; j++){
            playArea[i][j].currentLocation = false;

            playArea[i][j].canMoveNorth = true;
            playArea[i][j].canMoveEast = true;
            playArea[i][j].canMoveSouth = true;
            playArea[i][j].canMoveWest = true;
            
            playArea[i][j].isCastle = false;
            playArea[i][j].isTown = false;



            if(i == 0){
                playArea[0][j].canMoveNorth = false;
            }
            if(i == gameSize - 1){
                playArea[i][j].canMoveSouth = false;
            }

            if(i == (gameSize - 1) / 2 && j == (gameSize - 1) / 2){
                playArea[i][j].currentLocation = true;
            }
        }

        //need to set up the edge cases :)
        // North side is when the row = 0;
        if(i == 0){
            playArea
        }
        playArea[i][0] = ;
        playArea[i][0] = ;
    }
}
