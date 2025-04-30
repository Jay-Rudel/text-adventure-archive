#include "types.h"
#include <stdlib.h>

/**
 * choice: if 0 then it will randomize
 */
void LowTier(Enemy *newEnemy, int choice){

}

/**
 * choice: if 0 then it will randomize
 */
void MidTier(Enemy *newEnemy, int choice){

}

/**
 * choice: if 0 then it will randomize
 */
void HighTier(Enemy *newEnemy, int choice){

}

/**
 * choice: if 0 then it will randomize
 * 1: Frost Lich
 * 2: Dark Lich
 * 3: Dragon
 * 4: Naga
 * 5: Necramancer
 */
void bosses(Enemy *newEnemy, int choice){
    int randomNumber;
    if(choice == 0){
        randomNumber = choice;
    }
    else{
        randomNumber = rand() % 5;
        randomNumber++;
    }
    
    if(randomNumber == 1){
        strcpy(newEnemy->monsterName, "Frost Lich");
        strcpy(newEnemy->monsterType, "Boss");
    }
    else if(randomNumber == 2){
        strcpy(newEnemy->monsterName, "Dark Lich");
        strcpy(newEnemy->monsterType, "Boss");
    }
    else if(randomNumber == 3){
        strcpy(newEnemy->monsterName, "Dragon");
        strcpy(newEnemy->monsterType, "Boss");
    }
    else if(randomNumber == 4){
        strcpy(newEnemy->monsterName, "Naga");
        strcpy(newEnemy->monsterType, "Boss");
    }
    else{
        strcpy(newEnemy->monsterName, "Necromancer");
        strcpy(newEnemy->monsterType, "Boss");
    }

    newEnemy->damage = 25;
    newEnemy->hp = 500;
    newEnemy->isAlive = true;
    newEnemy->damageResistance = 0.3; // 30% damage Resist. If hit for 100 only 70 actually gets applied;
} 