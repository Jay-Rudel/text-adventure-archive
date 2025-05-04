#include "../types.h"
#include <stdio.h>

void SmithyLines_Greating(User *player){
    int randomChoice; // Total number of options within each section: 3+ 

    if(player->friendly.Smithie > 100){ // Smithy likes you! good job!
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.Smithie >50){ // Smithy doesnt hate you but doesnt fully like you either
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.Smithie > -50 && player->friendly.Smithie < 50){ // Completely Neutral
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.Smithie < -50){ // upset at the player but doesnt neccessarly want to kill you
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.Smithie < -100){ // Smithy is pissed off with you
        printf("");
        printf("");
        printf("");
    }
}

void SmithyLines_Leaving(User *player){
    int randomChoice; // Total number of options within each section: 3+ 

    if(player->friendly.Smithie > 100){ // Smithy likes you! good job!
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.Smithie >50){ // Smithy doesnt hate you but doesnt fully like you either
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.Smithie > -50 && player->friendly.Smithie < 50){ // Completely Neutral
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.Smithie < -50){ // upset at the player but doesnt neccessarly want to kill you
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.Smithie < -100){ // Smithy is pissed off with you
        printf("");
        printf("");
        printf("");
    }
}

// =============================================================================== //

/**
 * The following code is a template. This is can not be used outside this file.
 * On its own this function does nothing. You must change and provide things for it to work.
 */
static void SmithyLines_Template(User *player){
    int randomChoice; // Total number of options within each section: 3+ 
    //This template has an example of at least 3 options

    if(player->friendly.Smithie > 100){ // Smithy likes you! good job!
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.Smithie >50){ // Smithy doesnt hate you but doesnt fully like you either
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.Smithie > -50 && player->friendly.Smithie < 50){ // Completely Neutral
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.Smithie < -50){ // upset at the player but doesnt neccessarly want to kill you
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.Smithie < -100){ // Smithy is pissed off with you
        printf("");
        printf("");
        printf("");
    }
}