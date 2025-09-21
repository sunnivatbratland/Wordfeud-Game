package no.uib.inf101.wordfeud.controller;

import java.util.List;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.Grid;
import no.uib.inf101.wordfeud.model.GameState;
import no.uib.inf101.wordfeud.model.WordfeudPlayer;
import no.uib.inf101.wordfeud.model.Tile.Tile;

public interface ControllableWordfeudModel {

    /**
     * Returns the letter tile at the given board position, or null if none.
     *
     * @param pos the board position to check
     * @return the letter (A–Z) at the position, or null if absent
     */
    String getTileLetterAtBoardPosition(CellPosition pos);

    /**
     * Returns the letter tile at the given rack index for the current player.
     *
     * @param tileIndex the index of the tile in the rack
     * @return the letter at the given rack position, or null if empty
     */
    String getTileLetterAtRackPosition(int tileIndex);

   
    /**
     * Validates the current move based on game rules and dictionary.
     * <p>
     * Checks if tiles are placed correctly, connected, in a straight line,
     * and form valid words. Updates game state, score, and player turn if valid.
     *
     * @param dictionary a list of valid words
     * @return true if the move is legal and applied, false otherwise
     */
    boolean isMoveLegal(List<String> dictionary);


   /**
     * Validates the current move based on game rules and dictionary.
     * <p>
     * Checks if tiles are placed correctly, connected, in a straight line,
     * and form valid words. Updates game state, score, and player turn if valid.
     *
     * @param dictionary a list of valid words
     * @return true if the move is legal and applied, false otherwise
     */
    boolean isPermanentTileAt(CellPosition pos);

    /**
     * Returns the current state of the game.
     *
     * @return the current GameState
     */
    GameState getState();

    /**
     * Returns the player whose turn it is.
     *
     * @return the current WordfeudPlayer
     */
    WordfeudPlayer getCurrentPlayer();

    /**
     * Increments the count of consecutive passes and updates the game state.
     * <p>
     * Ends the game if 4 passes occur in a row; otherwise, resets last points,
     * shows overlay, and switches to the next player.
     */
    void incrementConsecutivePasses();

    /**
     * Handles the give up action and ends the game.
     */
    void clickOnGiveUpButton();

    /**
     * Handles pressing the space key and resumes the game.
     */
    void pressedOnSpace();

    /**
     * Moves a tile from one grid to another.
     *
     * @param fromGrid The source grid (rack or board)
     * @param fromPos The position in the source grid
     * @param toGrid The destination grid (rack or board)
     * @param toPos The position in the destination grid
     */
    void moveTile(Grid<Tile> fromGrid, CellPosition fromPos, Grid<Tile> toGrid, CellPosition toPos);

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
     * @return the Grid representing the current player's tile rack
     */
	  Grid<Tile> getTileBoard();

    /**
     * Moves all newly placed tiles back to the current player's rack.
     * Used to undo the current turn before it is finalized.
     */
    void recallTilesToRack();
}

