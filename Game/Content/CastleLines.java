package Game.Content;

public class CastleLines {
    private static String firstEnter = "Castle.Enter1st";
    private static String leave = "Castle.Leave";
    private static String welcomeBack = "Castle.Enter2+";

    public static void FirstEnterOfCastle(){
        DialogManager dm;
        try{
            dm = new DialogManager(firstEnter);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: " + firstEnter);
        }
    }

    public static void WelcomeBackToCastle(){
        DialogManager dm;
        try{
            dm = new DialogManager(welcomeBack);
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: " + welcomeBack);
        }
    }

    public static void LeaveCastle(){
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