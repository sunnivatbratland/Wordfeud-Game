package no.uib.inf101.grid;

/**
 * A CellGrid contains a CellPosition and an element.
 *
 * @param cellPosition  the position of the cell
 * @param elem        the element of the cell
 */
public record GridCell<T>(CellPosition pos, T elem) { }
