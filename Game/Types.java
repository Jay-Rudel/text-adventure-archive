package Game;

public class Types {
    public static class Weapon{
        private String name;
        private int damage;
        private double bonusDamage;
    }

    public static class Helmet{
        private String name;
        private int increaseHealth;
        private int increaseMana;
        private int increaseDamage;
        private double damageResistPercentage;
    }
    
    public static class Chest{
        private String name;
        private int increaseHealth;
        private int increaseMana;
        private int increaseDamage;
        private double damageResistPercentage;
    }
    
    public static class Legging{
        private String name;
        private int increaseHealth;
        private int increaseMana;
        private int increaseDamage;
        private double damageResistPercentage;
    }

    public static class Boots{
        private String name;
        private int increaseHealth;
        private int increaseMana;
        private int increaseDamage;
        private double damageResistPercentage;
    }

    public static class Enemy{
        private Boolean isAlive;
        private String MonsterName;
        private int hp;
        private int damge;
        private double damageResistance;
        private String weakness;
    }

    public static class Armor{
        private Helmet helm;
        private Chest chest;
        private Legging legs;
        private Boots boots;
    }

    public static class Likable{
        private int king;
        private int goodsMerchants;
        private int Smithy;

        private int Narrator;

        private double chanceOfPosSpread;
        private double chanceOfNegSpread;
    }

    public static class PlayGrid{
        private Boolean canMoveNorth;
        private Boolean canMoveEast;
        private Boolean canMoveSouth;
        private Boolean canMoveWest;

        private Boolean isCurrentLocation;
        private Boolean visited;

        private Boolean isCastleTile;
        private Boolean isTownTile;
        private Boolean isBossTile;
    }

    public static class Player {
        private Boolean isAlive;
        private Boolean canRest;
        private String typeClass;
        private int currentHP;
        private int MAXHP; // Can be modified based on equipement armor
        private int numHealthPotions;
        private int currentGold;

        private int mana;
        private int spellSlots;

        private Armor armorSet;
        private double OverallDamageResistance; //Total Damage Resistance of all armor
        Weapon usingWeapon;

        private Likable friendly;
    }
}
