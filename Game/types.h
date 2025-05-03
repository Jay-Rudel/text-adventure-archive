#include <stdbool.h>

#ifndef __types_H
#define __types_H

struct weapon {
    char name[30];
    int damage;
    double bonusDamage;
};
typedef struct weapon Weapon;

struct helment {
    char helmName[30];
    int increaseHealth;
    double totalDamageResist;
    int increaseMana; //Can have this
    int increaseDamage; //can have this
};
typedef struct helment typeHelm;

struct chest {
    char chestName[30];
    int increaseHealth;
    double totalDamageResist;
    int increaseMana; //Can have this
    int increaseDamage; //can have this
};
typedef struct chest typeChest;

struct legging {
    char leggingName[30];
    int increaseHealth;
    double totalDamageResist;
    int increaseMana; //Can have this
    int increaseDamage; //can have this
};
typedef struct legging typeLegs;

struct boots {
    char bootName[30];
    int increaseHealth;
    double totalDamageResist;
    int increaseMana; //Can have this
    int increaseDamage; //can have this
};
typedef struct boots typeBoots;

struct enemy {
    bool isAlive;
    char monsterName[30];
    int monsterType; //0: low, 1: mid, 2: high, 3: boss
    int hp;
    int damage;
    double damageResistance;
    char weakness[30]; //Fire, Water, 
};
typedef struct enemy Enemy;

struct grid {
    bool canMoveNorth;
    bool canMoveEast;
    bool canMoveSouth;
    bool canMoveWest;

    bool isCurrentLocation;
    bool visited;

    bool isCastleTile;
    bool isTownTile;
    bool isBossTile;
};
typedef struct grid PlayGrid;

struct armor {
    typeHelm helm;
    typeChest chest;
    typeLegs legs;
    typeBoots boots;
};
typedef struct armor Armor;

struct likiness{
    int king; // Do you want to lose your head?
    int goodsMerchants; // make things cheaper? or more expensive
    int Smithie; // make things cheaper? or more expensive
    
    int narrator; // Dont be mean to the narrator

    double chanceOfPosSpread; // Chance of positive spread
    double chanceOfNegSpread; // Chance of negative spread
};
typedef struct likiness Friendly;

struct player {
    bool isAlive;
    bool canRest;
    char typeClass[30];
    int currentHP;
    int MAXHP; // Can be modified based on equipement armor
    int numHealthPotions;
    int currentGold;

    int mana;
    int spellSlots;

    Armor armorSet;
    double OverallDamageResistance; //Total Damage Resistance of all armor
    Weapon usingWeapon;

    Friendly friendly; // How friendly you are to other people
};
typedef struct player User;

#endif