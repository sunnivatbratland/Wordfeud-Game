package no.uib.inf101.wordfeud.model.Tile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.Test;

public class TilebagTest {
    @Test
    public void testBagIsNotEmptyAfterInit() {
        TileBag bag = new TileBag();
        assertFalse(bag.isEmpty());
        assertEquals(102, bag.remainingTiles()); 
    }

    @Test
    public void testGetNextReducesCount() {
        TileBag bag = new TileBag();
        int originalSize = bag.remainingTiles();
        Tile tile = bag.getNext();
        assertNotNull(tile);
        assertEquals(originalSize - 1, bag.remainingTiles());
    }

    @Test
    public void testIsEmptyReturnsTrueAfterAllTilesRemoved() {
        TileBag bag = new TileBag();
        for (int i = 0; i < 102; i++) {
            bag.getNext();
        }
        assertTrue(bag.isEmpty());
    }

    @Test
    public void testGetNextThrowsExceptionWhenEmpty() {
        TileBag bag = new TileBag();
        for (int i = 0; i < 102; i++) {
            bag.getNext();
        }

        assertThrows(IllegalStateException.class, bag::getNext);
    }

    @Test
    public void testAllTilesAreValidTiles() {
        TileBag bag = new TileBag();
        Set<String> allowedLetters = Set.of(
            "A","B","C","D","E","F","G","H","I","J","K","L",
            "M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"
        );

        while (!bag.isEmpty()) {
            Tile tile = bag.getNext();
            assertTrue(allowedLetters.contains(tile.getLetter()));
        }
    }
}
