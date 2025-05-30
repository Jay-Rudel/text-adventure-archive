package Game.Content;

import Game.Player.PlayerCMDS;
import Game.Types.*;
import java.util.Random;
public class ShopKeepLines {
    public void ShopKeepersGreating(PlayerCMDS player){
        Random rand = new Random();
        int randomChoice = rand.nextInt(3); // Total number of options within each section: 3+ 
    
        if(player.friendly.getLikableGoodsMercScore() > 100){ // Shope Keepers likes you! good job!
            if(randomChoice == 0){
                System.out.println("");    
            }
            else if(randomChoice == 1){
                System.out.println("");
            }
            else if(randomChoice == 2){
                System.out.println("");
            }
        }
        else if(player.friendly.getLikableGoodsMercScore() > 50){ // Shop Keepers dont hate you but dont fully like you either
            if(randomChoice == 0){
                System.out.println("");    
            }
            else if(randomChoice == 1){
                System.out.println("");
            }
            else if(randomChoice == 2){
                System.out.println("");
            }
        }
        else if(player.friendly.getLikableGoodsMercScore() > -50 && player.friendly.getLikableGoodsMercScore() < 50){ // Completely Neutral
            if(randomChoice == 0){
                System.out.println("");    
            }
            else if(randomChoice == 1){
                System.out.println("");
            }
            else if(randomChoice == 2){
                System.out.println("");
            }
        }
        else if(player.friendly.getLikableGoodsMercScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
            if(randomChoice == 0){
                System.out.println("");    
            }
            else if(randomChoice == 1){
                System.out.println("");
            }
            else if(randomChoice == 2){
                System.out.println("");
            }
        }
        else if(player.friendly.getLikableGoodsMercScore() < -100){ // Shop Keeers are pissed off with you
            if(randomChoice == 0){
                System.out.println("");    
            }
            else if(randomChoice == 1){
                System.out.println("");
            }
            else if(randomChoice == 2){
                System.out.println("");
            }
        }
    }
    
    public void ShopKeepersLeaving(PlayerCMDS player){
        Random rand = new Random();
        int randomChoice = rand.nextInt(3); // Total number of options within each section: 3+ 
    
        if(player.friendly.getLikableGoodsMercScore() > 100){ // Shope Keepers likes you! good job!
            if(randomChoice == 0){
                System.out.println("");    
            }
            else if(randomChoice == 1){
                System.out.println("");
            }
            else if(randomChoice == 2){
                System.out.println("");
            }
        }
        else if(player.friendly.getLikableGoodsMercScore() >50){ // Shop Keepers dont hate you but dont fully like you either
            if(randomChoice == 0){
                System.out.println("");    
            }
            else if(randomChoice == 1){
                System.out.println("");
            }
            else if(randomChoice == 2){
                System.out.println("");
            }
        }
        else if(player.friendly.getLikableGoodsMercScore() > -50 && player.friendly.getLikableGoodsMercScore() < 50){ // Completely Neutral
            if(randomChoice == 0){
                System.out.println("");    
            }
            else if(randomChoice == 1){
                System.out.println("");
            }
            else if(randomChoice == 2){
                System.out.println("");
            }
        }
        else if(player.friendly.getLikableGoodsMercScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
            if(randomChoice == 0){
                System.out.println("");    
            }
            else if(randomChoice == 1){
                System.out.println("");
            }
            else if(randomChoice == 2){
                System.out.println("");
            }
        }
        else if(player.friendly.getLikableGoodsMercScore() < -100){ // Shop Keeers are pissed off with you
            if(randomChoice == 0){
                System.out.println("");    
            }
            else if(randomChoice == 1){
                System.out.println("");
            }
            else if(randomChoice == 2){
                System.out.println("");
            }
        }
    }
    // =============================================================================== //
    
    /**
     * The following code is a template. This is can not be used outside this file.
     * On its own this function does nothing. You must change and provide things for it to work.
     */
    @SuppressWarnings("unused")
    private void ShopKeeperLines_Template(PlayerCMDS player){
        Random rand = new Random();
        int randomChoice = rand.nextInt(3); // Total number of options within each section: 3+ 
        //This template has an example of at least 3 options
    
        if(player.friendly.getLikableGoodsMercScore() > 100){ // Shope Keepers likes you! good job!
            if(randomChoice == 0){
                System.out.println("");    
            }
            else if(randomChoice == 1){
                System.out.println("");
            }
            else if(randomChoice == 2){
                System.out.println("");
            }
        }
        else if(player.friendly.getLikableGoodsMercScore() >50){ // Shop Keepers dont hate you but dont fully like you either
            if(randomChoice == 0){
                System.out.println("");    
            }
            else if(randomChoice == 1){
                System.out.println("");
            }
            else if(randomChoice == 2){
                System.out.println("");
            }
        }
        else if(player.friendly.getLikableGoodsMercScore() > -50 && player.friendly.getLikableGoodsMercScore() < 50){ // Completely Neutral
            if(randomChoice == 0){
                System.out.println("");    
            }
            else if(randomChoice == 1){
                System.out.println("");
            }
            else if(randomChoice == 2){
                System.out.println("");
            }
        }
        else if(player.friendly.getLikableGoodsMercScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
            if(randomChoice == 0){
                System.out.println("");    
            }
            else if(randomChoice == 1){
                System.out.println("");
            }
            else if(randomChoice == 2){
                System.out.println("");
            }
        }
        else if(player.friendly.getLikableGoodsMercScore() < -100){ // Shop Keeers are pissed off with you
            if(randomChoice == 0){
                System.out.println("");    
            }
            else if(randomChoice == 1){
                System.out.println("");
            }
            else if(randomChoice == 2){
                System.out.println("");
            }
        }
    }
}