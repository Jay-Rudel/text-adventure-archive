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
        DialogManager dm; // Random lines are gotten from this

        if (player.friendly.getLikableKingScore() > 100) { // King likes you! good job!
            try{
                dm = new DialogManager("KingLines.greeting.favors");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.greeting.favors");
            }
        } 

        else if (player.friendly.getLikableKingScore() > 50) { // King doesnt hate you but doesnt fully like you either
            try{
                dm = new DialogManager("KingLines.greeting.likes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.greeting.likes");
            }
        }

        else if (player.friendly.getLikableKingScore() > -50 && player.friendly.getLikableKingScore() < 50) { // Completely Neutral
            try{
                dm = new DialogManager("KingLines.greeting.neutral");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.greeting.neutral");
            }
        }

        else if (player.friendly.getLikableKingScore() < -50) { // upset at the player but doesnt neccessarly want you to die
            try{
                dm = new DialogManager("KingLines.greeting.dislikes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.greeting.dislikes");
            }
        } 

        else if (player.friendly.getLikableKingScore() < -100) { // King is pissed off with you
            try{
                dm = new DialogManager("KingLines.greeting.hates");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.greeting.hates");
            }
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
        DialogManager dm;

        if (player.friendly.getLikableKingScore() > 100) { // King likes you! good job!
            try{
                dm = new DialogManager("KingLines.startquest.favors");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.startquest.favors");
            }
        } 

        else if (player.friendly.getLikableKingScore() > 50) { // King doesnt hate you but doesnt fully like you either
            try{
                dm = new DialogManager("KingLines.startquest.likes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.startquest.likes");
            }
        } 

        else if (player.friendly.getLikableKingScore() > -50 && player.friendly.getLikableKingScore() < 50) { // Completely Neutral
            try{
                dm = new DialogManager("KingLines.startquest.neutral");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.startquest.neutral");
            }
        } 

        else if (player.friendly.getLikableKingScore() < -50) { // upset at the player but doesnt neccessarly want to kill you
            try{
                dm = new DialogManager("KingLines.startquest.dislikes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.startquest.dislikes");
            }
        } 

        else if (player.friendly.getLikableKingScore() < -100) { // King is pissed off with you
            try{
                dm = new DialogManager("KingLines.startquest.hates");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.startquest.hates");
            }
        }
    }

    /**
     * What the king will say when a player returns to the castle while a quest is
     * still going
     */
    public void KingLines_ReturnsWhileOnQuest(PlayerCMDS player) {
        DialogManager dm;

        if (player.friendly.getLikableKingScore() > 100) { // King likes you! good job!
           try{
                dm = new DialogManager("KingLines.returnonquest.favors");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.returnonquest.favors");
            }
        } 

        else if (player.friendly.getLikableKingScore() > 50) { // King doesnt hate you but doesnt fully like you either
            try{
                dm = new DialogManager("KingLines.returnonquest.likes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.returnonquest.likes");
            }
        } 

        else if (player.friendly.getLikableKingScore() > -50 && player.friendly.getLikableKingScore() < 50) { // Completely Neutral
            try{
                dm = new DialogManager("KingLines.returnonquest.neutral");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.returnonquest.neutral");
            }
        } 

        else if (player.friendly.getLikableKingScore() < -50) { // upset at the player but doesnt neccessarly want to kill you
            try{
                dm = new DialogManager("KingLines.returnonquest.dislikes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.returnonquest.dislikes");
            }
        }

        else if (player.friendly.getLikableKingScore() < -100) { // King is pissed off with you
            try{
                dm = new DialogManager("KingLines.returnonquest.hates");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.returnonquest.hates");
            }
        }
    }

    /**
     * What the king will say when a player completes a quest
     */
    public void KingLines_LeavingWhileOnQuest(PlayerCMDS player) {
        DialogManager dm;

        if (player.friendly.getLikableKingScore() > 100) { // King likes you! good job!
            try{
                dm = new DialogManager("KingLines.leaveonquest.favors");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.leaveonquest.favors");
            }
        } 

        else if (player.friendly.getLikableKingScore() > 50) { // King doesnt hate you but doesnt fully like you either
            try{
                dm = new DialogManager("KingLines.leaveonquest.likes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.leaveonquest.likes");
            }
        } 

        else if (player.friendly.getLikableKingScore() > -50 && player.friendly.getLikableKingScore() < 50) { // Completely Neutral
            try{
                dm = new DialogManager("KingLines.leaveonquest.neutral");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.leaveonquest.neutral");
            }
        } 

        else if (player.friendly.getLikableKingScore() < -50) { // upset at the player but doesnt neccessarly want to kill you
            try{
                dm = new DialogManager("KingLines.leaveonquest.dislikes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.leaveonquest.dislikes");
            }
        } 

        else if (player.friendly.getLikableKingScore() < -100) { // King is pissed off with you
            try{
                dm = new DialogManager("KingLines.leaveonquest.hates");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.leaveonquest.hates");
            }
        }
    }

    /**
     * What the king will randomly say when a player completes a quest
     */
    public void KingLines_ReturnsAtEndOfQuest(PlayerCMDS player) {
        DialogManager dm;

        if (player.friendly.getLikableKingScore() > 100) { // King likes you! good job!
            try{
                dm = new DialogManager("KingLines.finishquest.favors");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.finishquest.favors");
            }
        } 

        else if (player.friendly.getLikableKingScore() > 50) { // King doesnt hate you but doesnt fully like you either
            try{
                dm = new DialogManager("KingLines.finishquest.likes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.finishquest.likes");
            }
        } 

        else if (player.friendly.getLikableKingScore() > -50 && player.friendly.getLikableKingScore() < 50) { // Completely Neutral
            try{
                dm = new DialogManager("KingLines.finishquest.neutral");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.finishquest.neutral");
            }
        } 

        else if (player.friendly.getLikableKingScore() < -50) { // upset at the player but doesnt neccessarly want to kill you
            try{
                dm = new DialogManager("KingLines.startquest.dislikes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.finishquest.dislikes");
            }
        } 

        else if (player.friendly.getLikableKingScore() < -100) { // King is pissed off with you
            try{
                dm = new DialogManager("KingLines.finishquest.hates");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.finishquest.hates");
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
        DialogManager dm;

        if (player.friendly.getLikableKingScore() > 100) { // King likes you! good job!
            try{
                dm = new DialogManager("KingLines.template.favors");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.template.favors");
            }
        } 

        else if (player.friendly.getLikableKingScore() > 50) { // King doesnt hate you but doesnt fully like you either
            try{
                dm = new DialogManager("KingLines.template.likes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.template.likes");
            }
        } 

        else if (player.friendly.getLikableKingScore() > -50 && player.friendly.getLikableKingScore() < 50) { // Completely Neutral
            try{
                dm = new DialogManager("KingLines.template.neutral");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.template.neutral");
            }
        } 

        else if (player.friendly.getLikableKingScore() < -50) { // upset at the player but doesnt neccessarly want to kill you
            try{
                dm = new DialogManager("KingLines.template.dislikes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.template.dislikes");
            }
        } 

        else if (player.friendly.getLikableKingScore() < -100) { // King is pissed off with you
            try{
                dm = new DialogManager("KingLines.template.hates");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: KingLines.template.hates");
            }
        }
    }
}