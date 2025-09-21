package no.uib.inf101.wordfeud.view;

import java.awt.Color;

import no.uib.inf101.wordfeud.model.Bonus;

public class WordfeudColorTheme {

    /**
     * Returns the background color used in the game.
     *
     * @return the background color
     */
    public Color getBackroundColor(){
        return new Color(54, 60, 69);
    }

    /**
     * Returns the margin color used around the game area.
     *
     * @return the margin color
     */
    public Color getMarginColor(){
        return new Color(26, 25, 29);
    }

    /**
     * Returns the default color for empty or regular cells.
     *
     * @return the default cell color
     */
    public Color getDefaultCellColor(){
        return new Color(45, 48, 53);
    }

    /**
     * Returns the text color used for bonus tile labels.
     *
     * @return the text color for bonus tiles
     */

    public Color getTextColorBonus(){
        return new Color(240, 239, 241);
    }

    /**
     * Returns the default text color for regular tiles.
     *
     * @return the standard text color
     */
    public Color getTextColor(){
        return new Color(0, 0, 0);
    }

    /**
     * Returns the color associated with a specific bonus type.
     *
     * @param bonus the bonus type (e.g., DL, TL, DW)
     * @return the color corresponding to the bonus
     */
    public Color getCellColor(Bonus bonus) {
        switch (bonus) {
            case DL: return new Color(121, 160, 112);
            case TL: return new Color(73, 95, 165);
            case DW: return new Color(192, 119, 34);
            case TW: return new Color(130, 60, 64);
            case CENTER: return new Color(108, 85, 112);
            case NONE: default: return new Color(45, 48, 53);
        }
    }
}