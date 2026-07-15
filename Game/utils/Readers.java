// Package
package Game.utils;

//Game components

//Normal Imports

import java.util.Scanner;


public class Readers {
    
    // utilScanners

    // Private Constructor forcing outside calls.
    private Readers(){

    }

    /**
     * Reads until a answer of YES or NO has been inputed into the console.
     * 
     * Expects y, n, yes, or no 
     * 
     * Caps don't matter it returns the lower case of yes or no
     * 
     * @return yes or no
     * @param input is the current scanner
     */
    public static String readersYesNo(Scanner input){
        String returnString = "";
        boolean answered = false;
        while(!answered){
            returnString = input.nextLine().toLowerCase();

            if(returnString.equals("n")){
                returnString = "no";
            }
            else if (returnString.equals("y")){
                returnString = "yes";
            }

            if(returnString.equals("no") || returnString.equals("yes")){
                answered = true;
            }
            else{
                System.out.println("That doesnt seem like a valid choice. Please say <Yes> or <No>.");
            }
        }
        return returnString;
    }

    public String storeScanner(Scanner input){
        String returnString = "";



        return returnString;
    }

// ===================================================================== //
// ====================== Readers to run the game ====================== //
// ===================================================================== //

    /**
     * Reads from the console line and removes hanging space
     * @returns Cut version of console line (input: "go north" returns: north);
     */
    public static String gameReader(Scanner inputScanner){
        String returnString = "";
        String[] ValidArray = {"north", "south", "east", "west", "?", "print", "enter", "quit"};
        String[] lettersExpand = {"n", "s", "e", "w", "p", "q"}; // All these will be expanded into the ones above.
        boolean validResult = false;
        
        while(!validResult){
            returnString = inputScanner.nextLine().toLowerCase();

            for(int i = 0; i < ValidArray.length; i++){
                if(returnString.equals(ValidArray[i])){
                    validResult = true;
                    break;
                }
                if(!validResult){
                    for(int j = 0; j < lettersExpand.length; j++){
                        if(returnString.equals(lettersExpand[j])){
                            returnString = ExpandString(returnString);
                            validResult = true;
                            break;
                        }
                    }
                }
            }
        }

        return returnString;
    }

    /**
     * Reads from the console line and removes hanging space
     * @returns Cut version of console line (input: "go north" returns: north);
     */
    private static String ExpandString(String string){
        String result = "";

        if(string.equals("n")){
            result = "north";
        }
        else if(string.equals("e")){
            result = "east";
        }
        else if(string.equals("s")){
            result = "south";
        }
        else if(string.equals("w")){
            result = "west";
        }
        else if(string.equals("p")){
            result = "print";
        }
        else if(string.equals("q")){
            result = "quit";
        }

        return result;
    }

// ===================================================================== //

}
