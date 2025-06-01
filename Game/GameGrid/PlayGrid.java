package Game.GameGrid;

public class PlayGrid{
    private boolean canMoveNorth;
    private boolean canMoveEast;
    private boolean canMoveSouth;
    private boolean canMoveWest;

    private boolean isCurrentLocation;
    private boolean visited;

    private boolean isCastleTile;
    private boolean isTownTile;
    private boolean isBossTile;

    // ===================================================== Setters

    public PlayGrid(){
        canMoveEast = true;
        canMoveNorth = true;
        canMoveSouth = true;
        canMoveWest = true;

        isCurrentLocation = false;
        visited = false;

        isCastleTile = false;
        isTownTile = false;
        isBossTile = false;
    }
    
    public void setCanMoveNorth(boolean status){
        canMoveNorth = status;
    }
    
    public void setCanMoveEast(boolean status){
        canMoveEast = status;
    }

    public void setCanMoveSouth(boolean status){
        canMoveSouth = status;
    }

    public void setCanMoveWest(boolean status){
        canMoveWest = status;
    }

    public void setIsCurrentLocation(boolean status){
        isCurrentLocation = status;
    }

    public void setHasVisited(boolean status){
        visited = status;
    }

    public void setCastleTile(boolean status){
        isCastleTile = status;
    }

    public void setTownTile(boolean status){
        isTownTile = status;
    }

    public void setBossTile(boolean status){
        isBossTile = status;
    }
    // ===================================================== Getters

    public boolean getCanMoveNorth(){
        return canMoveNorth;
    }
    
    public boolean getCanMoveEast(){
        return canMoveEast;
    }

    public boolean getCanMoveWest(){
        return canMoveWest;
    }

    public boolean getCanMoveSouth(){
        return canMoveSouth;
    }
    
    public boolean getIsCurrentLocation(){
        return isCurrentLocation;
    }
    
    public boolean getHasVisited(){
        return visited;
    }

    public boolean getIsCastleTile(){
        return isCastleTile;
    }

    public boolean getIsTownTile(){
        return isTownTile;
    }

    public boolean getIsBossTile(){
        return isBossTile;
    }
}