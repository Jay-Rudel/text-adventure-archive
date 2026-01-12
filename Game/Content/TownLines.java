package Game.Content;

public class TownLines {
    private static String firstEnter = "Town.Enter1st";
    private static String leave = "Town.Leave";
    private static String welcomeBack = "Town.Enter2+";

    private static boolean enteredTown = false;

    public static void EnteringTheTown(){
        DialogManager dm;

        if(!enteredTown){
            try{
            dm = new DialogManager(firstEnter);
            System.out.println(dm.getRandomLine());
            enteredTown = true;
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: " + firstEnter);
            }
        }
        else{
            try{
                dm = new DialogManager(welcomeBack);
                System.out.println(dm.getRandomLine());
            }
            catch(Exception e){
                System.out.println("Error Grabbing a random line. Category: " + welcomeBack);
            }
        }
    }

    // =============================================================================== //

    public static void LeaveTown(){
        DialogManager dm;
        try{
            dm = new DialogManager(leave);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: " + leave);
        }
    }
}