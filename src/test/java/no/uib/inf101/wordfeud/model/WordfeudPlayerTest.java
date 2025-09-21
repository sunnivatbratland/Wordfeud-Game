package no.uib.inf101.wordfeud.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import no.uib.inf101.grid.Grid;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.wordfeud.model.Tile.*;

public class WordfeudPlayerTest {


    @Test
    public void testIsOutOfTilesFailTest() {
        WordfeudModel model = new WordfeudModel("Player 1", "Player 2");
        assertFalse(model.getCurrentPlayer().isOutOfTiles());
    }

    @Test
    public void testIsOutOfTilesTest() {
        WordfeudModel model = new WordfeudModel("Player 1", "Player 2");
        Grid<Tile> rack = model.getCurrentPlayer().getRack();
        for (GridCell<Tile> cell : rack.getCells()) {
            rack.set(cell.pos(), null);
        }
        assertTrue(model.getCurrentPlayer().isOutOfTiles());
    }

    @Test
    public void sameNameShouldBeEqualTest() {
        TileBag bag = new TileBag();
        WordfeudPlayer player1 = new WordfeudPlayer("Player 1", bag);
        WordfeudPlayer player2 = new WordfeudPlayer("Player 1", bag);

        assertEquals(player1, player2);
        assertEquals(player1.hashCode(), player2.hashCode());
    }

    @Test
    public void differentNameShouldNotBeEqualTest() {
        TileBag bag = new TileBag();
        WordfeudPlayer player1 = new WordfeudPlayer("Player 1", bag);
        WordfeudPlayer player2 = new WordfeudPlayer("Player 2", bag);


        assertNotEquals(player1, player2);
    }

    @Test
    public void sameInstanceShouldBeEqualTest() {
        TileBag bag = new TileBag();
        WordfeudPlayer player1 = new WordfeudPlayer("Player 1", bag);

        assertEquals(player1, player1); 
    }

    @Test
    public void nullShouldNotBeEqualTest() {
        TileBag bag = new TileBag();
        WordfeudPlayer player1 = new WordfeudPlayer("Player 1", bag);

        assertNotEquals(player1, null);
    }

    @Test
    public void differentClassShouldNotBeEqualTest() {
        TileBag bag = new TileBag();
        WordfeudPlayer player1 = new WordfeudPlayer("Player 1", bag);

        assertNotEquals(player1, "Player 1"); 
    }

    @Test
    public void equalNamesButDifferentTileBagsShouldNotBeEqualTest() {
        WordfeudPlayer p1 = new WordfeudPlayer("Player 1", new TileBag());
        WordfeudPlayer p2 = new WordfeudPlayer("Player 1", new TileBag());

        assertNotEquals(p1, p2);  
    }

    @Test
    public void hashCodeShouldDifferForDifferentTileBags() {
        WordfeudPlayer player1 = new WordfeudPlayer("Player", new TileBag());
        WordfeudPlayer player2 = new WordfeudPlayer("Player", new TileBag());

        assertNotEquals(player1.hashCode(), player2.hashCode());
    }

    @Test
    public void hashCodeShouldMatchWhenSameNameAndTileBag() {
        TileBag sharedBag = new TileBag();
        WordfeudPlayer player1 = new WordfeudPlayer("Player", sharedBag);
        WordfeudPlayer player2 = new WordfeudPlayer("Player", sharedBag);

        assertEquals(player1.hashCode(), player2.hashCode());
    }

}

