package Game.GameGui;

import java.awt.Color;

@SuppressWarnings("unused")
public class GameGridPanel {
    // Colors
        // Black - (FOG OF WAR)
        // White - Visited
        // Pruple - Castle
        // Red - Enemy & Visited
        // Blue - Town
        // Green - Current Location
    
    
    /**
     * If the player has visited a tile and that tile is a type of something it will change color
     * @return Black - Unvisited
     * @return White - visited
     * @return Magenta - Castle
     * @return red - Enemy Square
     * @return Blue - Town
     * @return Green - Current Location
     */
    private Color colorBasedOnPosition(){
        return Color.black; // TODo: figure out how to color based on position
        // FIXMe: Below is just a basic layout. Not sure if it will work
    //     if(isHidden){
    //         return Color.black;
    //     }
        
    //     if(hasVisited){
    //         return Color.white;
    //     }

    //     if(isCastleTile){
    //         return Color.magenta;
    //     }

    //     if(isEnemy && currentLocation){
    //         return Color.red;
    //     }

    //     if(isTownTile){
    //         return Color.blue;
    //     }

    //     if(currentLocation){
    //         return Color.green;
    //     }
    }
}