package no.uib.inf101.wordfeud.model;

import java.util.*;
import no.uib.inf101.grid.*;
import no.uib.inf101.wordfeud.view.ViewableWordfeudModel;
import no.uib.inf101.wordfeud.controller.ControllableWordfeudModel;
import no.uib.inf101.wordfeud.model.Tile.*;

// /**
//  * The WordfeudModel class implements the core logic for a Wordfeud game.
//  * It manages the game board, tile racks, players, and game state.
//  * It also provides methods to handle moves, scoring, and game progression.
//  */
public class WordfeudModel implements ViewableWordfeudModel, ControllableWordfeudModel {

	private final Grid<Tile> wordfeudBoard = new Grid<>(15, 15);
	private final Grid<String> buttonsBoard = new Grid<>(1, 7);
	private final Grid<Bonus> bonusGrid = new Grid<>(15, 15);
	private final TileBag tileBag = new TileBag();

	private final Set<CellPosition> permanentTiles = new HashSet<>();
	private final WordfeudPlayer[] players = new WordfeudPlayer[2];
	private int currentPlayerIndex = 0;

	private boolean firstMove = true;
	private GameState gameState = GameState.PLAYING;
	private int lastPointsAdded = 0;
	private int consecutivePasses = 0;
	private int scoreThisTurn = 0;
	private String displayMessage = "";

	private final Set<String> latestInvalidHorizontalWords = new HashSet<>();
	private final Set<String> latestInvalidVerticalWords = new HashSet<>();

	public WordfeudModel(String player1, String player2) {
		players[0] = new WordfeudPlayer(player1, tileBag);
		players[1] = new WordfeudPlayer(player2, tileBag);
		setupBoard();
		fillButtonsRow();
	}

	private void setupBoard() {
		for (int row = 0; row < bonusGrid.rows(); row++) {
			for (int col = 0; col < bonusGrid.cols(); col++) {
				bonusGrid.set(new CellPosition(row, col), Bonus.NONE);
			}
		}
		setBonusTiles(new CellPosition(0, 7), Bonus.DL);
		setBonusTiles(new CellPosition(14, 7), Bonus.DL);

		setBonusTiles(new CellPosition(1, 1), Bonus.DL);
		setBonusTiles(new CellPosition(1, 13), Bonus.DL);
		setBonusTiles(new CellPosition(13, 1), Bonus.DL);
		setBonusTiles(new CellPosition(13, 13), Bonus.DL);

		setBonusTiles(new CellPosition(2, 6), Bonus.DL);
		setBonusTiles(new CellPosition(2, 8), Bonus.DL);
		setBonusTiles(new CellPosition(12, 6), Bonus.DL);
		setBonusTiles(new CellPosition(12, 8), Bonus.DL);
		setBonusTiles(new CellPosition(4, 6), Bonus.DL);
		setBonusTiles(new CellPosition(4, 8), Bonus.DL);
		setBonusTiles(new CellPosition(10, 6), Bonus.DL);
		setBonusTiles(new CellPosition(10, 8), Bonus.DL);

		setBonusTiles(new CellPosition(6, 2), Bonus.DL);
		setBonusTiles(new CellPosition(6, 4), Bonus.DL);
		setBonusTiles(new CellPosition(6, 10), Bonus.DL);
		setBonusTiles(new CellPosition(6, 12), Bonus.DL);
		setBonusTiles(new CellPosition(8, 2), Bonus.DL);
		setBonusTiles(new CellPosition(8, 4), Bonus.DL);
		setBonusTiles(new CellPosition(8, 10), Bonus.DL);
		setBonusTiles(new CellPosition(8, 12), Bonus.DL);

		setBonusTiles(new CellPosition(7, 0), Bonus.DL);
		setBonusTiles(new CellPosition(7, 14), Bonus.DL);

		setBonusTiles(new CellPosition(0, 0), Bonus.TL);
		setBonusTiles(new CellPosition(0, 14), Bonus.TL);
		setBonusTiles(new CellPosition(14, 0), Bonus.TL);
		setBonusTiles(new CellPosition(14, 14), Bonus.TL);

		setBonusTiles(new CellPosition(1, 5), Bonus.TL);
		setBonusTiles(new CellPosition(1, 9), Bonus.TL);
		setBonusTiles(new CellPosition(13, 5), Bonus.TL);
		setBonusTiles(new CellPosition(13, 9), Bonus.TL);

		setBonusTiles(new CellPosition(3, 3), Bonus.TL);
		setBonusTiles(new CellPosition(3, 11), Bonus.TL);
		setBonusTiles(new CellPosition(11, 3), Bonus.TL);
		setBonusTiles(new CellPosition(11, 11), Bonus.TL);

		setBonusTiles(new CellPosition(5, 1), Bonus.TL);
		setBonusTiles(new CellPosition(5, 13), Bonus.TL);
		setBonusTiles(new CellPosition(9, 1), Bonus.TL);
		setBonusTiles(new CellPosition(9, 13), Bonus.TL);

		setBonusTiles(new CellPosition(5, 5), Bonus.TL);
		setBonusTiles(new CellPosition(5, 9), Bonus.TL);
		setBonusTiles(new CellPosition(9, 5), Bonus.TL);
		setBonusTiles(new CellPosition(9, 9), Bonus.TL);

		setBonusTiles(new CellPosition(2, 2), Bonus.DW);
		setBonusTiles(new CellPosition(2, 12), Bonus.DW);
		setBonusTiles(new CellPosition(12, 2), Bonus.DW);
		setBonusTiles(new CellPosition(12, 12), Bonus.DW);

		setBonusTiles(new CellPosition(3, 7), Bonus.DW);
		setBonusTiles(new CellPosition(11, 7), Bonus.DW);

		setBonusTiles(new CellPosition(4, 4), Bonus.DW);
		setBonusTiles(new CellPosition(4, 10), Bonus.DW);
		setBonusTiles(new CellPosition(10, 4), Bonus.DW);
		setBonusTiles(new CellPosition(10, 10), Bonus.DW);

		setBonusTiles(new CellPosition(7, 3), Bonus.DW);
		setBonusTiles(new CellPosition(7, 11), Bonus.DW);

		setBonusTiles(new CellPosition(0, 4), Bonus.TW);
		setBonusTiles(new CellPosition(0, 10), Bonus.TW);
		setBonusTiles(new CellPosition(14, 4), Bonus.TW);
		setBonusTiles(new CellPosition(14, 10), Bonus.TW);

		setBonusTiles(new CellPosition(4, 0), Bonus.TW);
		setBonusTiles(new CellPosition(4, 14), Bonus.TW);
		setBonusTiles(new CellPosition(10, 0), Bonus.TW);
		setBonusTiles(new CellPosition(10, 14), Bonus.TW);

		setBonusTiles(new CellPosition(7, 7), Bonus.CENTER);
	}

	private void setBonusTiles(CellPosition pos, Bonus bonus) {
		bonusGrid.set(pos, bonus);
	}


	private void fillButtonsRow() {
		buttonsBoard.set(new CellPosition(0, 0), "Play");
		buttonsBoard.set(new CellPosition(0, 1), "Clear");
		buttonsBoard.set(new CellPosition(0, 2), "Pass");
		buttonsBoard.set(new CellPosition(0, 3), "Give up");
		buttonsBoard.set(new CellPosition(0, 4), players[0].getName() + ": " + players[0].getScore());
		buttonsBoard.set(new CellPosition(0, 5), players[1].getName() + ": " + players[1].getScore());
		buttonsBoard.set(new CellPosition(0, 6), "Tiles left: " + tileBag.remainingTiles());
	}

	@Override
	public GameState getState() {
		return gameState;
	}

	@Override
	public WordfeudPlayer getCurrentPlayer() {
		return players[currentPlayerIndex];
	}

	@Override
	public WordfeudPlayer getOtherPlayer() {
		return players[1 - currentPlayerIndex];
	}

	@Override
	public Grid<Tile> getWordfeudBoard() {
		return wordfeudBoard;
	}

	@Override
	public Grid<Tile> getTileBoard() {
		return getCurrentPlayer().getRack();
	}

	@Override
	public Grid<String> getButtonsBoard() {
		return buttonsBoard;
	}

	@Override
	public void moveTile(Grid<Tile> fromGrid, CellPosition fromPos, Grid<Tile> toGrid, CellPosition toPos) {
		displayMessage = "";
		if (fromGrid == wordfeudBoard && isPermanentTileAt(fromPos)){
			throw new IllegalArgumentException("Can't move a permanent tile");
		}
		if (toGrid == wordfeudBoard && isPermanentTileAt(toPos)){
			throw new IllegalArgumentException("Can't move to a permanent tile");
		}

		Tile tile = fromGrid.get(fromPos);
		if (tile == null){
			throw new IllegalArgumentException("No tile to move from " + fromPos);
		}

		Tile destination = toGrid.get(toPos);
		if (destination != null){
			throw new IllegalArgumentException("Destination already occupied at " + toPos);
		}
		
		fromGrid.set(fromPos, null);
		toGrid.set(toPos, tile);
	}

	@Override
	public boolean isPermanentTileAt(CellPosition pos) {
		return permanentTiles.contains(pos);
	}

	@Override
	public String getTileLetterAtBoardPosition(CellPosition pos) {
		Tile tile = wordfeudBoard.get(pos);
		if (tile == null) {
			return null;
		} else {
			return tile.getLetter();
		}
	}

	@Override
	public String getTileLetterAtRackPosition(int tileIndex) {
		Tile tile = getCurrentPlayer().getRack().get(new CellPosition(0, tileIndex));
		if (tile == null) {
			return null;
		} else {
			return tile.getLetter();
		}
	}


	@Override
	public boolean isMoveLegal(List<String> dictionary) {
		resetValues();

		if (getNewlyPlacedTiles().isEmpty()){
			displayMessage = "No new tiles placed";
			return false;
		}
		if (firstMove) {
			if (!checkIfCenterIsCovered()) {
				displayMessage = "You have to start with the first word in the center";
				return false;
			} 
			if (getNewlyPlacedTiles().size() == 1){
				displayMessage =  "Words must be at least 2 letters long";
				return false;
			}
		} else {
			if (!checkIfMoveIsConnectedToPermanentTile()) {
				displayMessage = "Tiles must connect to existing words";
				return false;
			}
		}
	
		if (checkIfGapBetweenTiles()) {
			displayMessage = "Tiles must be placed continuously (no gaps)";
			return false;
		}
		if (!checkIfTilesArePlacedInAStraightLine()) {
			displayMessage = "Tiles must be placed in a straight line";
			return false;
		}
		boolean horizontalValid = checkIfHorizontalWordsIsLegal(dictionary);
		boolean verticalValid = checkIfVerticalWordsIsLegal(dictionary);

		if (!(horizontalValid && verticalValid)) {
			fixDisplayMesssage();
			return false;
		}
	
		if (latestInvalidHorizontalWords.isEmpty() && latestInvalidVerticalWords.isEmpty()) {
			getCurrentPlayer().refillRack();
			updateScore(scoreThisTurn);
			nextPlayer();
			consecutivePasses = 0;
		}

		if (getCurrentPlayer().isOutOfTiles() && tileBag.isEmpty()){
			gameState = GameState.GAME_OVER;
		} else {
			gameState = GameState.SHOWING_OVERLAY;
		}
		
		Set<CellPosition> placedPositions = new HashSet<>(getNewlyPlacedTiles());

		markTilesAsPermanent(placedPositions);

		firstMove = false;
	
		return true;
	}

	public int getPreviewScore(List<String> dictionary) {
		scoreThisTurn = 0;
		latestInvalidHorizontalWords.clear();
		latestInvalidVerticalWords.clear();
	
		if (getNewlyPlacedTiles().isEmpty())
			return 0;
		if (firstMove && (!checkIfCenterIsCovered() || getNewlyPlacedTiles().size() == 1))
			return 0;
		if (!firstMove && !checkIfMoveIsConnectedToPermanentTile())
			return 0;
		if (checkIfGapBetweenTiles())
			return 0;
		if (!checkIfTilesArePlacedInAStraightLine())
			return 0;

		List<CellPosition> newTiles = new ArrayList<>(getNewlyPlacedTiles());

		for (GridCell<Tile> tile : getCurrentTilesOnBoard()) {
			if (tile.elem() == null) continue;
		
			if (isStartOfHorizontalWord(tile.pos())) {
				List<GridCell<Tile>> temp = new ArrayList<>();
				String word = collectHorizontalWordFrom(tile.pos(), temp);
				if (word.length() > 1) {
					scoreThisTurn += calculateWordScore(temp, new HashSet<>(newTiles));
				}
			}
		
			if (isStartOfVerticalWord(tile.pos())) {
				List<GridCell<Tile>> temp = new ArrayList<>();
				String word = collectVerticalWordFrom(tile.pos(), temp);
				if (word.length() > 1) {
					scoreThisTurn += calculateWordScore(temp, new HashSet<>(newTiles));
				}
			}
		}
		return scoreThisTurn; 
	}
	

	private void resetValues(){
		scoreThisTurn = 0;
		latestInvalidHorizontalWords.clear();
		latestInvalidVerticalWords.clear();
		displayMessage = "";
		lastPointsAdded = 0;
	}

	public List<CellPosition> getNewlyPlacedTiles(){
		List<CellPosition> newTiles = new ArrayList<>();
		for (GridCell<Tile> cell : getCurrentTilesOnBoard()){
			if (!permanentTiles.contains(cell.pos()) && wordfeudBoard.get(cell.pos()) != null){
				newTiles.add(cell.pos());
			}
		}
		return newTiles;
	}

	private List<GridCell<Tile>> getCurrentTilesOnBoard() {
		List<GridCell<Tile>> tiles = new ArrayList<>();
		for (int row = 0; row < wordfeudBoard.rows(); row++) {
		  for (int col = 0; col < wordfeudBoard.cols(); col++) {
			CellPosition pos = new CellPosition(row, col);
			Tile tile = wordfeudBoard.get(pos);
			if (tile != null) {
			  tiles.add(new GridCell<>(pos, tile));
			}
		  }
		}
		return tiles;
	  }
	  
	private boolean checkIfCenterIsCovered() {
		Tile centerTile = wordfeudBoard.get(new CellPosition(7, 7));
		if (centerTile == null) {
		  	return false;
		}
		return true;
	  }

	private boolean checkIfMoveIsConnectedToPermanentTile(){
		boolean anyTilesConnectedToPermanentTiles = false;
		for (CellPosition pos : getNewlyPlacedTiles()){
			if (connectedToPermanentTile(pos)){
				anyTilesConnectedToPermanentTiles = true;
				break;
			}
		}
		return anyTilesConnectedToPermanentTiles;
	}
	

	private boolean connectedToPermanentTile(CellPosition pos) {
		CellPosition up = new CellPosition(pos.row() - 1, pos.col());
		CellPosition down = new CellPosition(pos.row() + 1, pos.col());
		CellPosition left = new CellPosition(pos.row(), pos.col() - 1);
		CellPosition right = new CellPosition(pos.row(), pos.col() + 1);
	
		if (wordfeudBoard.positionIsOnGrid(up) && permanentTiles.contains(up)) return true;
		if (wordfeudBoard.positionIsOnGrid(down) && permanentTiles.contains(down)) return true;
		if (wordfeudBoard.positionIsOnGrid(left) && permanentTiles.contains(left)) return true;
		if (wordfeudBoard.positionIsOnGrid(right) && permanentTiles.contains(right)) return true;
	
		return false;
	}

	private boolean checkIfGapBetweenTiles(){
		Set<Integer> posRow = new HashSet<>();
		Set<Integer> posCol = new HashSet<>();

		for (CellPosition pos : getNewlyPlacedTiles()){
			posRow.add(pos.row());
			posCol.add(pos.col());
		}

		if (posRow.size() == 1 && posCol.size() > 1) {
			if (hasGapsBetweenTiles(posRow, posCol, true)) {
				return true;
			}
		} 
		if (posCol.size() == 1 && posRow.size() > 1) {
			if (hasGapsBetweenTiles(posCol, posRow, false)) {
				return true;
			}
		} 
		return false;
	}

	private boolean hasGapsBetweenTiles(Set<Integer> fixedSet, Set<Integer> variableSet, boolean horizontal) {
		int fixed = fixedSet.iterator().next();

		List<Integer> sorted = new ArrayList<>(variableSet);
		Collections.sort(sorted);

		int start = sorted.get(0);
		int end = sorted.get(sorted.size() - 1);

		for (int i = start; i <= end; i++) {
			CellPosition pos;
			if (horizontal) {
				pos = new CellPosition(fixed, i); 
			} else {
				pos = new CellPosition(i, fixed);
			}

			boolean isEmpty = !permanentTiles.contains(pos) && getTileLetterAtBoardPosition(pos) == null;
			if (isEmpty) {
				return true; 
			}
		}

		return false;
	}

	private boolean checkIfTilesArePlacedInAStraightLine(){
		Set<Integer> posRow = new HashSet<>();
		Set<Integer> posCol = new HashSet<>();

		for (CellPosition pos : getNewlyPlacedTiles()){
			posRow.add(pos.row());
			posCol.add(pos.col());
		}
		if (!(posRow.size() == 1 || posCol.size() == 1)){
			return false;
		}
		return true;
	}

	private boolean checkIfHorizontalWordsIsLegal(List<String> dictionary) {
		boolean isLegal = true;
		for (GridCell<Tile> tileCell : getCurrentTilesOnBoard()) {
		  Tile tile = tileCell.elem();
		  if (tile == null) continue;
	  
		  if (isStartOfHorizontalWord(tileCell.pos())) {
			List<GridCell<Tile>> tempPositions = new ArrayList<>();
			String word = collectHorizontalWordFrom(tileCell.pos(), tempPositions).toLowerCase();
			if (word.length() <= 1) continue;
	  
			if (!dictionary.contains(word)) {
			  latestInvalidHorizontalWords.add(word);
			  isLegal = false;
			} else {
			  scoreThisTurn += calculateWordScore(tempPositions, new HashSet<>(getNewlyPlacedTiles()));
			}
		  }
		}
		return isLegal;
	  }
	  
	  private boolean checkIfVerticalWordsIsLegal(List<String> dictionary) {
		boolean isLegal = true;
		for (GridCell<Tile> tileCell : getCurrentTilesOnBoard()) {
		  Tile tile = tileCell.elem();
		  if (tile == null) continue;
	  
		  if (isStartOfVerticalWord(tileCell.pos())) {
			List<GridCell<Tile>> tempPositions = new ArrayList<>();
			String word = collectVerticalWordFrom(tileCell.pos(), tempPositions).toLowerCase();
			if (word.length() <= 1) continue;
	  
			if (!dictionary.contains(word)) {
			  latestInvalidVerticalWords.add(word);
			  isLegal = false;
			} else {
			  scoreThisTurn += calculateWordScore(tempPositions, new HashSet<>(getNewlyPlacedTiles()));
			}
		  }
		}
		return isLegal;
	  }
	  
	  private boolean isStartOfHorizontalWord(CellPosition pos) {
		CellPosition left = new CellPosition(pos.row(), pos.col() - 1);
		return !wordfeudBoard.positionIsOnGrid(left) || wordfeudBoard.get(left) == null;
	  }
	  
	  private boolean isStartOfVerticalWord(CellPosition pos) {
		CellPosition above = new CellPosition(pos.row() - 1, pos.col());
		return !wordfeudBoard.positionIsOnGrid(above) || wordfeudBoard.get(above) == null;
	  }
	  
	  private String collectHorizontalWordFrom(CellPosition pos, List<GridCell<Tile>> positions) {
		StringBuilder word = new StringBuilder();
		int row = pos.row();
		int col = pos.col();
		while (true) {
		  CellPosition current = new CellPosition(row, col);
		  if (!wordfeudBoard.positionIsOnGrid(current)) break;
		  Tile tile = wordfeudBoard.get(current);
		  if (tile == null) break;
		  positions.add(new GridCell<>(current, tile));
		  word.append(tile.getLetter());
		  col++;
		}
		return word.toString();
	  }
	  
	  private String collectVerticalWordFrom(CellPosition pos, List<GridCell<Tile>> positions) {
		StringBuilder word = new StringBuilder();
		int row = pos.row();
		int col = pos.col();
		while (true) {
		  CellPosition current = new CellPosition(row, col);
		  if (!wordfeudBoard.positionIsOnGrid(current)) break;
		  Tile tile = wordfeudBoard.get(current);
		  if (tile == null) break;
		  positions.add(new GridCell<>(current, tile));
		  word.append(tile.getLetter());
		  row++;
		}
		return word.toString();
	  }


	private void fixDisplayMesssage(){
		if (!latestInvalidHorizontalWords.isEmpty() && !latestInvalidVerticalWords.isEmpty()){
			displayMessage += "Illegal horizontal: ";
			for (String illegalHorizontalWord: latestInvalidHorizontalWords){
				displayMessage += illegalHorizontalWord + " ";
			}
			displayMessage += "     Illegal vertical: ";
			for (String illegalVerticalWord : latestInvalidVerticalWords){
				displayMessage += illegalVerticalWord + " ";
			}
		} else if (!latestInvalidHorizontalWords.isEmpty()){
			displayMessage += "Illegal horizontal: ";
			for (String illegalHorizontalWord: latestInvalidHorizontalWords){
				displayMessage += illegalHorizontalWord + " ";
			}
		} else if (!latestInvalidVerticalWords.isEmpty()){
			displayMessage += "Illegal vertical: ";
			for (String illegalVerticalWord : latestInvalidVerticalWords){
				displayMessage += illegalVerticalWord + " ";
			}
		}
	}

	private void updateScore(int addToScore) {
		lastPointsAdded = addToScore;
		players[currentPlayerIndex].addScore(addToScore);

		buttonsBoard.set(new CellPosition(0, 4), players[0].getName()+ ": " + String.valueOf(players[0].getScore()));
		buttonsBoard.set(new CellPosition(0, 5),players[1].getName() + ": " + String.valueOf(players[1].getScore()));
		buttonsBoard.set(new CellPosition(0, 6), "Tiles left: " + String.valueOf(tileBag.remainingTiles()));
	}

	private int calculateWordScore(List<GridCell<Tile>> wordTiles, Set<CellPosition> newTiles) {
		if (wordTiles.isEmpty() || wordTiles.size() <= 1) return 0;
	
		boolean includesNewTile = false;
		for (GridCell<Tile> cell : wordTiles) {
			if (newTiles.contains(cell.pos())) {
				includesNewTile = true;
				break;
			}
		}
		if (!includesNewTile) return 0;
	
		int score = 0;
		int wordMultiplier = 1;
	
		for (GridCell<Tile> cell : wordTiles) {
			Tile tile = cell.elem();
			int letterScore = tile.getLetterPoints();
	
			if (newTiles.contains(cell.pos())) {
				Bonus bonus = bonusGrid.get(cell.pos());
				switch (bonus) {
					case DL -> letterScore *= 2;
					case TL -> letterScore *= 3;
					case DW -> wordMultiplier *= 2;
					case TW -> wordMultiplier *= 3;
					default -> {}
				}
			}
			score += letterScore;
		}
		return score * wordMultiplier;
	}
	
	private void nextPlayer() {
		currentPlayerIndex = 1 - currentPlayerIndex;
	}

	private void markTilesAsPermanent(Set<CellPosition> positions){
		permanentTiles.addAll(positions);
	}

	@Override
	public void recallTilesToRack() {
		displayMessage = "";
		List<CellPosition> newlyPlaced = getNewlyPlacedTiles();
		Grid<Tile> rack = getCurrentPlayer().getRack();

		for (CellPosition pos : newlyPlaced) {
			Tile tile = wordfeudBoard.get(pos);
			if (tile != null) {
				for (int i = 0; i < rack.cols(); i++) {
					CellPosition rackPos = new CellPosition(0, i);
					if (rack.get(rackPos) == null) {
					rack.set(rackPos, tile);
					wordfeudBoard.set(pos, null); 
					break;
					}
				}
			}
		}
	}


	@Override
	public void incrementConsecutivePasses(){
		if (!getNewlyPlacedTiles().isEmpty()){
			recallTilesToRack();
		}
		consecutivePasses +=1;
		if (consecutivePasses >= 4){
			gameState = GameState.GAME_OVER;
		} else {
			resetValues();
			gameState = GameState.SHOWING_OVERLAY;
			nextPlayer();
		}
	}

	@Override
	public void clickOnGiveUpButton(){
		gameState = GameState.GAME_OVER;
	}

	@Override
	public void pressedOnSpace(){
		gameState = GameState.PLAYING;
	}


	@Override
	public String getDisplayMessage(){
		return displayMessage;
	}

	@Override
	public int getLastScoreAdded() {
		return lastPointsAdded;
	}

	protected void emptyTileBagForTest() {
		while (true) {
			int before = tileBag.remainingTiles();
	
			for (WordfeudPlayer player : players) {
				Grid<Tile> rack = player.getRack();
				for (int col = 0; col < rack.cols(); col++) {
					rack.set(new CellPosition(0, col), null);
				}
				player.refillRack();
			}
	
			int after = tileBag.remainingTiles();
			if (after == before) {
				break;
			}
		}
	}

	@Override
	public Grid<Bonus> getBonusGrid(){
		return bonusGrid;
	}
}

