#include "../types.h"
#include <stdio.h>

void ShopKeepersGreating(User *player){
    int randomChoice; // Total number of options within each section: 3+ 

    if(player->friendly.goodsMerchants > 100){ // Shope Keepers likes you! good job!
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.goodsMerchants >50){ // Shop Keepers dont hate you but dont fully like you either
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.goodsMerchants > -50 && player->friendly.goodsMerchants < 50){ // Completely Neutral
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.goodsMerchants < -50){ // upset at the player but doesnt neccessarly want to kill you
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.goodsMerchants < -100){ // Shop Keeers are pissed off with you
        printf("");
        printf("");
        printf("");
    }
}

void ShopKeepersLeaving(User *player){
    int randomChoice; // Total number of options within each section: 3+ 

    if(player->friendly.goodsMerchants > 100){ // Shope Keepers likes you! good job!
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.goodsMerchants >50){ // Shop Keepers dont hate you but dont fully like you either
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.goodsMerchants > -50 && player->friendly.goodsMerchants < 50){ // Completely Neutral
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.goodsMerchants < -50){ // upset at the player but doesnt neccessarly want to kill you
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.goodsMerchants < -100){ // Shop Keeers are pissed off with you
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
static void ShopKeeperLines_Template(User *player){
    int randomChoice; // Total number of options within each section: 3+ 
    //This template has an example of at least 3 options

    if(player->friendly.goodsMerchants > 100){ // Shope Keepers likes you! good job!
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.goodsMerchants >50){ // Shop Keepers dont hate you but dont fully like you either
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.goodsMerchants > -50 && player->friendly.goodsMerchants < 50){ // Completely Neutral
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.goodsMerchants < -50){ // upset at the player but doesnt neccessarly want to kill you
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.goodsMerchants < -100){ // Shop Keeers are pissed off with you
        printf("");
        printf("");
        printf("");
    }
}