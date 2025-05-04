package Game.Content;

import Game.Types.*;

public class ShopKeepLines {
    void ShopKeepersGreating(Player player){
        int randomChoice; // Total number of options within each section: 3+ 
    
        if(player.getFriendshipShopKeep() > 100){ // Shope Keepers likes you! good job!
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.getFriendshipShopKeep() >50){ // Shop Keepers dont hate you but dont fully like you either
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.getFriendshipShopKeep() > -50 && player.getFriendshipShopKeep()){ // Completely Neutral
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.getFriendshipShopKeep() < -50){ // upset at the player but doesnt neccessarly want to kill you
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.getFriendshipShopKeep() < -100){ // Shop Keeers are pissed off with you
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
    }
    
    void ShopKeepersLeaving(Player player){
        int randomChoice; // Total number of options within each section: 3+ 
    
        if(player.getFriendshipShopKeep() > 100){ // Shope Keepers likes you! good job!
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.getFriendshipShopKeep() >50){ // Shop Keepers dont hate you but dont fully like you either
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.getFriendshipShopKeep() > -50 && player.getFriendshipShopKeep() < 50){ // Completely Neutral
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.getFriendshipShopKeep() < -50){ // upset at the player but doesnt neccessarly want to kill you
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.getFriendshipShopKeep() < -100){ // Shop Keeers are pissed off with you
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
    }
    // =============================================================================== //
    
    /**
     * The following code is a template. This is can not be used outside this file.
     * On its own this function does nothing. You must change and provide things for it to work.
     */
    static void ShopKeeperLines_Template(Player player){
        int randomChoice; // Total number of options within each section: 3+ 
        //This template has an example of at least 3 options
    
        if(player.getFriendshipShopKeep() > 100){ // Shope Keepers likes you! good job!
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.getFriendshipShopKeep() >50){ // Shop Keepers dont hate you but dont fully like you either
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.getFriendshipShopKeep() > -50 && player.getFriendshipShopKeep() < 50){ // Completely Neutral
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.getFriendshipShopKeep() < -50){ // upset at the player but doesnt neccessarly want to kill you
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.getFriendshipShopKeep() < -100){ // Shop Keeers are pissed off with you
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
    }
}
