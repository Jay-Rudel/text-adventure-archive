package Game.Content;

import Game.Player.PlayerCMDS;

public class ShopKeepLines {
    public void ShopKeepersGreating(PlayerCMDS player){
        DialogManager dm;
    
        if(player.friendly.getLikableGoodsMercScore() > 100){ // Shope Keepers likes you! good job!
            try{
                dm = new DialogManager("ShopKeep.enters.favors");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: ShopKeep.enters.favors");
            }
        }

        else if(player.friendly.getLikableGoodsMercScore() > 50){ // Shop Keepers dont hate you but dont fully like you either
           try{
                dm = new DialogManager("ShopKeep.enters.likes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: ShopKeep.enters.likes");
            }
        }

        else if(player.friendly.getLikableGoodsMercScore() > -50 && player.friendly.getLikableGoodsMercScore() < 50){ // Completely Neutral
            try{
                dm = new DialogManager("ShopKeep.enters.neutral");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: ShopKeep.enters.neutral");
            }
        }

        else if(player.friendly.getLikableGoodsMercScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
            try{
                dm = new DialogManager("ShopKeep.enters.dislikes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: ShopKeep.enters.dislikes");
            }
        }

        else if(player.friendly.getLikableGoodsMercScore() < -100){ // Shop Keeers are pissed off with you
            try{
                dm = new DialogManager("ShopKeep.enters.hates");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: ShopKeep.enters.hates");
            }
        }
    }
    
    public void ShopKeepersLeaving(PlayerCMDS player){
        DialogManager dm;
    
        if(player.friendly.getLikableGoodsMercScore() > 100){ // Shope Keepers likes you! good job!
            try{
                dm = new DialogManager("ShopKeep.leaves.favors");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: ShopKeep.leaves.favors");
            }
        }

        else if(player.friendly.getLikableGoodsMercScore() >50){ // Shop Keepers dont hate you but dont fully like you either
            try{
                dm = new DialogManager("ShopKeep.leaves.likes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: ShopKeep.leaves.likes");
            }
        }

        else if(player.friendly.getLikableGoodsMercScore() > -50 && player.friendly.getLikableGoodsMercScore() < 50){ // Completely Neutral
            try{
                dm = new DialogManager("ShopKeep.leaves.neutral");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: ShopKeep.leaves.neutral");
            }
        }

        else if(player.friendly.getLikableGoodsMercScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
            try{
                dm = new DialogManager("ShopKeep.leaves.dislikes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: ShopKeep.leaves.dislikes");
            }
        }

        else if(player.friendly.getLikableGoodsMercScore() < -100){ // Shop Keeers are pissed off with you
            try{
                dm = new DialogManager("ShopKeep.leaves.hates");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: ShopKeep.leaves.hates");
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
        DialogManager dm;
    
        if(player.friendly.getLikableGoodsMercScore() > 100){ // Shope Keepers likes you! good job!
            try{
                dm = new DialogManager("ShopKeep.template.favors");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: ShopKeep.template.favors");
            }
        }

        else if(player.friendly.getLikableGoodsMercScore() >50){ // Shop Keepers dont hate you but dont fully like you either
            try{
                dm = new DialogManager("ShopKeep.template.likes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: ShopKeep.template.likes");
            }
        }

        else if(player.friendly.getLikableGoodsMercScore() > -50 && player.friendly.getLikableGoodsMercScore() < 50){ // Completely Neutral
            try{
                dm = new DialogManager("ShopKeep.template.neutral");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: ShopKeep.template.neutral");
            }
        }

        else if(player.friendly.getLikableGoodsMercScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
            try{
                dm = new DialogManager("ShopKeep.template.dislikes");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: ShopKeep.template.dislikes");
            }
        }

        else if(player.friendly.getLikableGoodsMercScore() < -100){ // Shop Keeers are pissed off with you
            try{
                dm = new DialogManager("ShopKeep.template.hates");
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: ShopKeep.template.hates");
            }
        }
    }
}