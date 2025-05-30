package Game.Player;

public class PlayerCMDS extends Player{
    private Player player;

    public PlayerCMDS(Player player){
        this.player = player;
    }

    /**
     * Calculates total damage and returns 
     * @param player - The player
     * @return the total amount of damage
     */
    public int PlayerCMDS_TotalDMG(){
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
    public int PlayerCMDS_gettotalHealth(){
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
    public void PlayerCMDS_setTotalHealth(){
        player.setMaxHP(PlayerCMDS_gettotalHealth());
    }

    /**
     * Caclulates the total amount dmg resist that a player has
     * @param player - The player
     * @return total dmgResist
     */
    public double PlayerCMDS_totalDMGResist(){
        double dmgResist = 0.0;
        // dmgResist += player.
        dmgResist += player.armorSet.boots.Boots_getDamageResistPercent();
        dmgResist += player.armorSet.legs.Legging_getDamageResistPercent();
        dmgResist += player.armorSet.chest.Chest_getDamageResistPercent();
        dmgResist += player.armorSet.helm.Helmet_getDamageResistPercent();

        return dmgResist;
    }

    public static void PlayerCMDS_setTotalDMGResist(){
        // player.
    }

    public static void PlayerCMDS_UseHealthPotion(){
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
    static void PlayerCMDS_StaticAddFriendly(int amount){

    }
}