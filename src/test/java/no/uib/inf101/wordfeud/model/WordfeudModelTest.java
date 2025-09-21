package no.uib.inf101.wordfeud.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.List;

import org.junit.jupiter.api.Test;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.wordfeud.model.Tile.Tile;
import no.uib.inf101.wordfeud.util.ReadFile;

public class WordfeudModelTest {
        @Test
    void bonusTilesAreCorrectlySetTest() {
        WordfeudModel model = new WordfeudModel("Player1", "Player2");

        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(0, 7)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(14, 7)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(1, 1)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(1, 13)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(13, 1)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(13, 13)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(2, 6)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(2, 8)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(12, 6)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(12, 8)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(4, 6)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(4, 8)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(10, 6)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(10, 8)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(6, 2)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(6, 4)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(6, 10)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(6, 12)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(8, 2)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(8, 4)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(8, 10)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(8, 12)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(7, 0)));
        assertEquals(Bonus.DL, model.getBonusGrid().get(new CellPosition(7, 14)));

        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(0, 0)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(0, 14)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(14, 0)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(14, 14)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(1, 5)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(1, 9)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(13, 5)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(13, 9)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(3, 3)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(3, 11)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(11, 3)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(11, 11)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(5, 1)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(5, 13)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(9, 1)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(9, 13)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(5, 5)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(5, 9)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(9, 5)));
        assertEquals(Bonus.TL, model.getBonusGrid().get(new CellPosition(9, 9)));

        assertEquals(Bonus.DW, model.getBonusGrid().get(new CellPosition(2, 2)));
        assertEquals(Bonus.DW, model.getBonusGrid().get(new CellPosition(2, 12)));
        assertEquals(Bonus.DW, model.getBonusGrid().get(new CellPosition(12, 2)));
        assertEquals(Bonus.DW, model.getBonusGrid().get(new CellPosition(12, 12)));
        assertEquals(Bonus.DW, model.getBonusGrid().get(new CellPosition(3, 7)));
        assertEquals(Bonus.DW, model.getBonusGrid().get(new CellPosition(11, 7)));
        assertEquals(Bonus.DW, model.getBonusGrid().get(new CellPosition(4, 4)));
        assertEquals(Bonus.DW, model.getBonusGrid().get(new CellPosition(4, 10)));
        assertEquals(Bonus.DW, model.getBonusGrid().get(new CellPosition(10, 4)));
        assertEquals(Bonus.DW, model.getBonusGrid().get(new CellPosition(10, 10)));
        assertEquals(Bonus.DW, model.getBonusGrid().get(new CellPosition(7, 3)));
        assertEquals(Bonus.DW, model.getBonusGrid().get(new CellPosition(7, 11)));

        assertEquals(Bonus.TW, model.getBonusGrid().get(new CellPosition(0, 4)));
        assertEquals(Bonus.TW, model.getBonusGrid().get(new CellPosition(0, 10)));
        assertEquals(Bonus.TW, model.getBonusGrid().get(new CellPosition(14, 4)));
        assertEquals(Bonus.TW, model.getBonusGrid().get(new CellPosition(14, 10)));
        assertEquals(Bonus.TW, model.getBonusGrid().get(new CellPosition(4, 0)));
        assertEquals(Bonus.TW, model.getBonusGrid().get(new CellPosition(4, 14)));
        assertEquals(Bonus.TW, model.getBonusGrid().get(new CellPosition(10, 0)));
        assertEquals(Bonus.TW, model.getBonusGrid().get(new CellPosition(10, 14)));

        assertEquals(Bonus.CENTER, model.getBonusGrid().get(new CellPosition(7, 7)));
    }


    @Test
    void fillButtonsRowTest(){
        WordfeudModel model = new WordfeudModel("Player 1", "Player 2"); 
        assertEquals("Play", model.getButtonsBoard().get(new CellPosition(0, 0)));
        assertEquals("Clear", model.getButtonsBoard().get(new CellPosition(0, 1)));
        assertEquals("Pass", model.getButtonsBoard().get(new CellPosition(0, 2)));
        assertEquals("Give up", model.getButtonsBoard().get(new CellPosition(0, 3)));
        assertEquals("Player 1: 0", model.getButtonsBoard().get(new CellPosition(0, 4)));
        assertEquals("Player 2: 0", model.getButtonsBoard().get(new CellPosition(0, 5)));
        assertEquals("Tiles left: 88", model.getButtonsBoard().get(new CellPosition(0, 6)));
    }

    @Test
    void getStateTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");
        assertEquals(GameState.PLAYING, model.getState());
    }


    @Test
    void getWordfeudBoardTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");
        assertNotNull(model.getWordfeudBoard());
    }

    @Test
    void getTileBoardTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");
        assertNotNull(model.getTileBoard());
    }

    @Test
    void getButtonsBoardTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");
        assertNotNull(model.getButtonsBoard());
    }

    @Test
    void moveTileOntoPermanentTileFailTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        model.getWordfeudBoard().set(new CellPosition(7, 7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(7, 8), Tile.newTile("I"));

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");
        assertTrue(model.isMoveLegal(dictionary));

        CellPosition tileRackPos = new CellPosition(0, 0);
        CellPosition occupiedBoardPos = new CellPosition(7, 7);

        assertThrows(IllegalArgumentException.class, () -> {
            model.moveTile(model.getTileBoard(), tileRackPos, model.getWordfeudBoard(), occupiedBoardPos);
        });
        
    }

    @Test
    void movePermanentFailTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        model.getWordfeudBoard().set(new CellPosition(7, 7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(7, 8), Tile.newTile("I"));

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");
        assertTrue(model.isMoveLegal(dictionary));

        CellPosition permanentTilePos = new CellPosition(7, 7);

        assertThrows(IllegalArgumentException.class, () -> {
            model.moveTile(model.getWordfeudBoard(), permanentTilePos, model.getWordfeudBoard(), new CellPosition(0, 0));
        }); 
    }

    @Test
    void moveEmptyCellFailTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        model.moveTile(model.getTileBoard(), new CellPosition(0, 0), model.getWordfeudBoard(), new CellPosition(0, 0));

        assertThrows(IllegalArgumentException.class, () -> {
            model.moveTile(model.getTileBoard(), new CellPosition(0, 0), model.getWordfeudBoard(), new CellPosition(2, 0));
        }); 
    }

    @Test
    void moveOntoTileTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        model.moveTile(model.getTileBoard(), new CellPosition(0, 0), model.getWordfeudBoard(), new CellPosition(0, 0));


        assertThrows(IllegalArgumentException.class, () -> {
            model.moveTile(model.getTileBoard(), new CellPosition(0, 1), model.getWordfeudBoard(), new CellPosition(0, 0));
        }); 
    }


    @Test 
    void moveTileFromRackToBoardTest() {
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");
        CellPosition rackPos = new CellPosition(0, 0);
        CellPosition boardPos = new CellPosition(7, 7);

        Tile tile = model.getTileBoard().get(rackPos);
        model.moveTile(model.getTileBoard(), rackPos, model.getWordfeudBoard(), boardPos);

        assertEquals(tile, model.getWordfeudBoard().get(boardPos));
        assertNull(model.getTileBoard().get(rackPos));
    }

    @Test
    void moveTileBackToRackTest() {
        WordfeudModel model = new WordfeudModel("Player1", "Player2");
        CellPosition rackPos = new CellPosition(0, 0);
        CellPosition boardPos = new CellPosition(7, 7);

        Tile tile = model.getTileBoard().get(rackPos);
        assertNotNull(tile); 

        model.moveTile(model.getTileBoard(), rackPos, model.getWordfeudBoard(), boardPos);

        for (int col = 0; col < model.getTileBoard().cols(); col++) {
            CellPosition toRack = new CellPosition(0, col);
            if (model.getTileBoard().get(toRack) == null) {
                model.moveTile(model.getWordfeudBoard(), boardPos, model.getTileBoard(), toRack);
                Tile movedBack = model.getTileBoard().get(toRack);
                assertNotNull(movedBack);
                assertEquals(tile.getLetter(), movedBack.getLetter());
                return;
            }
        }

        fail("No empty spot found in rack to move the tile back to.");
    }

    @Test
    void isPermanentTileAtTest() {
        WordfeudModel model = new WordfeudModel("Player1", "Player2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.getWordfeudBoard().set(new CellPosition(7, 7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(7, 8), Tile.newTile("I"));

        assertTrue(model.isMoveLegal(dictionary));

        assertTrue(model.isPermanentTileAt(new CellPosition(7, 7)));
    }


    @Test
    void getTileLetterAtBoardPositionTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");
        CellPosition pos = new CellPosition(7, 7);

        assertNull(model.getTileLetterAtBoardPosition(pos));
        model.getWordfeudBoard().set(pos, Tile.newTile("A"));
        assertEquals("A", model.getTileLetterAtBoardPosition(pos));
    }

    @Test
    void getTileLetterAtRackPositionTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        model.moveTile(model.getTileBoard(), new CellPosition(0, 0), model.getWordfeudBoard(), new CellPosition(0, 0));
        assertNull(model.getTileLetterAtRackPosition(0));
        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("A"));

        model.moveTile(model.getWordfeudBoard(), new CellPosition(7, 7), model.getTileBoard(), new CellPosition(0, 0));

        assertEquals("A", model.getTileLetterAtRackPosition(0));
    }

    @Test
    void testIfNewTilesPlacedTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        assertFalse(model.isMoveLegal(dictionary));
        assertEquals("No new tiles placed", model.getDisplayMessage());
    }

    @Test
    void checkIfCenterIsCoveredAndIfNewTilesArePlacedTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.getWordfeudBoard().set(new CellPosition(8,7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(9,7), Tile.newTile("I"));


        assertFalse(model.isMoveLegal(dictionary));
        model.getWordfeudBoard().set(new CellPosition(0, 0), Tile.newTile("A"));
        assertFalse(model.isMoveLegal(dictionary));
    
    }

    @Test
    void checkIfWordIsAtLeastTwoLetters(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");
        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("A"));

        assertFalse(model.isMoveLegal(dictionary));
    }


    @Test
    void checkIfMoveIsConnectedToPermanentTileFailedTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(7,8), Tile.newTile("I"));

        assertTrue(model.isMoveLegal(dictionary));

        model.getWordfeudBoard().set(new CellPosition(4,3), Tile.newTile("B"));
        assertFalse(model.isMoveLegal(dictionary));
        assertEquals("Tiles must connect to existing words", model.getDisplayMessage());
    }

    @Test
    void checkIfMoveIsConnectedToPermanentTileSuccessTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(7,8), Tile.newTile("I"));

        assertTrue(model.isMoveLegal(dictionary));

        model.getWordfeudBoard().set(new CellPosition(8,7), Tile.newTile("I"));

        assertTrue(model.isMoveLegal(dictionary));
        assertEquals("", model.getDisplayMessage());
    }

    @Test
    void checkIfGapBetweenTilesFailedTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(7,8), Tile.newTile("I"));

        assertTrue(model.isMoveLegal(dictionary));

        model.getWordfeudBoard().set(new CellPosition(8,7), Tile.newTile("I"));
        model.getWordfeudBoard().set(new CellPosition(10,7), Tile.newTile("E"));
        assertFalse(model.isMoveLegal(dictionary));
        assertEquals("Tiles must be placed continuously (no gaps)", model.getDisplayMessage());
    }

    @Test
    void checkIfGapBetweenTilesSuccessTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(8,7), Tile.newTile("I"));

        assertTrue(model.isMoveLegal(dictionary));

        assertTrue(dictionary.contains("wait"));

        model.getWordfeudBoard().set(new CellPosition(6,7), Tile.newTile("W"));
        model.getWordfeudBoard().set(new CellPosition(9,7), Tile.newTile("T"));
        assertTrue(model.isMoveLegal(dictionary));
    }

    @Test
    void checkIfTilesArePlacedInAStraigthLineFailTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(7,8), Tile.newTile("I"));

        assertTrue(model.isMoveLegal(dictionary));

        model.getWordfeudBoard().set(new CellPosition(8,7), Tile.newTile("I"));
        model.getWordfeudBoard().set(new CellPosition(6,8), Tile.newTile("E"));

        assertFalse(model.isMoveLegal(dictionary));
        assertEquals("Tiles must be placed in a straight line", model.getDisplayMessage());
    }

    @Test
    void checkIfHorizontalAndVerticalWordIsLegalTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("H"));
        model.getWordfeudBoard().set(new CellPosition(7,8), Tile.newTile("E"));
        model.getWordfeudBoard().set(new CellPosition(7,9), Tile.newTile("Y"));

        assertTrue(model.isMoveLegal(dictionary));

        model.getWordfeudBoard().set(new CellPosition(8,7), Tile.newTile("I"));
        model.getWordfeudBoard().set(new CellPosition(8,8), Tile.newTile("L"));
        model.getWordfeudBoard().set(new CellPosition(8,9), Tile.newTile("E"));

        assertTrue(dictionary.contains("ile")); //just double checking ile is a word in dictionary
        assertTrue(model.isMoveLegal(dictionary));
    }

    @Test
    void checkIfHorizontalWordIsLegalFailedTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("Q"));
        model.getWordfeudBoard().set(new CellPosition(7,8), Tile.newTile("Q"));

        assertFalse(model.isMoveLegal(dictionary));
        assertEquals("Illegal horizontal: qq ", model.getDisplayMessage());
    }

    @Test
    void testFixDisplayMessageInvalidHorizontalWord() {
        WordfeudModel model = new WordfeudModel("Player1", "Player2");

        model.getWordfeudBoard().set(new CellPosition(7, 7), Tile.newTile("X"));
        model.getWordfeudBoard().set(new CellPosition(7, 8), Tile.newTile("Z"));

        List<String> fakeDictionary = List.of("hello"); 

        model.isMoveLegal(fakeDictionary);

        assertEquals("Illegal horizontal: xz ", model.getDisplayMessage());
    }

    @Test
    void testFixDisplayMessageInvalidVerticalWord() {
        WordfeudModel model = new WordfeudModel("Player1", "Player2");

        model.getWordfeudBoard().set(new CellPosition(7, 7), Tile.newTile("X"));
        model.getWordfeudBoard().set(new CellPosition(8, 7), Tile.newTile("Z"));

        List<String> fakeDictionary = List.of("hello"); 

        model.isMoveLegal(fakeDictionary);

        assertEquals("Illegal vertical: xz ", model.getDisplayMessage());
    }

    @Test
    void testFixDisplayMessageInvalidVerticalAndHorizontalWord() {
        WordfeudModel model = new WordfeudModel("Player1", "Player2");

        model.getWordfeudBoard().set(new CellPosition(7, 7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(8, 7), Tile.newTile("I"));

        List<String> fakeDictionary = List.of("ai"); 

        model.isMoveLegal(fakeDictionary);

        model.getWordfeudBoard().set(new CellPosition(9, 7), Tile.newTile("Z"));
        model.getWordfeudBoard().set(new CellPosition(9, 8), Tile.newTile("B"));

        model.isMoveLegal(fakeDictionary);


        assertEquals("Illegal horizontal: zb      Illegal vertical: aiz ", model.getDisplayMessage());
    }

    @Test
    void getPreviewScoreSucessTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(7,8), Tile.newTile("I"));

        assertEquals(2, model.getPreviewScore(dictionary));
    }

    @Test
    void getPreviewScoreZeroPointsTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        assertEquals(0, model.getPreviewScore(dictionary));

        model.moveTile(model.getTileBoard(), new CellPosition(0, 0), model.getWordfeudBoard(), new CellPosition(0, 0));
        model.moveTile(model.getTileBoard(), new CellPosition(0, 1), model.getWordfeudBoard(), new CellPosition(0, 1));

        assertEquals(0, model.getPreviewScore(dictionary));

        model.recallTilesToRack();

        model.moveTile(model.getTileBoard(), new CellPosition(0, 0), model.getWordfeudBoard(), new CellPosition(0, 0));

        assertEquals(0, model.getPreviewScore(dictionary));

        model.incrementConsecutivePasses();

        model.moveTile(model.getTileBoard(), new CellPosition(0, 0), model.getWordfeudBoard(), new CellPosition(7, 7));
        model.moveTile(model.getTileBoard(), new CellPosition(0, 1), model.getWordfeudBoard(), new CellPosition(7, 9));

        assertEquals(0, model.getPreviewScore(dictionary));

        model.incrementConsecutivePasses();

        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(7,8), Tile.newTile("I"));

        model.isMoveLegal(dictionary);

        model.moveTile(model.getTileBoard(), new CellPosition(0, 0), model.getWordfeudBoard(), new CellPosition(7, 10));
        model.moveTile(model.getTileBoard(), new CellPosition(0, 1), model.getWordfeudBoard(), new CellPosition(7, 11));

        assertEquals(0, model.getPreviewScore(dictionary));

        model.recallTilesToRack();

        model.moveTile(model.getTileBoard(), new CellPosition(0, 0), model.getWordfeudBoard(), new CellPosition(7, 9));
        model.moveTile(model.getTileBoard(), new CellPosition(0, 1), model.getWordfeudBoard(), new CellPosition(6, 7));

        assertEquals(0, model.getPreviewScore(dictionary));        
        
    }







    @Test
    void checkUpdateScoreTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(7,8), Tile.newTile("I"));

        model.isMoveLegal(dictionary);
        assertEquals(2, model.getLastScoreAdded());
    }

    @Test
    void checkUpdateScoreOnBonusTilesTest() {
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");
        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        Tile c = Tile.newTile("C");
        Tile a = Tile.newTile("A");
        Tile r = Tile.newTile("R");
        Tile p = Tile.newTile("P");
        Tile e = Tile.newTile("E");
        Tile t = Tile.newTile("T");

        model.getWordfeudBoard().set(new CellPosition(7, 7), c);
        model.getWordfeudBoard().set(new CellPosition(7, 8), a);
        model.getWordfeudBoard().set(new CellPosition(7, 9), r);
        model.getWordfeudBoard().set(new CellPosition(7, 10), p);
        model.getWordfeudBoard().set(new CellPosition(7, 11), e);
        model.getWordfeudBoard().set(new CellPosition(7, 12), t);

        int sumScore = c.getLetterPoints() + a.getLetterPoints() + r.getLetterPoints()
             + p.getLetterPoints() + e.getLetterPoints() + t.getLetterPoints();

        model.isMoveLegal(dictionary);
        assertEquals(sumScore * 2, model.getLastScoreAdded()); 

        assertTrue(dictionary.contains("opt"));
        model.getWordfeudBoard().set(new CellPosition(6, 10), Tile.newTile("O")); 
        model.getWordfeudBoard().set(new CellPosition(8, 10), Tile.newTile("T")); 

        model.isMoveLegal(dictionary);

        int sumScore2DL = Tile.newTile("O").getLetterPoints() * 2
                + Tile.newTile("P").getLetterPoints()
                + Tile.newTile("T").getLetterPoints() * 2;

        assertEquals(sumScore2DL, model.getLastScoreAdded());

        model.getWordfeudBoard().set(new CellPosition(7, 13), Tile.newTile("S")); 

        model.isMoveLegal(dictionary);

        assertEquals(Tile.newTile("S").getLetterPoints() + sumScore, model.getLastScoreAdded());
    }


    @Test
    void checkIfMoveIsConnectedToPermanentTileTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(7,8), Tile.newTile("I"));

        assertTrue(model.isMoveLegal(dictionary));

        model.getWordfeudBoard().set(new CellPosition(4,3), Tile.newTile("B"));
        assertFalse(model.isMoveLegal(dictionary));
    }

    @Test
    void checkIfPointsAreGivenCorrectly(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("T"));
        model.getWordfeudBoard().set(new CellPosition(7,8), Tile.newTile("O"));
        model.getWordfeudBoard().set(new CellPosition(7,9), Tile.newTile("E"));
        
        assertTrue(model.isMoveLegal(dictionary));

        assertEquals(3, model.getLastScoreAdded());

        model.getWordfeudBoard().set(new CellPosition(8,7), Tile.newTile("I"));
        model.getWordfeudBoard().set(new CellPosition(8,8), Tile.newTile("N"));
        model.getWordfeudBoard().set(new CellPosition(8,9), Tile.newTile("S"));

        assertTrue(model.isMoveLegal(dictionary));

        assertEquals(9, model.getLastScoreAdded());
    }



    @Test
    void checkIntersectionPointsAreGivenCorrectly(){
        WordfeudModel model = new WordfeudModel("Player1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(7,8), Tile.newTile("I"));
        assertTrue(model.isMoveLegal(dictionary));

        model.getWordfeudBoard().set(new CellPosition(8,8), Tile.newTile("S"));

        assertTrue(model.isMoveLegal(dictionary));

        model.getWordfeudBoard().set(new CellPosition(8, 7), Tile.newTile("A"));

        assertTrue(model.isMoveLegal(dictionary));

        int expectedSum = Tile.newTile("A").getLetterPoints()* 3 + Tile.newTile("S").getLetterPoints();

        assertEquals(expectedSum, model.getLastScoreAdded());
    }

    @Test
    void updateScoreTest(){
        WordfeudModel model = new WordfeudModel("Player 1", "Player 2");

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(7,8), Tile.newTile("I"));

        assertTrue(model.isMoveLegal(dictionary));

        assertEquals(2, model.getOtherPlayer().getScore());
        assertEquals("Player 1: 2", model.getButtonsBoard().get(new CellPosition(0,4)));
        assertEquals("Player 2: 0", model.getButtonsBoard().get(new CellPosition(0,5)));
    }


    @Test
    void recallTilesToRackTest() {
        WordfeudModel model = new WordfeudModel("Player1", "Player2");

        CellPosition rackPos = new CellPosition(0, 0);
        CellPosition boardPos = new CellPosition(7, 7);

        Tile tile = model.getTileBoard().get(rackPos);

        model.moveTile(model.getTileBoard(), rackPos, model.getWordfeudBoard(), boardPos);

        assertEquals(tile, model.getWordfeudBoard().get(boardPos));
        assertNull(model.getTileBoard().get(rackPos));

        model.recallTilesToRack();

        boolean foundInRack = false;
        for (int col = 0; col < model.getTileBoard().cols(); col++) {
            CellPosition pos = new CellPosition(0, col);
            if (tile.equals(model.getTileBoard().get(pos))) {
                foundInRack = true;
                break;
            }
        }

        assertTrue(foundInRack);
    }

    @Test
    void incrementConsecutivePassesTest() {
        WordfeudModel model = new WordfeudModel("Player1", "Player2");


        model.moveTile(model.getTileBoard(), new CellPosition(0, 0), model.getWordfeudBoard(), new CellPosition(0, 0));
        model.moveTile(model.getTileBoard(), new CellPosition(0, 1), model.getWordfeudBoard(), new CellPosition(0, 1));


        model.incrementConsecutivePasses();

        Tile tile1 = model.getWordfeudBoard().get(new CellPosition(0, 0));
        Tile tile2 = model.getWordfeudBoard().get(new CellPosition(0, 1));

        boolean pos1Empty = tile1 == null;
        boolean pos2Empty = tile2 == null;

        assertTrue(pos1Empty && pos2Empty);
    }


    @Test
    void pressedOnSpaceTest(){
        WordfeudModel model = new WordfeudModel("Player1", "Player2");
        
        model.incrementConsecutivePasses();
        model.pressedOnSpace();

        assertEquals(GameState.PLAYING, model.getState());
    }


    @Test
    void gameOverOnGiveUpTest() {
        WordfeudModel model = new WordfeudModel("Player1", "Player2");

        model.clickOnGiveUpButton();

        assertEquals(GameState.GAME_OVER, model.getState());
    }

    @Test
    void gameOverAfterFourPassesTest() {
        WordfeudModel model = new WordfeudModel("Player1", "Player2");

        for (int i = 0; i < 4; i++) {
            model.incrementConsecutivePasses();
        }

        assertEquals(GameState.GAME_OVER, model.getState());
    }

    @Test
    void gameOverWhenRackEmptyAndTileBagEmptyFastTest() {
        WordfeudModel model = new WordfeudModel("Player1", "Player2");

        for (int i = 0; i < model.getTileBoard().cols(); i++) {
            model.getTileBoard().set(new CellPosition(0, i), null);
        }

        model.emptyTileBagForTest();

        model.getWordfeudBoard().set(new CellPosition(7,7), Tile.newTile("A"));
        model.getWordfeudBoard().set(new CellPosition(7,8), Tile.newTile("I"));

        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");
        model.isMoveLegal(dictionary);

        assertEquals(GameState.GAME_OVER, model.getState());
    }


    @Test
    void newTileTest(){
    
        assertThrows(IllegalArgumentException.class, () -> {
            Tile.newTile("Æ");
        });
    }
}













// public void placeTileLetterOnBoardFromBoard(String tileLetter, CellPosition boardPos) {
//     String boardValue = wordfeudBoard.get(boardPos);
//     if (boardValue != null && boardValue.matches("[A-Z]")) {
//         throw new IllegalArgumentException("Board position already occupied: " + boardPos);
//     }
//     wordfeudBoard.set(boardPos, tileLetter);
// }


// public void insertTileIntoFirstEmptyRackSlot(String tile) {
//     for (int col = 0; col < tileBoard.cols(); col++) {
//         if (tileBoard.get(new CellPosition(0, col)) == null) {
//             tileBoard.set(new CellPosition(0, col), tile);
//             return;
//         }
//     }
//     throw new IllegalStateException("Tile rack is full.");
// }


// public String getTileLetterAtBoardPosition(CellPosition pos) {
//     String val = wordfeudBoard.get(pos);

//     if (val != null && val.matches("[A-Z]")) {
//         return val;
//     } else {
//         return null;
//     }
// }

// public void removeTileFromBoard(CellPosition pos) {
//     String bonus = bonusGrid.get(pos);  
//     wordfeudBoard.set(pos, bonus);
// }

// public String getTileLetterAtRackPosition(int tileIndex) {
//     return tileBoard.get(new CellPosition(0, tileIndex));
// }




// package no.uib.inf101.tetris.model;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertFalse;
// import static org.junit.jupiter.api.Assertions.assertTrue;

// import java.util.ArrayList;
// import java.util.HashSet;

// import org.junit.jupiter.api.Test;

// import no.uib.inf101.grid.CellPosition;
// import no.uib.inf101.grid.GridCell;
// import no.uib.inf101.tetris.model.Tile.TetrominoFactory;
// import no.uib.inf101.tetris.model.tetromino.PatternedTetrominoFactory;

// public class TetrisModelTest {

//     HashSet<GridCell> getCellSet(Iterable<GridCell> cells) {
//         HashSet<GridCell> set = new HashSet<>();
//         for (GridCell cell : cells) {
//             set.add(cell);
//         }
//         return set;
//     }
    
//     @Test
//     void moveTetronimoTest() {
//         TetrisModel model = new TetrisModel();
//         int bottom = 0;
//         for (GridCell cell : model.getFallingTetromino()) {
//             if (cell.pos().row() > bottom)
//                 bottom = cell.pos().row();
//         }
//         int numRowsLeft = model.getDimension().rows()-bottom;
//         for (int i=0; i<numRowsLeft-1; i++) {
//             assertTrue(model.moveTetromino(1, 0));
//         }
//         assertFalse(model.moveTetromino(1, 0));
//     }

//     @Test
//     void rotateTetrominoTest() {
//         TetrisBoard board = new TetrisBoard(10, 10);
//         TetrominoFactory factory = new PatternedTetrominoFactory("T");
//         TetrisModel model = new TetrisModel(board, factory);
//         assertTrue(model.moveTetromino(4, 0));
//         while (model.moveTetromino(0, -1));
//         assertTrue(model.rotateTetromino());
//         assertTrue(model.moveTetromino(0, -1));
        
//         // Check objects:
//         HashSet<GridCell> cells = getCellSet(model.getFallingTetromino());
//         assertTrue(cells.contains(new GridCell(new CellPosition(3, 0), 'T')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(4, 0), 'T')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(5, 0), 'T')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(4, 1), 'T')));

//         // Check bounce rotation to the left with length 3:
//         assertTrue(model.rotateTetromino());
//         cells = getCellSet(model.getFallingTetromino());
//         assertTrue(cells.contains(new GridCell(new CellPosition(4, 0), 'T')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(4, 1), 'T')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(4, 2), 'T')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(3, 1), 'T')));

//         // Check bounce rotation to the right with length 4:
//         model = new TetrisModel(board, new PatternedTetrominoFactory("I"));
//         assertTrue(model.moveTetromino(4, 0));
//         assertTrue(model.rotateTetromino());
//         while(model.moveTetromino(0, 1));
//         cells = getCellSet(model.getFallingTetromino());
//         assertTrue(cells.contains(new GridCell(new CellPosition(3, 9), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(4, 9), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(5, 9), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(6, 9), 'I')));

//         assertTrue(model.rotateTetromino());
//         cells = getCellSet(model.getFallingTetromino());
//         assertTrue(cells.contains(new GridCell(new CellPosition(5, 6), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(5, 7), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(5, 8), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(5, 9), 'I')));

//         // Check illegal rotation:
//         while(model.moveTetromino(1, 0));
//         assertFalse(model.rotateTetromino());
//     }

//     @Test
//     void dropTest() {
//         TetrisModel model = new TetrisModel(new TetrisBoard(5, 6), new PatternedTetrominoFactory("I"));
        
//         // Start position
//         HashSet<GridCell> cells = getCellSet(model.getFallingTetromino());
//         assertTrue(cells.contains(new GridCell(new CellPosition(0, 1), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(0, 2), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(0, 3), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(0, 4), 'I')));

//         model.dropTetromino();

//         // Board is updated:
//         cells = getCellSet(model.getTilesOnBoard());
//         assertTrue(cells.contains(new GridCell(new CellPosition(4, 1), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(4, 2), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(4, 3), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(4, 4), 'I')));

//         // New tetromino
//         cells = getCellSet(model.getFallingTetromino());
//         assertTrue(cells.contains(new GridCell(new CellPosition(0, 1), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(0, 2), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(0, 3), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(0, 4), 'I')));
//     }

//     @Test
//     void gameOverTest() {
//         TetrisModel model = new TetrisModel(new TetrisBoard(5, 6), new PatternedTetrominoFactory("I"));
//         for (int i=0; i<5; i++) {
//             assertTrue(model.getGameState()==GameState.ACTIVE_GAME);
//             model.dropTetromino();
//         }
//         assertTrue(model.getGameState()==GameState.GAME_OVER);
//     }

//     @Test
//     void clockTickTest() {
//         TetrisModel model = new TetrisModel(new TetrisBoard(3, 6), new PatternedTetrominoFactory("IO"));
        
//         model.clockTick();
//         HashSet<GridCell> cells = getCellSet(model.getFallingTetromino());
//         assertTrue(cells.contains(new GridCell(new CellPosition(1, 1), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(1, 2), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(1, 3), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(1, 4), 'I')));

//         model.clockTick();
//         cells = getCellSet(model.getFallingTetromino());
//         assertTrue(cells.contains(new GridCell(new CellPosition(2, 1), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(2, 2), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(2, 3), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(2, 4), 'I')));

//         model.clockTick();
//         cells = getCellSet(model.getTilesOnBoard());
//         assertTrue(cells.contains(new GridCell(new CellPosition(2, 1), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(2, 2), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(2, 3), 'I')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(2, 4), 'I')));
//         cells = getCellSet(model.getFallingTetromino());
//         assertTrue(cells.contains(new GridCell(new CellPosition(0, 2), 'O')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(0, 3), 'O')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(1, 2), 'O')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(1, 3), 'O')));

//         model.clockTick();
//         cells = getCellSet(model.getTilesOnBoard());
//         assertTrue(cells.contains(new GridCell(new CellPosition(0, 2), 'O')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(0, 3), 'O')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(1, 2), 'O')));
//         assertTrue(cells.contains(new GridCell(new CellPosition(1, 3), 'O')));

//         assertTrue(model.getGameState()==GameState.GAME_OVER);
//     }

//     @Test
//     void scoresTest() {
//         TetrisModel model = new TetrisModel(new TetrisBoard(10, 4), new PatternedTetrominoFactory("I"));
//         assertEquals(0, model.getLevel());
//         assertEquals(0, model.getScore());
//         assertEquals(0, model.getLines());
//         assertEquals(1000, model.getTimeInterval());
//         model.dropTetromino();
//         assertEquals(0, model.getLevel());
//         assertEquals(40, model.getScore());
//         assertEquals(1, model.getLines());

//         for (int i=0; i<4; i++) {
//             model.moveTetromino(3, 0);
//             model.rotateTetromino();
//             while(model.moveTetromino(0, 1));
//             while(model.moveTetromino(1, 0)); 
//             while(model.moveTetromino(0, -1));
//             model.dropTetromino(); 
//         }
//         assertEquals(0, model.getLevel());
//         assertEquals(1240, model.getScore());
//         assertEquals(5, model.getLines());

//         for (int i=0; i<6; i++) {
//             model.dropTetromino();
//         }

//         assertEquals(1, model.getLevel());
//         assertEquals(900, model.getTimeInterval());
//     }
// }
