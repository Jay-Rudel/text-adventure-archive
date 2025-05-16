package Game;
import Game.Types.*;

public class PlayerCMDS {
    public static void PlayerCMDS_Setup(Player player){
        // Armor

        // Weapon

        // Friendly
        // player->friendly.chanceOfNegSpread = 0.3; // 3 %
        // player->friendly.chanceOfPosSpread = 0.3; // 3 %
        // player->friendly.goodsMerchants = 0; // Neutral
        // player->friendly.Smithie = 0;
        // player->friendly.king = 0;
        // player->friendly.narrator = 100; // Starts at max and can go down
        // Normal Setup;
        player.setIsAlive(true);
        player.setCanRest(true);
        player.setCurrHP(100);
        player.setMaxHP(100);
        player.setCurrGold(50);
        player.setNumHealthPots(10);

        player.setMana(100);
        player.setSpellSlots(10);

        player.setOverallResist(0);
    }

    /**
     * Calculates total damage and returns 
     * @param player - The player
     * @return the total amount of damage
     */
    public static int PlayerCMDS_TotalDMG(Player player){
        int totalDmg = 0;
        totalDmg += player.usingWeapon.Weapon_getDamage();
        totalDmg += player.armorSet.boots.Boots_getIncreaseDMG();
        totalDmg += player.armorSet.chest.Chest_getIncreaseDMG();
        totalDmg += player.armorSet.helm.Helmet_getIncreaseDMG();
        totalDmg += player.armorSet.legs.Legging_getIncreaseDMG();

        return totalDmg;
    }

    /**
     * Calculates the total amount of health a player will have
     * @param player - The player
     * @return total health using
     */
    public static int PlayerCMDS_gettotalHealth(Player player){
        int health = 0;
        health += player.getMaxHP();
        health += player.armorSet.boots.Boots_getIncreaseHP();
        health += player.armorSet.chest.Chest_getIncreaseHP();
        health += player.armorSet.helm.Helmet_getIncreaseHP();
        health += player.armorSet.legs.Legging_getIncreaseHP();
        return health;
    }

    /**
     * Sets up the max health of a player
     * @param player
     */
    public static void PlayerCMDS_setTotalHealth(Player player){
        player.setMaxHP(PlayerCMDS_gettotalHealth(player));
    }

    /**
     * Caclulates the total amount dmg resist that a player has
     * @param player - The player
     * @return total dmgResist
     */
    public static double PlayerCMDS_totalDMGResist(Player player){
        double dmgResist = 0.0;
        // dmgResist += player.
        dmgResist += player.armorSet.boots.Boots_getDamageResistPercent();
        dmgResist += player.armorSet.legs.Legging_getDamageResistPercent();
        dmgResist += player.armorSet.chest.Chest_getDamageResistPercent();
        dmgResist += player.armorSet.helm.Helmet_getDamageResistPercent();

        return dmgResist;
    }

    public static void PlayerCMDS_setTotalDMGResist(Player player){
        // player.
    }

    public static void PlayerCMDS_UseHealthPotion(Player player){
        // if(player->numHealthPotions > 0){
        //     if(player->currentHP == player->MAXHP){
        //         printf("Health potion will have no effect. Potion was not used.\n");
        //         return;
        //     }
    
        //     player->currentHP += 20;
        //     player->numHealthPotions--;
            
        //     if(player->currentHP > player->MAXHP){
        //         player->currentHP = player->MAXHP;
        //     }
        // }
        // else{
        //     printf("Unforuntatly you don't have any health potions that you can use.\n");
        // }
    }

    /**
     * @param amount can be both negative or positive
     */
    static void PlayerCMDS_StaticAddFriendly(Player player, int amount){

    }

    /**
     * This is a template formula. This does not do any code. DON'T USE THIS CODE
     */
    @SuppressWarnings("Unused")
    static void PlayerCMDS_Template(Player player){

    }
}