package Game.WorldInteractions;

// Game imports
import Game.Enemy.Enemy;
import Game.Player.PlayerCMDS;

// Defualt imports
import java.util.Scanner;
import java.util.Random;

public class EnemyContent {
    public static int EnemyLoop(PlayerCMDS player, Scanner inputScanner){
        int validReturn = 0;



        return validReturn;
    }

    private void BossFight(Enemy boss){

    }

    private void enemyFight(Enemy enemy){
        int type = enemy.getEnemyType();
        String choice;
    
        System.out.println("You have encountered a "+ enemy.getEnemyName() +". Good luck in your fight.");
        while(enemy.getIsEnemyAlive() == true){
            choice = "";
            System.out.println("Your enemy has " + enemy.getEnemyHP() + " health remaining. What would you like to do? (fight, run, heal)");
            // fgets();
            
            if(choice == "fight"){
                System.out.println("You have chosen to fight. How would you like to engage?");
                // fgets();
            }
            else if(choice == "run"){
    
            }
            else if(choice == "heal"){
    
            }
            else{
                System.out.println("Hmm. That doesnt seem like a choice that you have here. Try to chose between fighting, running, or healing at this time");
                System.out.println("So what would you like to do?");
            }
        }
    }
}