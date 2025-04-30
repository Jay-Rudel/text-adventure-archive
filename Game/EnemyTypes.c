#include "types.h"
#include <stdlib.h>

/**
 * choice: if 0 then it will randomize
 */
void LowTier(Enemy *newEnemy, int choice){
    newEnemy->monsterType = 0;
}

/**
 * choice: if 0 then it will randomize
 */
void MidTier(Enemy *newEnemy, int choice){
    newEnemy->monsterType = 1;
}

/**
 * choice: if 0 then it will randomize
 */
void HighTier(Enemy *newEnemy, int choice){
    newEnemy->monsterType = 2;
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
    }
    else if(randomNumber == 2){
        strcpy(newEnemy->monsterName, "Dark Lich");
    }
    else if(randomNumber == 3){
        strcpy(newEnemy->monsterName, "Dragon");
    }
    else if(randomNumber == 4){
        strcpy(newEnemy->monsterName, "Naga");
    }
    else{
        strcpy(newEnemy->monsterName, "Necromancer");
    }

    newEnemy->monsterType = 3;
    newEnemy->damage = 25;
    newEnemy->hp = 500;
    newEnemy->isAlive = true;
    newEnemy->damageResistance = 0.3; // 30% damage Resist. If hit for 100 only 70 actually gets applied;
} 