#include <stdio.h>
#include <stdlib.h>

#include "types.h"
void printGameField(PlayGrid **homeGrid, int gameSize){

    for(int i = 0; i < gameSize; i++){
        for(int j = 0; j < gameSize; j++){
            if(homeGrid[i][j].currentLocation){
                printf("[x] ");
            }
            else if(homeGrid[i][j].isCastle){
                printf("[C] ");
            }
            else if(homeGrid[i][j].isTown){
                printf("[T] ");
            }
            else if(homeGrid[i][j].visited){
                printf("[v] ");
            }
            else{
                printf("[ ] ");
            }
        }
        printf("\n");
    }
}