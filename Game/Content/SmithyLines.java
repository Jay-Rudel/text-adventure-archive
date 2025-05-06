package Game.Content;

import Game.Types.*;

public class SmithyLines {

    public void SmithyLines_Greating(Player player){
        int randomChoice; // Total number of options within each section: 3+ 
    
        if(player.friendly.getLikableSmithyScore() > 100){ // Smithy likes you! good job!
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.friendly.getLikableSmithyScore() >50){ // Smithy doesnt hate you but doesnt fully like you either
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.friendly.getLikableSmithyScore() > -50 && player.friendly.getLikableSmithyScore() < 50){ // Completely Neutral
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.friendly.getLikableSmithyScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.friendly.getLikableSmithyScore() < -100){ // Smithy is pissed off with you
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
    }
    
    public void SmithyLines_Leaving(Player player){
        int randomChoice; // Total number of options within each section: 3+ 
    
        if(player.friendly.getLikableSmithyScore() > 100){ // Smithy likes you! good job!
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.friendly.getLikableSmithyScore() >50){ // Smithy doesnt hate you but doesnt fully like you either
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.friendly.getLikableSmithyScore() > -50 && player.friendly.getLikableSmithyScore() < 50){ // Completely Neutral
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.friendly.getLikableSmithyScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.friendly.getLikableSmithyScore() < -100){ // Smithy is pissed off with you
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
    }
    
    // =============================================================================== //
    
    /**
     * The following code is a template. This is can not be used outside this file.
     * On its own this function does nothing. You must change and provide things for it to work.
     */
    private void SmithyLines_Template(Player player){
        int randomChoice; // Total number of options within each section: 3+ 
        //This template has an example of at least 3 options
    
        if(player.friendly.getLikableSmithyScore() > 100){ // Smithy likes you! good job!
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.friendly.getLikableSmithyScore() >50){ // Smithy doesnt hate you but doesnt fully like you either
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.friendly.getLikableSmithyScore() > -50 && player.friendly.getLikableSmithyScore() < 50){ // Completely Neutral
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.friendly.getLikableSmithyScore() < -50){ // upset at the player but doesnt neccessarly want to kill you
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
        else if(player.friendly.getLikableSmithyScore() < -100){ // Smithy is pissed off with you
            System.out.println("");
            System.out.println("");
            System.out.println("");
        }
    }
}