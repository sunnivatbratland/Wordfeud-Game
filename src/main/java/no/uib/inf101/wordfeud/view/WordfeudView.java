package no.uib.inf101.wordfeud.view;

import java.awt.*;
import java.awt.geom.*;
import java.util.List;
import javax.swing.JPanel;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.IGrid;
import no.uib.inf101.wordfeud.model.Bonus;
import no.uib.inf101.wordfeud.model.GameState;
import no.uib.inf101.wordfeud.model.Tile.Tile;
import no.uib.inf101.wordfeud.util.ReadFile;

public class WordfeudView extends JPanel {
    private static final double OUTERMARGIN = 20;
    private static final double INNERMARGIN = 3;
    private static final Font TILE_FONT = new Font("Arial", Font.BOLD, 20);
    private static final Font BUTTON_FONT = new Font("Arial", Font.BOLD, 14);
    private static final Font OVERLAY_FONT = new Font("Arial", Font.BOLD, 36);
    private static final Color TILE_COLOR = new Color(240, 239, 241);

    private final ViewableWordfeudModel model;
    private final List<String> dictionary;
    private final WordfeudColorTheme colorTheme;

    private Rectangle2D boardBox, tileBox, buttonsBox;
    private CellPositionToPixelConverter boardConverter, tileConverter, buttonsConverter;
    private int selectedTileboardColIndex = -1;
    private int dragX = -1, dragY = -1;
    private String floatingDraggedTileLetter = null;

    public WordfeudView(ViewableWordfeudModel model) {
        this.model = model;
        this.dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");
        this.colorTheme = new WordfeudColorTheme();
        setFocusable(true);
        setBackground(colorTheme.getBackroundColor());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        setupLayoutAndConverters();
        drawBackgroundBoxes(g2);
        drawWordfeudBoard(g2, model.getBonusGrid(), model.getWordfeudBoard(),boardConverter);
        drawDisplayMessage(g2);
        drawTileBoard(g2, model.getTileBoard(), tileConverter);
        drawButtonsBoard(g2, model.getButtonsBoard(), buttonsConverter);
        drawOverlay(g2);
    }

    private void setupLayoutAndConverters() {
        int spacing = (int) (getHeight() * 0.01);
        int totalHeight = getHeight() - (int) (OUTERMARGIN * 2) - spacing * 2;
        int boardHeight = (int) (totalHeight * 0.80);
        int tileHeight = totalHeight / 15;
        int buttonsHeight = totalHeight / 14;

        boardBox = new Rectangle2D.Double(OUTERMARGIN, OUTERMARGIN, getWidth() - OUTERMARGIN * 2, boardHeight);
        tileBox = new Rectangle2D.Double(OUTERMARGIN, boardBox.getMaxY() + spacing * 8, getWidth() - OUTERMARGIN * 2, tileHeight);
        buttonsBox = new Rectangle2D.Double(OUTERMARGIN, tileBox.getMaxY() + spacing, getWidth() - OUTERMARGIN * 2, buttonsHeight);

        boardConverter = new CellPositionToPixelConverter(boardBox, model.getWordfeudBoard(), INNERMARGIN);
        tileConverter = new CellPositionToPixelConverter(tileBox, model.getCurrentPlayer().getRack(), INNERMARGIN);
        buttonsConverter = new CellPositionToPixelConverter(buttonsBox, model.getButtonsBoard(), 0);
    }

    private void drawBackgroundBoxes(Graphics2D g2) {
        g2.setColor(colorTheme.getMarginColor());
        g2.fill(boardBox);
        g2.fill(tileBox);
        g2.fill(buttonsBox);
    }

    private void drawDisplayMessage(Graphics2D g2) {
        if (model.getDisplayMessage() != null) {
            g2.setFont(new Font("Arial", Font.BOLD, 18));
            g2.setColor(Color.WHITE);
            double msgY = boardBox.getMaxY() + getHeight() * 0.01 * 2;
            Inf101Graphics.drawCenteredString(g2, model.getDisplayMessage(), new Rectangle2D.Double(OUTERMARGIN, msgY, getWidth() - OUTERMARGIN * 2, 30));
        }
    }

    private void drawOverlay(Graphics2D g2) {
        if (model.getState() == GameState.SHOWING_OVERLAY) {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setColor(Color.WHITE);
            g2.setFont(OVERLAY_FONT);
            String pointsText = "Points added to " + model.getOtherPlayer().getName() + ": " + model.getLastScoreAdded();
            String text = "Pass to " + model.getCurrentPlayer().getName();
            String subtext = "Press SPACE to continue";
            Inf101Graphics.drawCenteredString(g2, pointsText, new Rectangle2D.Double(0, getHeight() * 0.3, getWidth(), 50));
            Inf101Graphics.drawCenteredString(g2, text, new Rectangle2D.Double(0, getHeight() * 0.4, getWidth(), 50));
            g2.setFont(new Font("Arial", Font.PLAIN, 24));
            Inf101Graphics.drawCenteredString(g2, subtext, new Rectangle2D.Double(0, getHeight() * 0.5, getWidth(), 50));
        } else if (model.getState() == GameState.GAME_OVER) {
            g2.setColor(new Color(0, 0, 0, 128));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setColor(Color.PINK);
            g2.setFont(OVERLAY_FONT);
            String gameOverText = "GAME OVER";
            int score1 = model.getCurrentPlayer().getScore();
            int score2 = model.getOtherPlayer().getScore();
            String winnerText;
            if (score1 > score2) {
                winnerText = "The winner is " + model.getCurrentPlayer().getName() + " with " + score1 + " points";
            } else if (score2 > score1) {
                winnerText = "The winner is " + model.getOtherPlayer().getName() + " with " + score2 + " points";
            } else {
                winnerText = "It's a tie! " + model.getCurrentPlayer().getName() + ": " + score1 +
                            " and " + model.getOtherPlayer().getName() + ": " + score2;
            }
            Inf101Graphics.drawCenteredString(g2, gameOverText, new Rectangle2D.Double(0, getHeight() * 0.4, getWidth(), 50));
            Inf101Graphics.drawCenteredString(g2, winnerText, new Rectangle2D.Double(0, getHeight() * 0.5, getWidth(), 50));
            Inf101Graphics.drawCenteredString(g2, "Press SPACE to play again", new Rectangle2D.Double(0, getHeight() * 0.6, getWidth(), 50));
        }
    }


    private void drawWordfeudBoard(Graphics2D g2, IGrid<Bonus> bonusGrid, IGrid<Tile> tileGrid, CellPositionToPixelConverter converter) {
        for (GridCell<Bonus> cell : bonusGrid.getCells()) {
            CellPosition pos = cell.pos();
            Rectangle2D box = converter.getBoundsForCell(pos);
            RoundRectangle2D roundedBox = new RoundRectangle2D.Double(
                    box.getX(), box.getY(),
                    box.getWidth(), box.getHeight(),
                    8, 8
            );
    
            Bonus bonus = cell.elem();
            Tile tile = tileGrid.get(pos);
            Color bgColor;
            if (tile != null) {
                bgColor = Color.WHITE;
            } else {
                bgColor = colorTheme.getCellColor(bonus);
            }
            g2.setColor(bgColor);
            g2.fill(roundedBox);

            if (model.isPermanentTileAt(pos)) {
                g2.setColor(Color.DARK_GRAY);
                g2.setStroke(new BasicStroke(3));
                g2.draw(roundedBox);
            }
    
            if (tile != null) {
                g2.setColor(Color.BLACK);
                g2.setFont(TILE_FONT);
                Inf101Graphics.drawCenteredString(g2, tile.getLetter(), box);
                drawTileScore(g2, box, tile.getLetter());
            } else if (bonus == Bonus.CENTER) {
                double centerX = box.getCenterX();
                double centerY = box.getCenterY();
                double outerRadius = box.getWidth() * 0.35;
                double innerRadius = box.getWidth() * 0.10;
    
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(3));
    
                g2.draw(new java.awt.geom.Ellipse2D.Double(
                        centerX - outerRadius, centerY - outerRadius,
                        outerRadius * 2, outerRadius * 2
                ));
                g2.fill(new java.awt.geom.Ellipse2D.Double(
                        centerX - innerRadius, centerY - innerRadius,
                        innerRadius * 2, innerRadius * 2
                ));
            } else if (bonus != Bonus.NONE) {
                g2.setColor(colorTheme.getTextColorBonus());
                g2.setFont(new Font("Arial", Font.BOLD, 18));
                Inf101Graphics.drawCenteredString(g2, bonus.toString(), box); 
            }
        }
        List<CellPosition> previewTiles = model.getNewlyPlacedTiles();

        if (model.getPreviewScore(dictionary) > 0 && !previewTiles.isEmpty()) {
            CellPosition anchor = previewTiles.get(0);
            for (CellPosition pos : previewTiles) {
                if (pos.row() > anchor.row() || 
                    (pos.row() == anchor.row() && pos.col() > anchor.col())) {
                    anchor = pos;
                }
            }

            Rectangle2D tileBox = boardConverter.getBoundsForCell(anchor);
            int x = (int) tileBox.getMaxX() - 10;
            int y = (int) tileBox.getMaxY() - 10;

            drawPreviewScore(g2, model.getPreviewScore(dictionary), x, y);
        }
    }

    private void drawPreviewScore(Graphics2D g, int score, int x, int y) {
        int circleSize = 28;
        g.setColor(new Color(254, 222, 27));
        g.fillOval(x, y, circleSize, circleSize);
    
        g.setColor(Color.BLACK);
        g.setFont(BUTTON_FONT);
        String text = String.valueOf(score);
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        int textHeight = fm.getAscent();
    
        g.drawString(text, x + (circleSize - textWidth) / 2, y + (circleSize + textHeight) / 2 - 2);
    }
    
    
    

    private void drawTileBoard(Graphics2D g2, IGrid<Tile> tileGrid, CellPositionToPixelConverter converter) {
        for (GridCell<Tile> cell : tileGrid.getCells()) {
            Rectangle2D box = converter.getBoundsForCell(cell.pos());
            RoundRectangle2D roundedBox = new RoundRectangle2D.Double(
                    box.getX(), box.getY(),
                    box.getWidth(), box.getHeight(),
                    8, 8
            );
    
            Tile tile = cell.elem();
            if (tile != null) {
                g2.setColor(TILE_COLOR);
            } else {
                g2.setColor(colorTheme.getDefaultCellColor());
            }
            g2.fill(roundedBox);
    
            if (tile != null) {
                g2.setColor(Color.BLACK);
                g2.setFont(TILE_FONT);
                Inf101Graphics.drawCenteredString(g2, tile.getLetter(), box);
                drawTileScore(g2, box, tile.getLetter());
            }
    
            if (cell.pos().col() == selectedTileboardColIndex) {
                g2.setColor(Color.BLUE);
                g2.setStroke(new BasicStroke(2));
                g2.draw(roundedBox);
            }
        }
    
        if (dragX != -1 && dragY != -1 && floatingDraggedTileLetter != null) {
            g2.setColor(new Color(240, 239, 241));
            int size = 40;
            RoundRectangle2D draggedBox = new RoundRectangle2D.Double(
                    dragX - size / 2.0, dragY - size / 2.0, size, size, 8, 8
            );
    
            g2.fill(draggedBox);
            g2.setColor(Color.BLACK);
            g2.setFont(TILE_FONT);
            Inf101Graphics.drawCenteredString(g2, floatingDraggedTileLetter, draggedBox);
    
            drawTileScore(g2, draggedBox.getBounds2D(), floatingDraggedTileLetter);
        }
    }

    private void drawTileScore(Graphics2D g2, Rectangle2D box, String tileLetter) {
        if (tileLetter == null || !tileLetter.matches("[A-Z]")) return;
        int score = Tile.newTile(tileLetter).getLetterPoints();
        String scoreText = String.valueOf(score);
    
        g2.setFont(new Font("Arial", Font.PLAIN, 10));
        Rectangle2D bounds = g2.getFontMetrics().getStringBounds(scoreText, g2);

        float x = (float) (box.getMaxX() - bounds.getWidth() - 4);
        float y = (float) (box.getY() + bounds.getHeight());

        g2.setColor(Color.BLACK); 
        g2.drawString(scoreText, x, y);
    }
    

    private void drawButtonsBoard(Graphics2D g2, IGrid<String> buttonsGrid, CellPositionToPixelConverter converter){
        for (GridCell<String> cell : buttonsGrid.getCells()) {
            Rectangle2D box = converter.getBoundsForCell(cell.pos());
            String text = cell.elem();
            
            g2.setColor(colorTheme.getBackroundColor());
            g2.fill(box);
    
            if ("Play".equals(text) || "Clear".equals(text) || "Pass".equals(text) || "Give up".equals(text)){
                g2.setStroke(new BasicStroke(4));
                g2.setColor(Color.WHITE);
                g2.draw(box);
            }

            if (text != null) {
                g2.setColor(Color.WHITE);
                g2.setFont(BUTTON_FONT);
                Inf101Graphics.drawCenteredString(g2, text, box);
            }
        }
    }

    /**
     * Returns the index of the tile in the tile rack at the given (x, y) position.
     *
     * @param x the x-coordinate of the click
     * @param y the y-coordinate of the click
     * @return the column index in the tile rack, or -1 if not on a tile
     */
    public int getTileIndexInTileRackAt(int x, int y) {
        for (GridCell<Tile> cell : model.getCurrentPlayer().getRack().getCells()) {
            Rectangle2D box = tileConverter.getBoundsForCell(cell.pos());
            if (box.contains(x, y)) {
                return cell.pos().col();
            }
        }
        return -1;
    }

    /**
     * Returns the board cell at the given (x, y) position on the Wordfeud board.
     *
     * @param x the x-coordinate of the click
     * @param y the y-coordinate of the click
     * @return the cell position, or null if not on the board
     */

    public CellPosition getWordfeudBoardCellAt(int x, int y) {
        for (GridCell<Tile> cell : model.getWordfeudBoard().getCells()) {
            Rectangle2D box = boardConverter.getBoundsForCell(cell.pos());
            if (box.contains(x, y)) {
                return cell.pos();
            }
        }
        return null;
    }
    
    /**
     * Checks if the click is within the bounds of the tile rack.
     *
     * @param x the x-coordinate of the click
     * @param y the y-coordinate of the click
     * @return true if inside tile rack, false otherwise
     */
    public boolean isClickInTileRack(int x, int y) {
        return tileBox != null && tileBox.contains(x, y);
    }
    
    /**
     * Checks if the click is within the bounds of the Wordfeud board.
     *
     * @param x the x-coordinate of the click
     * @param y the y-coordinate of the click
     * @return true if inside the board, false otherwise
     */
    public boolean isClickOnWordfeudBoard(int x, int y) {
        return boardBox != null && boardBox.contains(x, y);
    }

    /**
     * Checks if the click is on the "Play" button.
     *
     * @param x the x-coordinate of the click
     * @param y the y-coordinate of the click
     * @return true if "Play" button is clicked, false otherwise
     */
    public boolean isClickOnPlayButton(int x, int y){
        for (GridCell<String> cell : model.getButtonsBoard().getCells()) {
            if ("Play".equals(cell.elem())) {
                Rectangle2D box = buttonsConverter.getBoundsForCell(cell.pos());
                if (box.contains(x, y)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Checks if the click is on the "Clear" button.
     *
     * @param x the x-coordinate of the click
     * @param y the y-coordinate of the click
     * @return true if "Clear" button is clicked, false otherwise
     */
    public boolean isClickOnClearButton(int x, int y){
        for (GridCell<String> cell : model.getButtonsBoard().getCells()) {
            if ("Clear".equals(cell.elem())) {
                Rectangle2D box = buttonsConverter.getBoundsForCell(cell.pos());
                if (box.contains(x, y)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Checks if the click is on the "Pass" button.
     *
     * @param x the x-coordinate of the click
     * @param y the y-coordinate of the click
     * @return true if "Pass" button is clicked, false otherwise
     */
    public boolean isClickOnPassButton(int x, int y){
        for (GridCell<String> cell : model.getButtonsBoard().getCells()) {
            if ("Pass".equals(cell.elem())) {
                Rectangle2D box = buttonsConverter.getBoundsForCell(cell.pos());
                if (box.contains(x, y)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Checks if the click is on the "Give up" button.
     *
     * @param x the x-coordinate of the click
     * @param y the y-coordinate of the click
     * @return true if "Give up" button is clicked, false otherwise
     */
    public boolean isClickOnGiveUpButton(int x, int y){
        for (GridCell<String> cell : model.getButtonsBoard().getCells()) {
            if ("Give up".equals(cell.elem())) {
                Rectangle2D box = buttonsConverter.getBoundsForCell(cell.pos());
                if (box.contains(x, y)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Sets the letter of the tile currently being dragged.
     *
     * @param tileLetter the letter of the dragged tile
     */
    public void setFloatingDraggedTile(String tileLetter) {
        this.floatingDraggedTileLetter = tileLetter;
    }
    
    /**
     * Sets the current position of the dragged tile.
     *
     * @param x the x-coordinate of the drag
     * @param y the y-coordinate of the drag
     */
    public void setDragPosition(int x, int y) {
        this.dragX = x;
        this.dragY = y;
    }
    
    /**
     * Clears the current drag state.
     */
    public void clearDrag() {
        this.dragX = -1;
        this.dragY = -1;
    }
}

