#include "../types.h"
#include <stdio.h>

/**
 * What the king will say when it enters the castle
 */
void KingLines_Greating(User *player){
    int randomGreeting; // Total number of options within each section: 6 rand() % 6 + 1 will make a 1-6;

    if(player->friendly.king > 100){ // King likes you! good job!
        printf("Ahh there you are! My day just keeps getting brighter!");
        printf("");
        printf("");
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king >50){ // King doesnt hate you but doesnt fully like you either
        printf("The line you walk is thin, yet you have kept your balance. Good work.\n");
        printf("You have proven worthy. Let us see if you keep doing so.\n");
        printf("");
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king > -50 && player->friendly.king < 50){ // Completely Neutral
        printf("I see you. Speak or begone.\n");
        printf("Don't waste my time, I am very busy.\n");
        printf("State your business. I have things to attend to.\n");
        printf("You have an audience, say what you need to say, I am listening.\n");
        printf("You have been granted minutes, not my favor. Say what you need to and be gone. I have things to do.\n");
        printf("We are not ally nor foe—though your next words may change that.\n");
    }
    else if(player->friendly.king < -50){ // upset at the player but doesnt neccessarly want you to die
        printf("");
        printf("");
        printf("");
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king < -100){ // King is pissed off with you
        printf("Even silence would be better company. \n");
        printf("OH? Have you come back to face your exucution? \n");
        printf("Ah the gods have seem to forsaken me, because you still live.\n");
        printf("You dare darken my delightful day once again?\n");
        printf("The jester returns at last. and yet no one is laughing.\n");
        printf("You seem to be very brave, or very foolish to show your face so soon.\n");
    }
}

/**
 * What the king will say when the player leaves the castle.
 */
static void KingLines_PlayerLeaving(User *player){
    int randomChoice; // Total number of options within each section: 3+ 

    if(player->friendly.king > 100){ // King likes you! good job!
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king >50){ // King doesnt hate you but doesnt fully like you either
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king > -50 && player->friendly.king < 50){ // Completely Neutral
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king < -50){ // upset at the player but doesnt neccessarly want to kill you
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king < -100){ // King is pissed off with you
        printf("");
        printf("");
        printf("");
    }
}

// =============================================================================== //

/**
 * What the king will say when the player starts a brand new quest
 */
void KingLines_StartingQuest(User *player){
    int randomChoice; // Total number of options within each section: 3+ 

    if(player->friendly.king > 100){ // King likes you! good job!
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king >50){ // King doesnt hate you but doesnt fully like you either
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king > -50 && player->friendly.king < 50){ // Completely Neutral
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king < -50){ // upset at the player but doesnt neccessarly want to kill you
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king < -100){ // King is pissed off with you
        printf("");
        printf("");
        printf("");
    }
}

/**
 * What the king will say when a player returns to the castle while a quest is still going
 */
void KingLines_ReturnsWhileOnQuest(User *player){
    int randomChoice; // Total number of options within each section: 3+ 

    if(player->friendly.king > 100){ // King likes you! good job!
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king >50){ // King doesnt hate you but doesnt fully like you either
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king > -50 && player->friendly.king < 50){ // Completely Neutral
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king < -50){ // upset at the player but doesnt neccessarly want to kill you
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king < -100){ // King is pissed off with you
        printf("");
        printf("");
        printf("");
    }
}

void KingLines_LeavingWhileOnQuest(User *player){
    int randomChoice; // Total number of options within each section: 3+ 

    if(player->friendly.king > 100){ // King likes you! good job!
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king >50){ // King doesnt hate you but doesnt fully like you either
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king > -50 && player->friendly.king < 50){ // Completely Neutral
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king < -50){ // upset at the player but doesnt neccessarly want to kill you
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king < -100){ // King is pissed off with you
        printf("");
        printf("");
        printf("");
    }
}

/**
 * What the king will randomly say when a player completes a quest
 */
void KingLines_ReturnsAtEndOfQuest(User *player){
    int randomChoice; // Total number of options within each section: 3+ 
    //This template has an example of at least 3 options

    if(player->friendly.king > 100){ // King likes you! good job!
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king >50){ // King doesnt hate you but doesnt fully like you either
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king > -50 && player->friendly.king < 50){ // Completely Neutral
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king < -50){ // upset at the player but doesnt neccessarly want to kill you
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king < -100){ // King is pissed off with you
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
static void KingLines_Template(User *player){
    int randomChoice; // Total number of options within each section: 3+ 
    //This template has an example of at least 3 options

    if(player->friendly.king > 100){ // King likes you! good job!
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king >50){ // King doesnt hate you but doesnt fully like you either
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king > -50 && player->friendly.king < 50){ // Completely Neutral
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king < -50){ // upset at the player but doesnt neccessarly want to kill you
        printf("");
        printf("");
        printf("");
    }
    else if(player->friendly.king < -100){ // King is pissed off with you
        printf("");
        printf("");
        printf("");
    }
}