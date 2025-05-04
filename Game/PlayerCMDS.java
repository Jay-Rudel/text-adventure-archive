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
    static void PlayerCMDS_Template(Player player){

    }
}