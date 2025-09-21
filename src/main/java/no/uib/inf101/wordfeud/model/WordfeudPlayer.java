package no.uib.inf101.wordfeud.model;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.Grid;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.wordfeud.model.Tile.Tile;
import no.uib.inf101.wordfeud.model.Tile.TileBag;

public class WordfeudPlayer {
    private final String name;
    private final Grid<Tile> rack;
    private int score;
    private TileBag tileBag;

    public WordfeudPlayer(String name, TileBag tileBag) {
        this.name = name;
        this.tileBag = tileBag;
        this.rack = new Grid<>(1, 7); 
        refillRack();
        this.score = 0;
    }

    /**
     * Returns the name of the player.
     *
     * @return the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the player's tile rack.
     *
     * @return a grid representing the player's tile rack
     */
    public Grid<Tile> getRack() {
        return rack;
    }

    /**
     * Returns the player's current score.
     *
     * @return the score
     */
    public int getScore() {
        return score;
    }

    /**
     * Adds the given number of points to the player's score.
     *
     * @param points the points to add
     */
    public void addScore(int points) {
        this.score += points;
    }

    /**
     * Refills the player's rack with tiles from the tile bag,
     * filling only empty positions and stopping if the tile bag is empty.
     */
    public void refillRack(){
        for (int col = 0; col < rack.cols(); col++) {
            CellPosition pos = new CellPosition(0, col);
            if (rack.get(pos) == null && !tileBag.isEmpty()) {
                Tile tile = tileBag.getNext();
                rack.set(pos, tile);
            } 
        }
    }

    /**
     * Checks if the player's rack is empty (i.e., all tiles have been played).
     *
     * @return true if the rack is empty, false otherwise
     */
    public boolean isOutOfTiles() {
        for (GridCell<Tile> cell : rack.getCells()) {
            if (cell.elem() != null) return false;
        }
        return true;
    }


    @Override
    public boolean equals(Object other) {
        if (other == this) return true;
        if (!(other instanceof WordfeudPlayer)) return false;

        WordfeudPlayer player = (WordfeudPlayer) other;
        return this.name.equals(player.name) && this.tileBag == player.tileBag;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, System.identityHashCode(tileBag));
    }
}

