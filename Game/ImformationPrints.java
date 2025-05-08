package Game;
import Game.Types.*;

public class ImformationPrints {
    public void InformationPrints_PrintGameField(PlayGrid homeGrid[][], int gameSize){
        for(int i = 0; i < gameSize; i++){
            for(int j = 0; j < gameSize; j++){
                if(homeGrid[i][j].getIsCurrentLocation()){
                    System.out.println("[x] ");
                }
                else if(homeGrid[i][j].getIsCastleTile() && homeGrid[i][j].getHasVisited()){
                    System.out.println("[C] ");
                }
                else if(homeGrid[i][j].getIsTownTile() && homeGrid[i][j].getHasVisited()){
                    System.out.println("[T] ");
                }
                else if(homeGrid[i][j].getIsBossTile() && homeGrid[i][j].getHasVisited()){
                    System.out.println("[B] ");
                }
                else{
                    System.out.println("[ ] ");
                }
            }
            System.out.println("");
        }
    }

    public void InformationPrints_CoolInformation(){
        System.out.println("Here is some cool information about this project:");
        System.out.println("\tHow many files: 14");
        System.out.println("\t\tThere were a total of 14 files in c before being depricated and transfered to c");
        System.out.println("\tHow many custom lines:");
        System.out.println("\tTotal lines of code: ");
        System.out.println("\tTotal number of commits: ");
    }

    public void InformationPrints_Acknowledgments(){
        System.out.println("I Would like to give a special thank you to the people below.");
        System.out.println("\tMy Good friend Edude, thank you for helping me with some of the lines");
        System.out.println();
    }
}