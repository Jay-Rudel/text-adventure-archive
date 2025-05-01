#include "ClassTypes.c"
#include "types.h"

#include <stdlib.h>
#include <stdio.h>

void PlayerCMDS_Setup(User *player){
    //Armor

    //Weapon

    //Friendly
    player->friendly.chanceOfNegSpread = 0.3; // 3 %
    player->friendly.chanceOfPosSpread = 0.3; // 3 %
    player->friendly.goodsMerchants = 0; // Neutral
    player->friendly.Smithie = 0;
    player->friendly.king = 0;
    player->friendly.narrator = 100; // Starts at max and can go down
    //Normal Setup
    player->isAlive = true;
    player->canRest = true;
    player->currentHP = 100;
    player->MAXHP = 100;
    player->currentGold = 50;
    player->numHealthPotions = 10;

    player->mana = 100;
    player->spellSlots = 10;

    player->OverallDamageResistance = 0;
}

void PlayerCMDS_UseHealthPotion(User *player){
    if(player->numHealthPotions > 0){
        if(player->currentHP == player->MAXHP){
            printf("Health potion will have no effect. Potion was not used.\n");
            return;
        }

        player->currentHP += 20;
        player->numHealthPotions--;
        
        if(player->currentHP > player->MAXHP){
            player->currentHP = player->MAXHP;
        }
    }
    else{
        printf("Unforuntatly you don't have any health potions that you can use.\n");
    }
}

void PlayerCMDS_ChosingClass(User *player){
    bool classChosen = false;

    while(classChosen == false){
        printf("Time to choose a class. \n");
    }
}

/**
 * This is a template formula. This does not do any code. DON'T USE THIS CODE
 */
static void PlayerCMDS_Template(User *player){

}

/**
 * @param amount can be both negative or positive
 */
static void PlayerCMDS_StaticAddFriendly(User *player, int amount){

}
