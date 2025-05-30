package Game.Content;

import Game.Player.PlayerCMDS;
import Game.Types.*;
import java.util.Random;
public class SmithyLines {

    public void SmithyLines_Greating(PlayerCMDS player){
        Random rand = new Random();
        int randomChoice = rand.nextInt(3); // Total number of options within each section: 3+ 
    
        if(player.friendly.getLikableSmithyScore() > 100){ // Smithy likes you! good job!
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
        else if(player.friendly.getLikableSmithyScore() >50){ // Smithy doesnt hate you but doesnt fully like you either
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
        else if(player.friendly.getLikableSmithyScore() > -50 && player.friendly.getLikableSmithyScore() < 50){ // Completely Neutral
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
        else if(player.friendly.getLikableSmithyScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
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
        else if(player.friendly.getLikableSmithyScore() < -100){ // Smithy is pissed off with you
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
    
    public void SmithyLines_Leaving(PlayerCMDS player){
        Random rand = new Random();
        int randomChoice = rand.nextInt(3); // Total number of options within each section: 3+ 
    
        if(player.friendly.getLikableSmithyScore() > 100){ // Smithy likes you! good job!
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
        else if(player.friendly.getLikableSmithyScore() >50){ // Smithy doesnt hate you but doesnt fully like you either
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
        else if(player.friendly.getLikableSmithyScore() > -50 && player.friendly.getLikableSmithyScore() < 50){ // Completely Neutral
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
        else if(player.friendly.getLikableSmithyScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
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
        else if(player.friendly.getLikableSmithyScore() < -100){ // Smithy is pissed off with you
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
    private void SmithyLines_Template(PlayerCMDS player){
        Random rand = new Random();
        int randomChoice = rand.nextInt(3); // Total number of options within each section: 3+ 
        //This template has an example of at least 3 options
    
        if(player.friendly.getLikableSmithyScore() > 100){ // Smithy likes you! good job!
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
        else if(player.friendly.getLikableSmithyScore() >50){ // Smithy doesnt hate you but doesnt fully like you either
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
        else if(player.friendly.getLikableSmithyScore() > -50 && player.friendly.getLikableSmithyScore() < 50){ // Completely Neutral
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
        else if(player.friendly.getLikableSmithyScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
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
        else if(player.friendly.getLikableSmithyScore() < -100){ // Smithy is pissed off with you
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