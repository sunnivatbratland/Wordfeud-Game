package no.uib.inf101.grid;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Objects;

import org.junit.jupiter.api.Test;

public class GridCellTest {

    @Test
    public void sanityTest() {
        GridCell<Integer> integerCell = new GridCell<Integer>(new CellPosition(5, 2), 40);
        assertEquals(40, integerCell.elem(), "element is null or not equal");
        CellPosition expectedPosition = new CellPosition(5, 2);
        assertEquals(expectedPosition, integerCell.pos(), "position is null or not equal");
    }

    	@Test
	void gridCellEqualityAndHashCodeTest() {
		char item1 = 'x';
		CellPosition pos1 = new CellPosition(4, 2);
		GridCell<Character> gridCell1 = new GridCell<>(pos1, item1);

		char item2 = 'x';
		CellPosition pos2 = new CellPosition(4, 2);
		GridCell<Character> gridCell2 = new GridCell<>(pos2, item2);

		assertTrue(gridCell2.equals(gridCell1));
		assertTrue(gridCell1.equals(gridCell2));
		assertTrue(Objects.equals(gridCell1, gridCell2));
		assertTrue(gridCell1.hashCode() == gridCell2.hashCode());
	}

	@Test
	void gridCellInequalityTest() {
		char item1 = 'x';
		CellPosition pos1 = new CellPosition(4, 2);
		GridCell<Character> gridCell1 = new GridCell<>(pos1, item1);

		char item2 = 'y';
		CellPosition pos2 = new CellPosition(2, 4);

		GridCell<Character> gridCell2 = new GridCell<>(pos2, item1);
		GridCell<Character> gridCell3 = new GridCell<>(pos1, item2);

		assertFalse(gridCell2.equals(gridCell1));
		assertFalse(gridCell1.equals(gridCell2));
		assertFalse(gridCell1.equals(gridCell3));
		assertFalse(gridCell2.equals(gridCell3));
		assertFalse(Objects.equals(gridCell1, gridCell2));
		assertFalse(Objects.equals(gridCell1, gridCell3));
		assertFalse(Objects.equals(gridCell2, gridCell3));
	}
}

