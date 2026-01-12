package Game.Content;

import Game.Player.PlayerCMDS;

public class KingLines {
    private static String dialogEnters = "KingLines.greeting.";
    private static String dialogLeaves = "KingLines.leaving.";
    private static String dialogStartQuest = "KingLines.startquest.";
    private static String dialogROQ = "KingLines.returnonquest.";
    private static String dialogLOQ = "KingLines.leaveonquest.";
    private static String dialogFQ = "KingLines.finishquest.";
    private static String dialogTemplate = "KingLines.template.";

    private static int valTester = 0;

    // =============================================================================== //
    
    /**
     * What the king will say when it enters the castle
     */
    public void KingLines_Greating(PlayerCMDS player) {
        DialogManager dm;
        KingRepLevel(player);

        try{
            dm = new DialogManager(dialogEnters);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogEnters);
        }
    }

    /**
     * What the king will say when the player leaves the castle.
     */
    public  void KingLines_PlayerLeaving(PlayerCMDS player) {
        DialogManager dm;
        KingRepLevel(player);

        try{
            dm = new DialogManager(dialogLeaves);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogLeaves);
        }
    }

    // ===============================================================================

    /**
     * What the king will say when the player starts a brand new quest
     */
    public void KingLines_StartingQuest(PlayerCMDS player) {
        DialogManager dm;
        KingRepLevel(player);

        try{
            dm = new DialogManager(dialogStartQuest);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogStartQuest);
        }
    }

    /**
     * What the king will say when a player returns to the castle while a quest is
     * still going
     */
    public void KingLines_ReturnsWhileOnQuest(PlayerCMDS player) {
        DialogManager dm;
        KingRepLevel(player);

        try{
            dm = new DialogManager(dialogROQ);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogROQ);
        }
    }

    /**
     * What the king will say when a player completes a quest
     */
    public void KingLines_LeavingWhileOnQuest(PlayerCMDS player) {
        DialogManager dm;
        KingRepLevel(player);

        try{
            dm = new DialogManager(dialogLOQ);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogLOQ);
        }
    }

    /**
     * What the king will randomly say when a player completes a quest
     */
    public void KingLines_ReturnsAtEndOfQuest(PlayerCMDS player) {
        DialogManager dm;
        KingRepLevel(player);

        try{
            dm = new DialogManager(dialogFQ);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogFQ);
        }
    }

    // ===============================================================================

    private static void KingRepLevel(PlayerCMDS player){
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
                System.out.println("Error applying annoy level : King");
            }
        
            dialogEnters += leftOvers;
            dialogLeaves += leftOvers;
            dialogStartQuest += leftOvers;
            dialogROQ += leftOvers;
            dialogLOQ += leftOvers;
            dialogFQ += leftOvers;

            dialogTemplate += leftOvers;
            valTester++;
        }
        else if(valTester > 3){
            valTester = 0;

            dialogEnters = "KingLines.greeting.";
            dialogLeaves = "KingLines.leaving.";
            dialogStartQuest = "KingLines.startquest.";
            dialogROQ = "KingLines.returnonquest.";
            dialogLOQ = "KingLines.leaveonquest.";
            dialogFQ = "KingLines.finishquest.";
            dialogTemplate = "KingLines.template.";

            KingRepLevel(player);
        }
        else{
            valTester++;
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
        KingRepLevel(player);

        try{
            dm = new DialogManager(dialogTemplate);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error in : " + dialogTemplate);
        }
    }
}