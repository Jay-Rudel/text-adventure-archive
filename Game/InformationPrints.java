package Game;

import Game.GameGrid.*;

public class InformationPrints {
    public static void InformationPrints_PrintGameField(PlayGrid homeGrid[][]){
        for(int i = 0; i < homeGrid.length; i++){
            for(int j = 0; j < homeGrid.length; j++){
                if(homeGrid[i][j].getIsCurrentLocation()){
                    System.out.print("[x] ");
                }
                else if(homeGrid[i][j].getIsCastleTile() && homeGrid[i][j].getHasVisited()){
                    System.out.print("[C] ");
                }
                else if(homeGrid[i][j].getIsTownTile() && homeGrid[i][j].getHasVisited()){
                    System.out.print("[T] ");
                }
                else if(homeGrid[i][j].getIsBossTile() && homeGrid[i][j].getHasVisited()){
                    System.out.print("[B] ");
                }
                else{
                    System.out.print("[ ] ");
                }
            }
            System.out.println();
        }
    }

    public void InformationPrints_CoolInformation(){
        System.out.println("Here is some cool information about this project:");
        System.out.println("\tHow many files: 17");
        System.out.println("\t\tThere were a total of 14 files in c before being depricated and transfered to c");
        System.out.println("\tHow many custom lines:");
        System.out.println("\tTotal lines of code: 2726"); // as of 1/13/2026 10:26AM MST
        System.out.println("\tTotal number of commits: ");
        System.out.println("\tTotal Number of MD files outside the readme: 3");
        System.out.println("\t\tThese files are what has been worked on and what been completed as well as what could be added");
    }

    public void InformationPrints_Acknowledgments(){
        System.out.println("I Would like to give a special thank you to the people below.");
        System.out.println("\tMy Good friend Edude, thank you for helping me with some of the lines");
        System.out.println();
    }
}