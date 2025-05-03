#include <stdio.h>
#include <stdlib.h>

#include "types.h"
void InformationPrints_PrintGameField(PlayGrid **homeGrid, int gameSize){
    for(int i = 0; i < gameSize; i++){
        for(int j = 0; j < gameSize; j++){
            if(homeGrid[i][j].isCurrentLocation){
                printf("[x] ");
            }
            else if(homeGrid[i][j].isCastleTile && homeGrid[i][j].visited){
                printf("[C] ");
            }
            else if(homeGrid[i][j].isTownTile && homeGrid[i][j].visited){
                printf("[T] ");
            }
            else if(homeGrid[i][j].isBossTile && homeGrid[i][j].visited){
                printf("[B] ");
            }
            else{
                printf("[ ] ");
            }
        }
        printf("\n");
    }
}

void InformationPrints_CoolInformation(){
    printf("Here is some cool information about this project:");
    printf("\tHow many files: 14");
    printf("\tHow many custom lines:");
    printf("\tTotal lines of code: ");
}

void InformationPrints_Acknowledgments(){

}