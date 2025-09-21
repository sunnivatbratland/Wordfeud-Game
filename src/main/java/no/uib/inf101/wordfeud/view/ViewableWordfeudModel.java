package no.uib.inf101.wordfeud.view;

import java.util.List;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.Grid;
import no.uib.inf101.wordfeud.model.Bonus;
import no.uib.inf101.wordfeud.model.GameState;
import no.uib.inf101.wordfeud.model.WordfeudPlayer;
import no.uib.inf101.wordfeud.model.Tile.Tile;

public interface ViewableWordfeudModel {

    /**
     * Returns the current state of the Wordfeud board.
     * Each cell on the board contains a Tile, or null if no tile is placed.
     *
     * @return the Grid representing the board with placed tiles
     */
    Grid<Tile> getWordfeudBoard();


    /**
     * Returns the current player's tile rack.
     * Each cell contains a Tile, or null if the slot is empty.
     *
     * @return the Gridrepresenting the current player's tile rack
     */
	Grid<Tile> getTileBoard();

    /**
     * Returns the grid containing the buttons board.
     *
     * @return the Grid representing the buttons board
     */
    Grid<String> getButtonsBoard();

    /**
     * Checks if there is a permanent tile at the given position.
     *
     * @param pos the position to check
     * @return true if the tile is permanent, false otherwise
     */
    boolean isPermanentTileAt(CellPosition pos);

    /**
     * Returns the current message to be displayed to the user.
     *
     * @return the display message
     */
    String getDisplayMessage();

    /**
     * Returns the player whose turn it is.
     *
     * @return the current WordfeudPlayer
     */
    WordfeudPlayer getCurrentPlayer();
    
    /**
     * Returns the player whose turn it is not.
     *
     * @return the opposing WordfeudPlayer
     */
    WordfeudPlayer getOtherPlayer();

    /**
     * Returns the number of points added in the last move.
     *
     * @return the last score added
     */
    int getLastScoreAdded();

    /**
     * Returns the current state of the game.
     *
     * @return the current GameState
     */
    GameState getState();

    /**
     * Returns the grid of bonus tiles on the Wordfeud board.
     * Each cell contains a Bonus enum value indicating the bonus type,
     * or Bonus.NONE if the cell has no bonus.
     *
     * @return the Grid representing the bonus layout of the board
     */
    Grid<Bonus> getBonusGrid();

    /**
     * Calculates the score for the current move if it were played now.
     * Validates placement rules like alignment, gaps, and connectivity.
     *
     * @param dictionary List of valid words.
     * @return Score for the current move, or 0 if the move is invalid.
     */
    int getPreviewScore(List<String> dictionary);

    /**
     * Gets all tiles placed this turn (not permanent yet).
     *
     * @return List of positions with newly placed tiles.
     */
    List<CellPosition> getNewlyPlacedTiles();

}

