package Game.Content;

import Game.Player.PlayerCMDS;

public class ShopKeepLines {
    private static String dialogEnters = "ShopKeep.enters.";
    private static String dialogLeaves = "ShopKeep.leaves.";
    private static String dialogPur = "ShopKeep.purchase.";
    private static String dialogOut = "ShopKeep.backout.";
    private static String dialogTemplate = "ShopKeep.template.";
    private static String dialogWhatDo = "ShopKeep.whatdo.";

    private static int valTester = 0;

    // =============================================================================== //

    public static void ShopKeeperLines_Greating(PlayerCMDS player){
        DialogManager dm;
        ShopKeepRepLevel(player);

        try{
            dm = new DialogManager(dialogEnters);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogEnters);
        }
    }

    public static void ShopKeeperLines_Leaving(PlayerCMDS player){
        DialogManager dm;
        ShopKeepRepLevel(player);

        try{
            dm = new DialogManager(dialogLeaves);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogLeaves);
        }
    }

    public static void ShopKeeperLines_Purchase(PlayerCMDS player){
        DialogManager dm;
        ShopKeepRepLevel(player);

        try{
            dm = new DialogManager(dialogPur);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogPur);
        }
    }

    public static void ShopKeeperLines_Backout(PlayerCMDS player){
        DialogManager dm;
        ShopKeepRepLevel(player);

        try{
            dm = new DialogManager(dialogOut);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogOut);
        }
    }

    public static void ShopKeeperLines_WhatDo(PlayerCMDS player){
        DialogManager dm;
        ShopKeepRepLevel(player);

        try{
            dm = new DialogManager(dialogWhatDo);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogWhatDo);
        }
    }

    // =============================================================================== //

    private static void ShopKeepRepLevel(PlayerCMDS player){
        int annoyLevel = player.friendly.getLikableSmithyScore();

        if(valTester == 0){
            String leftOvers = "";

            if (annoyLevel >= 100){
                leftOvers = "favors";
            }
            else if(annoyLevel >= 50){
                leftOvers = "likes";
            }
            else if(annoyLevel > -50 && annoyLevel < 50){
                leftOvers = "neutral";
            }
            else if(annoyLevel <= -50){
                leftOvers = "dislikes";
            }
            else if(annoyLevel <= -100){
                leftOvers = "hates";
            }
            else{
                System.out.println("Error applying annoy level : ShopKeep");
            }
        
            dialogEnters += leftOvers;
            dialogLeaves += leftOvers;
            dialogOut += leftOvers;
            dialogPur += leftOvers;
            dialogWhatDo += leftOvers;

            dialogTemplate += leftOvers;
            valTester++;
        }
        else if(valTester > 3){
            valTester = 0;

            dialogEnters = "ShopKeep.enters.";
            dialogLeaves = "ShopKeep.leaves.";
            dialogPur = "ShopKeep.purchase.";
            dialogOut = "ShopKeep.backout.";
            dialogTemplate = "ShopKeep.template.";
            dialogWhatDo = "ShopKeep.whatdo.";

            ShopKeepRepLevel(player);
        }
        else{
            valTester++;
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
        ShopKeepRepLevel(player);

        try{
            dm = new DialogManager(dialogTemplate);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogTemplate);
        }
    }
}