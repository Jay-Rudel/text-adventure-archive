#include "types.h"
#include "Content/ShopKeepLines.c"
#include <stdlib.h>
#include <stdio.h>

void GoodMerchant(User *player){
    int annoyLevel = player->friendly.goodsMerchants;
    char choice[] = "";

    if(annoyLevel > 0){
        if(annoyLevel > 50){
            while(choice != "leave"){
        
            }
        }
        else if(annoyLevel > 85){
            while(choice != "leave"){
        
            }
        }
        else if(annoyLevel > 100){
            while(choice != "leave"){
        
            }
        }
    }
    else if(annoyLevel < 0){
        if(annoyLevel < -50){
            while(choice != "leave"){
        
            }
        }
        else if(annoyLevel < -85){
            while(choice != "leave"){
        
            }
        }
        else if(annoyLevel < -100){
            while(choice != "leave"){
                printf("Well look who it is. What is it that you need today?\n");
                
            }
        }
    }
}

void SmithieMerchant(User *player){
    int annoyLevel = player->friendly.Smithie;
    char choice[] = "";

    if(annoyLevel > 0){
        if(annoyLevel > 50){
            while(choice != "leave"){
        
            }
        }
        else if(annoyLevel > 85){
            while(choice != "leave"){
        
            }
        }
        else if(annoyLevel > 100){
            while(choice != "leave"){
        
            }
        }
    }
    else if(annoyLevel < 0){
        if(annoyLevel < -50){
            while(choice != "leave"){
        
            }
        }
        else if(annoyLevel < -85){
            while(choice != "leave"){
        
            }
        }
        else if(annoyLevel < -100){
            while(choice != "leave"){
        
            }
        }
    }
}