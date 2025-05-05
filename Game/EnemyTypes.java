package Game;
import java.util.Random;

import Game.Types.*;

public class EnemyTypes {
    
/**
 * choice: if 0 then it will randomize
 */
void LowTier(Enemy newEnemy, int choice){
    newEnemy.setMonsterType(0);
}

/**
 * choice: if 0 then it will randomize
 */
void MidTier(Enemy newEnemy, int choice){
    newEnemy.setMonsterType(1);
}

/**
 * choice: if 0 then it will randomize
 */
void HighTier(Enemy newEnemy, int choice){
    newEnemy.setMonsterType(2);
}

/**
 * choice: if 0 then it will randomize
 * 1: Frost Lich
 * 2: Dark Lich
 * 3: Dragon
 * 4: Naga
 * 5: Necramancer
 */
void bosses(Enemy newEnemy, int choice){
    int randomNumber;
    if(choice != 0){
        randomNumber = choice;
    }
    else{
        randomNumber = rand() % 5;
        randomNumber++;
    }
    
    if(randomNumber == 1){
        newEnemy.setMonsterName("Frost Lich");
    }
    else if(randomNumber == 2){
        newEnemy.setMonsterName("Dark Lich");
    }
    else if(randomNumber == 3){
        newEnemy.setMonsterName("Dragon");
    }
    else if(randomNumber == 4){
        newEnemy.setMonsterName("Naga");
    }
    else{
        newEnemy.setMonsterName("Necromancer");
    }

    newEnemy.setMonsterType(3);
    newEnemy.setdamage(25);
    newEnemy.setHP(500);
    newEnemy.setAlive();
    newEnemy.setDamageResist(0.3); // 30% damage Resist. If hit for 100 only 70 actually gets applied;
} 
}
