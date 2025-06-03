package Game.Content;

import Game.Player.PlayerCMDS;

public class SmithyLines {

    public void SmithyLines_Greating(PlayerCMDS player){
        DialogManager dm;
    
        if(player.friendly.getLikableSmithyScore() > 100){ // Smithy likes you! good job!
            try{
                dm = new DialogManager("Smithy.enters.favors");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.enters.favors");
            }
        }
        
        else if(player.friendly.getLikableSmithyScore() >50){ // Smithy doesnt hate you but doesnt fully like you either
            try{
                dm = new DialogManager("Smithy.enters.likes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.enters.likes");
            }
        }

        else if(player.friendly.getLikableSmithyScore() > -50 && player.friendly.getLikableSmithyScore() < 50){ // Completely Neutral
            try{
                dm = new DialogManager("Smithy.enters.neutral");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.enters.neutral");
            }
        }

        else if(player.friendly.getLikableSmithyScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
            try{
                dm = new DialogManager("Smithy.enters.dislikes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.enters.dislikes");
            }
        }

        else if(player.friendly.getLikableSmithyScore() < -100){ // Smithy is pissed off with you
            try{
                dm = new DialogManager("Smithy.enters.hates");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.enters.hates");
            }
        }
    }
    
    public void SmithyLines_Leaving(PlayerCMDS player){
        DialogManager dm;
    
        if(player.friendly.getLikableSmithyScore() > 100){ // Smithy likes you! good job!
            try{
                dm = new DialogManager("Smithy.leaves.favors");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.leaves.favors");
            }
        }

        else if(player.friendly.getLikableSmithyScore() >50){ // Smithy doesnt hate you but doesnt fully like you either
            try{
                dm = new DialogManager("Smithy.leaves.likes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.leaves.likes");
            }
        }

        else if(player.friendly.getLikableSmithyScore() > -50 && player.friendly.getLikableSmithyScore() < 50){ // Completely Neutral
            try{
                dm = new DialogManager("Smithy.leaves.neutral");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.leaves.neutral");
            }
        }

        else if(player.friendly.getLikableSmithyScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
            try{
                dm = new DialogManager("Smithy.leaves.dislikes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.leaves.dislikes");
            }
        }

        else if(player.friendly.getLikableSmithyScore() < -100){ // Smithy is pissed off with you
            try{
                dm = new DialogManager("Smithy.leaves.hates");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.leaves.hates");
            }
        }
    }
    
    public void SmithyLines_Purchase(PlayerCMDS player){
        DialogManager dm;

        if(player.friendly.getLikableSmithyScore() > 100){ // Smithy likes you! good job!
            try{
                dm = new DialogManager("Smithy.purchase.favors");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.purchase.favors");
            }
        }

        else if(player.friendly.getLikableSmithyScore() >50){ // Smithy doesnt hate you but doesnt fully like you either
            try{
                dm = new DialogManager("Smithy.purchase.likes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.purchase.likes");
            }
        }

        else if(player.friendly.getLikableSmithyScore() > -50 && player.friendly.getLikableSmithyScore() < 50){ // Completely Neutral
            try{
                dm = new DialogManager("Smithy.purchase.neutral");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.purchase.neutral");
            }
        }
        
        else if(player.friendly.getLikableSmithyScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
            try{
                dm = new DialogManager("Smithy.purchase.dislikes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.purchase.dislikes");
            }
        }

        else if(player.friendly.getLikableSmithyScore() < -100){ // Smithy is pissed off with you
            try{
                dm = new DialogManager("Smithy.purchase.hates");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.purchase.hates");
            }
        }
    }

    public void SmithyLines_Backout(PlayerCMDS player){
        DialogManager dm;

        if(player.friendly.getLikableSmithyScore() > 100){ // Smithy likes you! good job!
            try{
                dm = new DialogManager("Smithy.backout.favors");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.backout.favors");
            }
        }

        else if(player.friendly.getLikableSmithyScore() >50){ // Smithy doesnt hate you but doesnt fully like you either
            try{
                dm = new DialogManager("Smithy.backout.likes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.backout.likes");
            }
        }

        else if(player.friendly.getLikableSmithyScore() > -50 && player.friendly.getLikableSmithyScore() < 50){ // Completely Neutral
            try{
                dm = new DialogManager("Smithy.backout.neutral");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.backout.neutral");
            }
        }
        
        else if(player.friendly.getLikableSmithyScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
            try{
                dm = new DialogManager("Smithy.backout.dislikes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.backout.dislikes");
            }
        }

        else if(player.friendly.getLikableSmithyScore() < -100){ // Smithy is pissed off with you
            try{
                dm = new DialogManager("Smithy.backout.hates");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.backout.hates");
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
        DialogManager dm;

        if(player.friendly.getLikableSmithyScore() > 100){ // Smithy likes you! good job!
            try{
                dm = new DialogManager("Smithy.template.favors");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.template.favors");
            }
        }

        else if(player.friendly.getLikableSmithyScore() >50){ // Smithy doesnt hate you but doesnt fully like you either
            try{
                dm = new DialogManager("Smithy.template.likes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.template.likes");
            }
        }

        else if(player.friendly.getLikableSmithyScore() > -50 && player.friendly.getLikableSmithyScore() < 50){ // Completely Neutral
            try{
                dm = new DialogManager("Smithy.template.neutral");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.template.neutral");
            }
        }

        else if(player.friendly.getLikableSmithyScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
            try{
                dm = new DialogManager("Smithy.template.dislikes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.template.dislikes");
            }
        }

        else if(player.friendly.getLikableSmithyScore() < -100){ // Smithy is pissed off with you
            try{
                dm = new DialogManager("Smithy.template.hates");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: Smithy.template.hates");
            }
        }
    }
}