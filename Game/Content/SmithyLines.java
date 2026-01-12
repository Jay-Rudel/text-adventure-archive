package Game.Content;

import Game.Player.PlayerCMDS;

public class SmithyLines {
    private static String dialogEnters = "Smithy.enters.";
    private static String dialogLeaves = "Smithy.leaves.";
    private static String dialogPur = "Smithy.purchase.";
    private static String dialogOut = "Smithy.backout.";
    private static String dialogTemplate = "Smithy.template.";
    private static String dialogWhatDo = "Smithy.whatDo.";

    private static int valTester = 0;

    // =============================================================================== //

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
    
    public static void SmithyLines_Leaving(PlayerCMDS player){
        DialogManager dm;
        SmithyRepLevel(player);

        try{
            dm = new DialogManager(dialogLeaves);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogLeaves);
        }
    }
    
    public static void SmithyLines_Purchase(PlayerCMDS player){
        DialogManager dm;
        SmithyRepLevel(player);

        try{
            dm = new DialogManager(dialogPur);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogPur);
        }
    }

    public static void SmithyLines_Backout(PlayerCMDS player){
        DialogManager dm;
        SmithyRepLevel(player);

        try{
            dm = new DialogManager(dialogOut);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogOut);
        }
    }

    public static void SmithyLines_WhatDo(PlayerCMDS player){
        DialogManager dm;
        SmithyRepLevel(player);

        try{
            dm = new DialogManager(dialogWhatDo);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogWhatDo);
        }
    }

    // =============================================================================== //

    private static void SmithyRepLevel(PlayerCMDS player){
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
                System.out.println("Error applying annoy level : Smithy");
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

            dialogEnters = "Smithy.enters.";
            dialogLeaves = "Smithy.leaves.";
            dialogPur = "Smithy.purchase.";
            dialogOut = "Smithy.backout.";
            dialogTemplate = "Smithy.template.";
            dialogWhatDo = "Smithy.whatDo.";

            SmithyRepLevel(player);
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
    private static void SmithyLines_Template(PlayerCMDS player){
        DialogManager dm;
        SmithyRepLevel(player);

        try{
            dm = new DialogManager(dialogTemplate);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogTemplate);
        }
    }
}