package Game.Content;

import java.util.Random;

import Game.Types;
import Game.Player.PlayerCMDS;
import Game.Types.*;

public class KingLines {
    /**
     * What the king will say when it enters the castle
     */
    public void KingLines_Greating(PlayerCMDS player) {
        Random rand = new Random();
        int randomGreeting = rand.nextInt(6); // Total number of options within each section: 6 rand() % 6 will make a 0-5;

        if (player.friendly.getLikableKingScore() > 100) { // King likes you! good job!
            System.out.println("Ahh there you are! My day just keeps getting brighter!");
            System.out.println("");
            System.out.println("");
            System.out.println("");
            System.out.println("");
            System.out.println("");
        } 
        else if (player.friendly.getLikableKingScore() > 50) { // King doesnt hate you but doesnt fully like you either
            System.out.println("The line you walk is thin, yet you have kept your balance. Good work.\n");
            System.out.println("You have proven worthy. Let us see if you keep doing so.\n");
            System.out.println("");
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if (player.friendly.getLikableKingScore() > -50 && player.friendly.getLikableKingScore() < 50) { // Completely Neutral
            System.out.println("I see you. Speak or begone.\n");
            System.out.println("Don't waste my time, I am very busy.\n");
            System.out.println("State your business. I have things to attend to.\n");
            System.out.println("You have an audience, say what you need to say, I am listening.\n");
            System.out.println("You have been granted minutes, not my favor. Say what you need to and be gone. I have things to do.\n");
            System.out.println("We are not ally nor foe—though your next words may change that.\n");
        } 
        else if (player.friendly.getLikableKingScore() < -50) { // upset at the player but doesnt neccessarly want you to die
            System.out.println("");
            System.out.println("");
            System.out.println("");
            System.out.println("");
            System.out.println("");
            System.out.println("");
        } 
        else if (player.friendly.getLikableKingScore() < -100) { // King is pissed off with you
            System.out.println("Even silence would be better company. \n");
            System.out.println("OH? Have you come back to face your exucution? \n");
            System.out.println("Ah the gods have seem to forsaken me, because you still live.\n");
            System.out.println("You dare darken my delightful day once again?\n");
            System.out.println("The jester returns at last. and yet no one is laughing.\n");
            System.out.println("You seem to be very brave, or very foolish to show your face so soon.\n");
        }
    }

    /**
     * What the king will say when the player leaves the castle.
     */
    public  void KingLines_PlayerLeaving(PlayerCMDS player) {
        Random rand = new Random();
        int randomChoice = rand.nextInt(3); // Total number of options within each section: 3+

        if (player.friendly.getLikableKingScore() > 100) { // King likes you! good job!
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
        else if (player.friendly.getLikableKingScore() > 50) { // King doesnt hate you but doesnt fully like you either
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
        else if (player.friendly.getLikableKingScore() > -50 && player.friendly.getLikableKingScore() < 50) { // Completely Neutral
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
        else if (player.friendly.getLikableKingScore() < -50) { // upset at the player but doesnt neccessarly want to kill you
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
        else if (player.friendly.getLikableKingScore() < -100) { // King is pissed off with you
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

    // ===============================================================================

    /**
     * What the king will say when the player starts a brand new quest
     */
    public void KingLines_StartingQuest(PlayerCMDS player) {
        Random rand = new Random();
        int randomChoice = rand.nextInt(3); // Total number of options within each section: 3+

        if (player.friendly.getLikableKingScore() > 100) { // King likes you! good job!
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
        else if (player.friendly.getLikableKingScore() > 50) { // King doesnt hate you but doesnt fully like you either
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
        else if (player.friendly.getLikableKingScore() > -50 && player.friendly.getLikableKingScore() < 50) { // Completely Neutral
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
        else if (player.friendly.getLikableKingScore() < -50) { // upset at the player but doesnt neccessarly want to kill you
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
        else if (player.friendly.getLikableKingScore() < -100) { // King is pissed off with you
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

    /**
     * What the king will say when a player returns to the castle while a quest is
     * still going
     */
    public void KingLines_ReturnsWhileOnQuest(PlayerCMDS player) {
        Random rand = new Random();
        int randomChoice = rand.nextInt(3); // Total number of options within each section: 3+

        if (player.friendly.getLikableKingScore() > 100) { // King likes you! good job!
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
        else if (player.friendly.getLikableKingScore() > 50) { // King doesnt hate you but doesnt fully like you either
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
        else if (player.friendly.getLikableKingScore() > -50 && player.friendly.getLikableKingScore() < 50) { // Completely Neutral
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
        else if (player.friendly.getLikableKingScore() < -50) { // upset at the player but doesnt neccessarly want to kill you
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
        else if (player.friendly.getLikableKingScore() < -100) { // King is pissed off with you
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

    public void KingLines_LeavingWhileOnQuest(PlayerCMDS player) {
        Random rand = new Random();
        int randomChoice = rand.nextInt(3); // Total number of options within each section: 3+

        if (player.friendly.getLikableKingScore() > 100) { // King likes you! good job!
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
        else if (player.friendly.getLikableKingScore() > 50) { // King doesnt hate you but doesnt fully like you either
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
        else if (player.friendly.getLikableKingScore() > -50 && player.friendly.getLikableKingScore() < 50) { // Completely Neutral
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
        else if (player.friendly.getLikableKingScore() < -50) { // upset at the player but doesnt neccessarly want to kill you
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
        else if (player.friendly.getLikableKingScore() < -100) { // King is pissed off with you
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

    /**
     * What the king will randomly say when a player completes a quest
     */
    public void KingLines_ReturnsAtEndOfQuest(PlayerCMDS player) {
        Random rand = new Random();
        int randomChoice = rand.nextInt(3); // Total number of options within each section: 3+

        if (player.friendly.getLikableKingScore() > 100) { // King likes you! good job!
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
        else if (player.friendly.getLikableKingScore() > 50) { // King doesnt hate you but doesnt fully like you either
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
        else if (player.friendly.getLikableKingScore() > -50 && player.friendly.getLikableKingScore() < 50) { // Completely Neutral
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
        else if (player.friendly.getLikableKingScore() < -50) { // upset at the player but doesnt neccessarly want to kill you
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
        else if (player.friendly.getLikableKingScore() < -100) { // King is pissed off with you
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

    // ===============================================================================

    /**
     * The following code is a template. This is can not be used outside this file.
     * On its own this function does nothing. You must change and provide things for
     * it to work.
     */
    @SuppressWarnings("unused")
    private void KingLines_Template(PlayerCMDS player) {
        Random rand = new Random();
        int randomChoice = rand.nextInt(3); // Total number of options within each section: 3+
        // This template has an example of at least 3 options

        if (player.friendly.getLikableKingScore() > 100) { // King likes you! good job!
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
        else if (player.friendly.getLikableKingScore() > 50) { // King doesnt hate you but doesnt fully like you either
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
        else if (player.friendly.getLikableKingScore() > -50 && player.friendly.getLikableKingScore() < 50) { // Completely Neutral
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
        else if (player.friendly.getLikableKingScore() < -50) { // upset at the player but doesnt neccessarly want to kill you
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
        else if (player.friendly.getLikableKingScore() < -100) { // King is pissed off with you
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