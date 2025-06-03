package Game.Content;

import Game.Content.DialogManager;
import Game.Enemy.Enemy;

public class EnemyLines {
    public void EnemyLines_LowTier_Greetings(Enemy enemy){
        DialogManager dm;
        try{
            dm = new DialogManager("EnemyLines.low.enters");
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: EnemyLines.low.enters");
        }
    }
    
    public void EnemyLines_LowTier_DefeatingPlayer(Enemy enemy){
        DialogManager dm;
        try{
            dm = new DialogManager("EnemyLines.low.PlayerDefeat");
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: EnemyLines.low.PlayerDefeat");
        }
    }
    
    public void EnemyLines_LowTier_GettingDefeated(Enemy enemy){
        DialogManager dm;
        try{
            dm = new DialogManager("EnemyLines.low.PlayerVictory");
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: EnemyLines.low.PlayerVictory");
        }
    }
    
    // =============================================================================== //
    
    public void EnemyLines_MidTier_Greetings(Enemy enemy){
        DialogManager dm;
        try{
            dm = new DialogManager("EnemyLines.mid.enters");
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: EnemyLines.mid.enters");
        }
    }
    
    public void EnemyLines_MidTier_DefeatingPlayer(Enemy enemy){
        DialogManager dm;
        try{
            dm = new DialogManager("EnemyLines.mid.PlayerDefeat");
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: EnemyLines.mid.PlayerDefeat");
        }
    }
    
    public void EnemyLines_MidTier_GettingDefeated(Enemy enemy){
        DialogManager dm;
        try{
            dm = new DialogManager("EnemyLines.mid.PlayerVictory");
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: EnemyLines.mid.PlayerVictory");
        }
    }
    
    // =============================================================================== //
    
    public void EnemyLines_HighTier_Greetings(Enemy enemy){
        DialogManager dm;
        try{
            dm = new DialogManager("EnemyLines.high.enters");
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: EnemyLines.high.enters");
        }
    }
    
    public void EnemyLines_HighTier_DefeatingPlayer(Enemy enemy){
        DialogManager dm;
        try{
            dm = new DialogManager("EnemyLines.high.PlayerDefeat");
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: EnemyLines.high.PlayerDefeat");
        }
    }
    
    public void EnemyLines_HighTier_GettingDefeated(Enemy enemy){
        DialogManager dm;
        try{
            dm = new DialogManager("EnemyLines.high.PlayerVictory");
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: EnemyLines.high.PlayerVictory");
        }
    }
    
    // =============================================================================== //
    
    public void EnemyLines_BossTier_Greetings(Enemy enemy){
        DialogManager dm;
        try{
            dm = new DialogManager("EnemyLines.boss.enters");
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: EnemyLines.mid.enters");
        }
    }
    
    public void EnemyLines_BossTier_DefeatingPlayer(Enemy enemy){
       DialogManager dm;
        try{
            dm = new DialogManager("EnemyLines.boss.PlayerDefeat");
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: EnemyLines.boss.PlayerDefeat");
        }
    }
    
    public void EnemyLines_BossTier_GettingDefeated(Enemy enemy){
        DialogManager dm;
        try{
            dm = new DialogManager("EnemyLines.boss.PlayerVictory");
            System.out.println(dm.getRandomLine());
        }
        catch(Exception e){
            System.out.println("Error Grabbing a random line. Category: EnemyLines.boss.PlayerVictory");
        
    }
    
    // =============================================================================== //
    /**
     * The following code is a template. This is can not be used outside this file.
     * On its own this function does nothing. You must change and provide things for it to work.
     *
     * Naming = convention starts with EnemyLines_
     * Type = is the type of monster ie. Boss_
     * Template = what is happening; ie. Start()
     */
    @SuppressWarnings("unused")
    private void EnemyLines_Type_Template(Enemy enemy){
        //This template has an example of at least 3 options
        Random rand = new Random();
        int randomChoice = rand.nextInt(3);// Total number of options within each section: 3+ 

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