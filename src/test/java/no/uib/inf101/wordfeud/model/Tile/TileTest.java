package no.uib.inf101.wordfeud.model.Tile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class TileTest {
    @Test
    public void testValidTileCreation() {
        Tile tileA = Tile.newTile("a");
        assertEquals("A", tileA.getLetter());
        assertEquals(1, tileA.getLetterPoints());

        Tile tileZ = Tile.newTile("Z");
        assertEquals("Z", tileZ.getLetter());
        assertEquals(10, tileZ.getLetterPoints());
    }

    @Test
    public void testInvalidTileCreationThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            Tile.newTile("1");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Tile.newTile("@");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Tile.newTile("Å");
        });
    }
}
