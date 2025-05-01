// This will be the main file for the game :)
// #include "EnemyTypes.c"
// #include "EnemyFight.c"
#include "ShopKeep.c"
#include "prints.c"
#include "GameSettingUp.c"
#include "PlayerCMDS.c"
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
            if(j == 0){
                playArea[i][0].canMoveWest = false;
            }
            if(j == gameSize - 1){
                playArea[i][j].canMoveEast = false;
            }
        }
    }
    setHomeLocation(playArea, gameSize);
    setRandomCastles(playArea, gameSize);
    setRandomTowns(playArea, gameSize);
    printGameField(playArea, gameSize);

    // Time to start sorting the game
    User *player = (User *)malloc(sizeof(User));

    if(player == NULL) {
        fprintf(stderr, "Memory allocation failed\n");
        exit(EXIT_FAILURE);
    }
    
    PlayerCMDS_Setup(player);

    // Currently this is ran so makes it so we skip the forever circle
    char choice[30] = "quit";
    while(player->isAlive && choice != "quit"){
        if(choice == "enter"){ //when prompted to go into a shop keep 
            SmithieMerchant(player);
            // OR
            GoodMerchant(player);
        }
    }
}
