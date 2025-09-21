package no.uib.inf101.wordfeud.controller;

import java.util.List;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.SwingUtilities;

import no.uib.inf101.grid.*;
import no.uib.inf101.wordfeud.Main;
import no.uib.inf101.wordfeud.model.GameState;
import no.uib.inf101.wordfeud.model.Tile.Tile;
import no.uib.inf101.wordfeud.util.ReadFile;
import no.uib.inf101.wordfeud.view.WordfeudView;

public class WordfeudController extends MouseAdapter implements KeyListener {

    private final ControllableWordfeudModel model;
    private final WordfeudView view;

    private CellPosition draggedFromBoard = null;
    private CellPosition draggedFromRack = null;


    public WordfeudController(ControllableWordfeudModel model, WordfeudView view) {
        this.model = model;
        this.view = view;
        view.addMouseListener(this);
        view.addMouseMotionListener(this);
        view.addKeyListener(this);
        view.setFocusable(true);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (model.getState() == GameState.GAME_OVER && e.getKeyCode() == KeyEvent.VK_SPACE){
            SwingUtilities.getWindowAncestor(view).dispose();

            Main.main(new String[0]);
            return;
        }
        if (model.getState() == GameState.SHOWING_OVERLAY && e.getKeyCode() == KeyEvent.VK_SPACE) {
            model.pressedOnSpace();
            view.repaint();
            return;
        } 

        if (e.getKeyCode() != KeyEvent.VK_ENTER )
            return;
        else if (model.getState() == GameState.PLAYING){
            List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");
            model.isMoveLegal(dictionary);
            view.repaint();
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}

    @Override
    public void mousePressed(MouseEvent e) {
        int x = e.getX(), y = e.getY();
        if (model.getState() == GameState.GAME_OVER){
            return;
        }

        if (model.getState() != GameState.SHOWING_OVERLAY){

        if (view.isClickInTileRack(x, y)) {
            int colIndex = view.getTileIndexInTileRackAt(x, y);
            if (colIndex != -1 && model.getTileLetterAtRackPosition(colIndex) != null) {
                draggedFromRack = new CellPosition(0, colIndex);
                view.setFloatingDraggedTile(model.getTileLetterAtRackPosition(colIndex));
                draggedFromBoard = null;
            }
        } else if (view.isClickOnWordfeudBoard(x, y)) {
            CellPosition pos = view.getWordfeudBoardCellAt(x, y);
            String tile = model.getTileLetterAtBoardPosition(pos);
            if (tile != null && !model.isPermanentTileAt(pos)) {
                draggedFromRack = null;
                draggedFromBoard = pos;
                view.setFloatingDraggedTile(tile);
            } else if (model.isPermanentTileAt(pos)) {
                System.out.println("You can't move permanent tiles.");
            }
        } else if (view.isClickOnPlayButton(x, y)){
            handlePlayClick();
            return;
        } else if (view.isClickOnClearButton(x, y)){
            model.recallTilesToRack();
            return;
        } else if (view.isClickOnPassButton(x,y)){
            model.incrementConsecutivePasses();
        } else if (view.isClickOnGiveUpButton(x,y)){
                model.clickOnGiveUpButton();
        }
    }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        int x = e.getX(), y = e.getY();

        if (draggedFromBoard != null) {
            handleBoardDragDrop(x, y);
        } 
        else if (draggedFromRack != null) {
            CellPosition boardPos = view.getWordfeudBoardCellAt(x, y);
            if (boardPos != null && !model.isPermanentTileAt(boardPos)) {
                Tile boardTile = model.getWordfeudBoard().get(boardPos);
                if (boardTile == null) {
                    CellPosition rackPos = draggedFromRack;
                    model.moveTile(model.getTileBoard(), rackPos, model.getWordfeudBoard(), boardPos);
                }
            }
        }

        draggedFromRack = null;
        draggedFromBoard = null;
        view.clearDrag();
        view.repaint();
    }

    private void handlePlayClick() {
        List<String> dictionary = ReadFile.readLines("src/main/resources/words_alpha.txt");

        model.isMoveLegal(dictionary);
        view.repaint();
    }

    private void handleBoardDragDrop(int x, int y) {
        if (model.isPermanentTileAt(draggedFromBoard)) {
            System.out.println("You can't move permanent tiles.");
            return;
        }
    
        Tile tile = model.getWordfeudBoard().get(draggedFromBoard);
        if (tile == null) return;

        if (view.isClickInTileRack(x, y)) {
            int colIndex = view.getTileIndexInTileRackAt(x, y);
            if (colIndex != -1) {
                CellPosition toRackPos = new CellPosition(0, colIndex);
                if (model.getTileBoard().get(toRackPos) == null) {
                    model.moveTile(model.getWordfeudBoard(), draggedFromBoard, model.getTileBoard(), toRackPos);
                } else {
                    System.out.println("Target rack slot is occupied.");
                }
            }
        }
    
        else if (view.isClickOnWordfeudBoard(x, y)) {
            CellPosition newPos = view.getWordfeudBoardCellAt(x, y);
            if (newPos != null && !newPos.equals(draggedFromBoard) &&
                !model.isPermanentTileAt(newPos)) {
        
                Tile existing = model.getWordfeudBoard().get(newPos);
                if (existing == null) {
                    model.moveTile(model.getWordfeudBoard(), draggedFromBoard, model.getWordfeudBoard(), newPos);
                }
            }
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (draggedFromRack != null || draggedFromBoard != null) {
            view.setDragPosition(e.getX(), e.getY());
            view.repaint();
        }
    }
}


