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
        System.out.println("\tHow many custom lines:");
        System.out.println("\tTotal lines of code: ");
    }

    public void InformationPrints_Acknowledgments(){

    }
}
