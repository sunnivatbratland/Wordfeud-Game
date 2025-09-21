package no.uib.inf101.wordfeud.model.Tile;

public interface TileFactory {

    /**
     * Returns the next tile from the tile bag.
     * The tile is removed from the bag.
     *
     * @return the next Tile
     * @throws IllegalStateException if the tile bag is empty
     */
    public Tile getNext();

    /**
     * Checks if the tile bag is empty.
     *
     * @return true if no tiles remain, false otherwise
     */
    public boolean isEmpty();

    /**
     * Returns the number of remaining tiles in the bag.
     *
     * @return the number of tiles left
     */
    public int remainingTiles();
    
} 