#include <stdbool.h>

#ifndef __types_H
#define __types_H

struct player {
    bool isAlive;
    bool canRest;
    char typeClass[30];
    int currentHP;
    int MAXHP; // Can be modified based on equipement armor
    int numHealthPotions;

    int mana;
    int spellSlots;

    Armor armorSet;
    double OverallDamageResistance; //Total Damage Resistance of all armor
    Weapon usingWeapon;
};
typedef struct player Player;

struct weapon {
    char name[30];
    int damage;
    double bonusDamage;
};
typedef struct weapon Weapon;

struct armor {
    typeHelm helm;
    typeChest chest;
    typeLegs legs;
    typeBoots boots;
};
typedef struct armor Armor;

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
    char monsterType[30];
    int hp;
    int damage;
    double damageResistance;
    char weakness[30]; //Fire, Water, 
};
typedef struct enemy Enemy;

#endif