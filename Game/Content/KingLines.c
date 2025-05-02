#include "../types.h"

void kingGreating(User*player){
    int randomGreeting; //Total number of choices within the greeting pool 

    if(player->friendly.king > 100){ // King likes you! good job!

    }
    else if(player->friendly.king >50){ // King doesnt hate you but doesnt fully like you either

    }
    else if(player->friendly.king > -50 && player->friendly.king < 50){ // Completely Neutral

    }
    else if(player->friendly.king < -50){ // upset at the player but doesnt neccessarly want to kill you

    }
    else if(player->friendly.king < -100){ // King is pissed off with you
        printf("HOW DARE YOU COME HERE AGAIN. GUARDS! BRING THEM TO THE DUNGEONS! \n");
        printf("OH? Have you come back to face your exucution? \n");

    }
}