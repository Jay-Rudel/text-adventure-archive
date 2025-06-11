package Game.Enemy;

// Game imports

// Default imports
import java.util.Random;

public class EnemyTypes {
        
    /**
     * choice: if 0 then it will randomize
     */
    public void LowTier(Enemy newEnemy, int choice){
        newEnemy.setEnemyType(0);
    }

    /**
     * choice: if 0 then it will randomize
     */
    public void MidTier(Enemy newEnemy, int choice){
        newEnemy.setEnemyType(1);
    }

    /**
     * choice: if 0 then it will randomize
     */
    public void HighTier(Enemy newEnemy, int choice){
        newEnemy.setEnemyType(2);
    }

    /**
     * choice: if 0 then it will randomize
     * 1: Frost Lich
     * 2: Dark Lich
     * 3: Dragon
     * 4: Naga
     * 5: Necramancer
     */
    public void bosses(Enemy newEnemy, int choice){
        int randomNumber;
        Random rand = new Random();
        if(choice != 0){
            randomNumber = choice;
        }
        else{
            randomNumber = rand.nextInt(5) + 1;
            randomNumber++;
        }
        
        if(randomNumber == 1){
            newEnemy.setEnemyName("Frost Lich");
        }
        else if(randomNumber == 2){
            newEnemy.setEnemyName("Dark Lich");
        }
        else if(randomNumber == 3){
            newEnemy.setEnemyName("Dragon");
        }
        else if(randomNumber == 4){
            newEnemy.setEnemyName("Naga");
        }
        else{
            newEnemy.setEnemyName("Necromancer");
        }

        newEnemy.setEnemyType(3);
        newEnemy.setEnemyDamge(25);
        newEnemy.setEnemyHP(500);
        newEnemy.setIsEnemyAlive(true);
        newEnemy.setEnemyDmgResist(0.3); // 30% damage Resist. If hit for 100 only 70 actually gets applied;
    } 
}