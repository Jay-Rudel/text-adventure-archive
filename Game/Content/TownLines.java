package Game.Content;

public class TownLines {
    private static String firstEnter = "Town.Enter1st";
    private static String leave = "Town.Leave";
    private static String welcomeBack = "Town.Enter2+";

    public static void FirstEnterOfTown(){
        DialogManager dm;
        try{
            dm = new DialogManager(firstEnter);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: " + firstEnter);
        }
    }

    public static void WelcomeBackToTown(){
        DialogManager dm;
        try{
            dm = new DialogManager(welcomeBack);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: " + welcomeBack);
        }
    }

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