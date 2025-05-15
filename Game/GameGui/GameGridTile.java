package Game.GameGui;

import java.awt.Point;
import javax.swing.JButton;

/**
 * A custom Tile that knows it's row & col coordinates, What type of tile it is.
 * Ie. Boss, Castle, Current location, town, and if its been visited or not.
 * 
 * @author Jay Rudel
 */
public class GameGridTile extends JButton{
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

    /**
	 * Return a Point with (x=row, y=column) coordinates corresponding to this
	 * TileButton's location in a grid.
	 * @return a Point with (x=row, y=column) coordinates
	 */
	public Point getLocation() {
		return new Point(row, col);
	}

    public int getXCord(){
        return row;
    }

    public int getYCord(){
        return col;
    }
}
