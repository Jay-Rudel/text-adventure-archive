package Game.GameGui;

/**
 * A custom Tile that knows it's row & col coordinates, What type of tile it is.
 * Ie. Boss, Castle, Current location, town, and if its been visited or not.
 * 
 * @author Jay Rudel
 */
public class GameGridTile {
    private int row;
    private int col;
    private boolean bossTile;
    private boolean castleTile;
    private boolean townTile;
    private boolean currentTile;

    private boolean isHidden;
   
    public GameGridTile(int row, int col){
        this.row = row;
        this.col = col;
        bossTile = false;
        castleTile = false;
        townTile = false;
        currentTile = false;
        isHidden = true;
    }

    /**
     * 
     * @return True if boss tile else false
     */
    public boolean isBossTile(){
        return bossTile;
    }

    /**
     * 
     * @param status True if boss else false
     */
    public void setBossTile(boolean status){
        bossTile = status;
    }

    public boolean isCastleTile(){
        return castleTile;
    }

    /**
     * 
     * @param status True if boss else false
     */
    public void setCastleTile(boolean status){
        castleTile = status;
    }

    public boolean isTownTile(){
        return townTile;
    }

    /**
     * 
     * @param status True if boss else false
     */
    public void setTownTile(boolean status){
        townTile = status;
    }

    public boolean isCurrentTile(){
        return currentTile;
    }

    /**
     * 
     * @param status True if boss else false
     */
    public void setIsCurrentLocation(boolean status){
        currentTile = status;
    }

    public boolean isTileHidden(){
        return isHidden;
    }

    /**
     * 
     * @param status True if boss else false
     */
    public void setHidden(boolean status){
        isHidden = status;
    }
}
