// This will be the main file for the game :)
// #include "EnemyTypes.c"
// #include "ClassTypes.c"
// #include "EnemyFight.c"
#include "prints.c"
#include "GameSettingUp.c"
#include "types.h"

#include <stdlib.h>
#include <stdio.h>

int main(){
    int gameSize;
    
    printf("Please enter a size for the play area: ");
    scanf("%d", &gameSize);

    PlayGrid **playArea = malloc(gameSize * sizeof(PlayGrid*));
    if (playArea == NULL) {
        perror("Row malloc failed");
        exit(EXIT_FAILURE);
    }

    for (int i = 0; i < gameSize; i++) {
        playArea[i] = malloc(gameSize * sizeof(PlayGrid));
        if (playArea[i] == NULL) {
            perror("Column malloc failed");
            exit(EXIT_FAILURE);
        }
    }
    

    for(int i = 0; i < gameSize - 1; i++){
        for(int j = 0; j < gameSize - 1; j++){
            playArea[i][j].currentLocation = false;

            playArea[i][j].canMoveNorth = true;
            playArea[i][j].canMoveEast = true;
            playArea[i][j].canMoveSouth = true;
            playArea[i][j].canMoveWest = true;
            
            playArea[i][j].isCastle = false;
            playArea[i][j].isTown = false;
            playArea[i][j].visited = false;



            if(i == 0){
                playArea[0][j].canMoveNorth = false;
            }
            if(i == gameSize - 1){
                playArea[i][j].canMoveSouth = false;
            }
        }
        //need to set up the edge cases :)
        // North side is when the row = 0;
        // if(i == 0){
        //     playArea
        // }
        // playArea[i][0] = ;
        // playArea[i][0] = ;
    }
    // Set the Home location
    // Set random castle(s)
    // Set random town(s)

    setHomeLocation(playArea, gameSize);
    //setRandomCastles(playArea, gameSize);
    //setRandomTowns(playArea, gameSize);
    printGameField(playArea, gameSize);
}
