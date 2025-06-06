package Game.Player;

import Game.Player.Armor;
import Game.Player.Likeable;

public class Player {
        private String playerName;
        private boolean isAlive;
        private boolean canRest;
        private String typeClass;
        private int currentHP;
        private int MAXHP; // Can be modified based on equipement armor
        private int numHealthPotions;
        private int currentGold;

        private int mana;
        private int maxMana;
        private int spellSlots;

        public Armor armorSet;
        private double OverallDamageResistance; //Total Damage Resistance of all armor
        Weapon usingWeapon;

        public Likeable friendly;

        private int lvl;
        private int xpNeeded;
        private int currentXP;

        private String rights;

        public Player(){
            this.isAlive = true;
            this.canRest = true;
            this.typeClass = "";
            this.currentHP = 100;
            this.MAXHP = 100;
            this.numHealthPotions = 10;
            this.currentGold = 50;

            this.mana = 100;
            this.spellSlots = 10;
            this.lvl = 1;
            this.xpNeeded = 1260; 
            this.currentXP = 0;
            this.rights = "none";

            this.friendly = new Likeable();
        }

// ===================================================== Setters

        public void setPlayerName(String name){
            playerName = name;
        }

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

        public void setMaxMana(int maxMana){
            this.maxMana = maxMana;
        }

        public void setSpellSlots(int amount){
            spellSlots = amount;
        }

        public void setLevel(int lvl){
            this.lvl = lvl;
        }

        public void setNeededXP(int amount){
            this.xpNeeded = amount;
        }
        
        public void setCurrentXP(int amount){
            this.currentXP = amount;
        }

        public void setRights(String rights){
            this.rights = rights;
        }

// ===================================================== Getters
        
        public String getName(){
            return playerName;
        }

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

        public int getMaxMana(){
            return maxMana;
        }

        public int getSpellSlots(){
            return spellSlots;
        }

        public int getCurrXP(){
            return currentXP;
        }

        public int getNeededXP(){
            return xpNeeded;
        }

        public int getLvl(){
            return lvl;
        }

        public String getRights(){
            return rights;
        }
}