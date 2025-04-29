#include <stdbool.h>

#ifndef __types_H
#define __types_H

struct player {
    bool alive;
    char[30] typeClass;
    int hp;
    int currentDamage;
    int numHealthPotions;
    int mana;

};
typedef struct player Player;

struct enemy {
    bool alive;
    char[30] monsterName;
    char[30] monsterType;
    int hp;
    int damage;
    

};
typedef struct enemy Enemy;


#endif