package Game;

public class Types {
    public static class Weapon{
        private String name;
        private int damage;
        private double bonusDamage;

        public void Weapon_setName(String name){
            this.name = name;
        }

        public void Weapon_setDamage(int damage){
            this.damage = damage;
        }

        public void Weapon_setBonusDamage(double amount){
            bonusDamage = amount;
        }

// =====================================================

        public String Weapon_getName(){
            return name;
        }

        public int Weapon_getDamage(){
            return damage;
        }

        public double Weapon_getBonusDamage(){
            return bonusDamage;
        }
    }

    public static class Helmet{
        private String name;
        private int increaseHealth;
        private int increaseMana;
        private int increaseDamage;
        private double damageResistPercentage;

        public void Helmet_setName(String newName){
            name = newName;
        }

        public void Helmet_setIncreaseHealth(int hpUp){
            increaseHealth = hpUp;
        }

        public void Helmet_setIncreaseMana(int manaUp){
            increaseMana = manaUp;
        }

        public void Helmet_setIncreaseDamage(int dmgUp){
            increaseDamage = dmgUp;
        }

        public void Helmet_setDamageResistPercent(double dmgResistPercent){
            damageResistPercentage = dmgResistPercent;
        }
       
// =====================================================

        public String Helmet_getName(){
            return name;
        }

        public int Helmet_getIncreaseHP(){
            return increaseHealth;
        }

        public int Helmet_getMana(){
            return increaseMana;
        }

        public int Helmet_getIncreaseDMG(){
            return increaseDamage;
        }

        public double Helmet_getDamageResistPercent(){
            return damageResistPercentage;
        }
    }
    
    public static class Chest{
        private String name;
        private int increaseHealth;
        private int increaseMana;
        private int increaseDamage;
        private double damageResistPercentage;
        
        public void Chest_setName(String newName){
            name = newName;
        }

        public void Chest_setIncreaseHealth(int hpUp){
            increaseHealth = hpUp;
        }

        public void Chest_setIncreaseMana(int manaUp){
            increaseMana = manaUp;
        }

        public void Chest_setIncreaseDamage(int dmgUp){
            increaseDamage = dmgUp;
        }

        public void Chest_setDamageResistPercent(double dmgResistPercent){
            damageResistPercentage = dmgResistPercent;
        }
       
// =====================================================

        public String Chest_getName(){
            return name;
        }
        
        public int Chest_getIncreaseHP(){
            return increaseHealth;
        }

        public int Chest_getMana(){
            return increaseMana;
        }

        public int Chest_getIncreaseDMG(){
            return increaseDamage;
        }

        public double Chest_getDamageResistPercent(){
            return damageResistPercentage;
        }
    }
    
    public static class Legging{
        private String name;
        private int increaseHealth;
        private int increaseMana;
        private int increaseDamage;
        private double damageResistPercentage;
                
        public void Legging_setName(String newName){
            name = newName;
        }

        public void Legging_setIncreaseHealth(int hpUp){
            increaseHealth = hpUp;
        }

        public void Legging_setIncreaseMana(int manaUp){
            increaseMana = manaUp;
        }

        public void Legging_setIncreaseDamage(int dmgUp){
            increaseDamage = dmgUp;
        }

        public void Legging_setDamageResistPercent(double dmgResistPercent){
            damageResistPercentage = dmgResistPercent;
        }
       
// =====================================================

        public String Legging_getName(){
            return name;
        }
        
        public int Legging_getIncreaseHP(){
            return increaseHealth;
        }

        public int Legging_getMana(){
            return increaseMana;
        }

        public int Legging_getIncreaseDMG(){
            return increaseDamage;
        }

        public double Legging_getDamageResistPercent(){
            return damageResistPercentage;
        }
    }

    public static class Boots{
        private String name;
        private int increaseHealth;
        private int increaseMana;
        private int increaseDamage;
        private double damageResistPercentage;
                
        public void Boots_setName(String newName){
            name = newName;
        }

        public void Boots_setIncreaseHealth(int hpUp){
            increaseHealth = hpUp;
        }

        public void Boots_setIncreaseMana(int manaUp){
            increaseMana = manaUp;
        }

        public void Boots_setIncreaseDamage(int dmgUp){
            increaseDamage = dmgUp;
        }

        public void Boots_setDamageResistPercent(double dmgResistPercent){
            damageResistPercentage = dmgResistPercent;
        }
        
// =====================================================

        public String Boots_getName(){
            return name;
        }

        public int Boots_getIncreaseHP(){
            return increaseHealth;
        }

        public int Boots_getMana(){
            return increaseMana;
        }

        public int Boots_getIncreaseDMG(){
            return increaseDamage;
        }

        public double Boots_getDamageResistPercent(){
            return damageResistPercentage;
        }
    }

    public static class Enemy{
        private boolean isAlive;
        private String enemyName;
        private int hp;
        private int damage;
        private int type; //0: low, 1: mid, 2: high, 3: boss
        private double damageResistance;
        private String weakness;

        public void setIsEnemyAlive(boolean status){
            isAlive = status;
        }

        public void setEnemyName(String name){
            enemyName = name;
        }

        public void setEnemyHP(int health){
            hp = health;
        }

        public void setEnemyDamge(int damage){
            this.damage = damage;
        }

        /**
         * @param type 0: low, 1: mid, 2: high, 3: boss
         */
        public void setEnemyType(int type){
            this.type = type;
        }

        public void setEnemyDmgResist(double dmgResist){
            damageResistance = dmgResist;
        }

        public void setEnemyWeakness(String type){
            weakness = type;
        }

        // Getters

        public boolean getIsEnemyAlive(){
            return isAlive;
        }

        public String getEnemyName(){
            return enemyName;
        }

        public String getEnemyWeakness(){
            return weakness;
        }

        public int getEnemyHP(){
            return hp;
        }

        public int getEnemyDamage(){
            return damage;
        }

        public int getEnemyType(){
            return type;
        }

        public double getEnemDmgResist(){
            return damageResistance;
        }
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
        private int smithy;

        private int narrator;

        private double chanceOfPosSpread;
        private double chanceOfNegSpread;


        // Actual functions
        public void changeOfLikenessKing(int change){
            king += change;
        }

        public void changeOfLikenessGoodsMercs(int change){
            goodsMerchants += change;
        }

        public void changeOfLikenessSmithy(int change){
            smithy += change;
        }

        public void changeOfLikenessNarrator(int change){
            narrator += change;
        }

        // Setters

        public void setLikableKingScore(int score){
            king = score;
        }

        public void setLikableGoodsMercScore(int score){
            goodsMerchants = score;
        }

        public void setLikableSmithyScore(int score){
            smithy = score;
        }

        public void setLikableNarratorScore(int score){
            narrator = score;
        }

        public void setLikablePosSpreadChance(double chance){
            chanceOfPosSpread = chance;
        }

        public void setLikableNegSpreadChance(double chance){
            chanceOfNegSpread = chance;
        }

        // Getters
        public int getLikableKingScore(){
            return king;
        }

        public int getLikableGoodsMercScore(){
            return goodsMerchants;
        }

        public int getLikableSmithyScore(){
            return smithy;
        }

        public int getLikableNarratorScore(){
            return narrator;
        }

        public double getLikablePosSpreadChance(){
            return chanceOfPosSpread;
        }

        public double getLikableNegSpreadChance(){
            return chanceOfNegSpread;
        }
    }

    public static class PlayGrid{
        private boolean canMoveNorth;
        private boolean canMoveEast;
        private boolean canMoveSouth;
        private boolean canMoveWest;

        private boolean isCurrentLocation;
        private boolean visited;

        private boolean isCastleTile;
        private boolean isTownTile;
        private boolean isBossTile;

// ===================================================== Setters

        public void setCanMoveNorth(boolean status){
            canMoveNorth = status;
        }
        
        public void setCanMoveEast(boolean status){
            canMoveEast = status;
        }

        public void setCanMoveSouth(boolean status){
            canMoveSouth = status;
        }

        public void setCanMoveWest(boolean status){
            canMoveWest = status;
        }

        public void setIsCurrentLocation(boolean status){
            isCurrentLocation = status;
        }

        public void setHasVisited(boolean status){
            visited = status;
        }

        public void setCastleTile(boolean status){
            isCastleTile = status;
        }

        public void setTownTile(boolean status){
            isTownTile = status;
        }

        public void setBossTile(boolean status){
            isBossTile = status;
        }
// ===================================================== Getters

        public boolean getCanMoveNorth(){
            return canMoveNorth;
        }
        
        public boolean getCanMoveEast(){
            return canMoveEast;
        }

        public boolean getCanMoveWest(){
            return canMoveWest;
        }

        public boolean getCanMoveSouth(){
            return canMoveSouth;
        }
       
        public boolean getIsCurrentLocation(){
            return isCurrentLocation;
        }
        
        public boolean getHasVisited(){
            return visited;
        }

        public boolean getIsCastleTile(){
            return isCastleTile;
        }

        public boolean getIsTownTile(){
            return isTownTile;
        }

        public boolean getIsBossTile(){
            return isBossTile;
        }
    }

    public static class Player {
        private boolean isAlive;
        private boolean canRest;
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

// ===================================================== Setters

        public void setIsAlive(boolean temp){
            isAlive = temp;
        }

        public void setCanRest(boolean temp){
            canRest = temp;
        }

        public void setTypeClass(String temp){
            typeClass = temp;
        }

        public void setCurrHP(int temp){
            currentHP = temp;
        }

        public void setMaxHP(int temp){
            MAXHP = temp;
        }

        public void setNumHealthPots(int amount){
            numHealthPotions = amount;
        }

        public void setCurrGold(int amount){
            currentGold = amount;
        }

        public void setMana(int mana){
            this.mana = mana;
        }

        public void setSpellSlots(int amount){
            spellSlots = amount;
        }

// ===================================================== Getters
        
        public boolean getIsAlive(){
            return isAlive;
        }

        public boolean getCanRest(){
            return canRest;
        }

        public String getTypeClass(){
            return typeClass;
        }

        public int getCurrHP(){
            return currentHP;
        }

        public int getMaxHP(){
            return MAXHP;
        }

        public int getNumHealthPots(){
            return numHealthPotions;
        }

        public int getCurrGold(){
            return currentGold;
        }

        public int getMana(){
            return mana;
        }

        public int getSpellSlots(){
            return spellSlots;
        }
    }
}
