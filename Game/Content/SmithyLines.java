package Game.Content;

import Game.Player.PlayerCMDS;

public class SmithyLines {
    private static String dialogEnters = "Smithy.enters.";
    private static String dialogLeaves = "Smithy.leaves.";
    private static String dialogPur = "Smithy.purchase.";
    private static String dialogOut = "Smithy.backout.";

    public static void SmithyLines_Greating(PlayerCMDS player){
        DialogManager dm;
        SmithyRepLevel(player);

        try{
            dm = new DialogManager(dialogEnters);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogEnters);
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

    private static void SmithyRepLevel(PlayerCMDS player){
        int annoyLevel = player.friendly.getLikableSmithyScore();
        String leftOvers = "";

        if (annoyLevel > 100){
            leftOvers = "favors";
        }
        else if(annoyLevel >= 50){
            leftOvers = "likes";
        }
        else if(annoyLevel > -50 && annoyLevel < 50){
            leftOvers = "neutral";
        }
        else if(annoyLevel < -50){
            leftOvers = "dislikes";
        }
        else if(annoyLevel < -100){
            leftOvers = "hates";
        }
        else{
            System.out.println("Error applying annoy level : Smithy");
        }
    
        dialogEnters += leftOvers;
        dialogLeaves += leftOvers;
        dialogOut += leftOvers;
        dialogPur += leftOvers;
        System.out.println(dialogEnters);
        System.out.println(dialogLeaves);
        System.out.println(dialogOut);
        System.out.println(dialogPur);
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