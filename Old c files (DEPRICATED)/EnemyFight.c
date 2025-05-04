#include "types.h"

void BossFight(Enemy *boss){

}

void enemyFight(Enemy *enemy){
    int type = enemy->monsterType;
    char choice[30];

    printf("You have encountered a %s. Good luck in your fight.", enemy->monsterName);
    while(enemy->isAlive == true){
        choice = "";
        printf("Your enemy has %d health remaining. What would you like to do? (fight, run, heal)", enemy->hp);
        fgets();
        
        if(choice == "fight"){
            printf("You have chosen to fight. How would you like to engage?");
            fgets();
        }
        else if(choice == "run"){

        }
        else if(choice == "heal"){

        }
        else{
            printf("Hmm. That doesnt seem like a choice that you have here. Try to chose between fighting, running, or healing at this time");
            printf("So what would you like to do?");
        }
    }
}