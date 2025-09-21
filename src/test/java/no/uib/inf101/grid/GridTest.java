package no.uib.inf101.grid;

import org.junit.jupiter.api.Test;


import java.awt.Color;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// This test class is modified from the ColorGrid test class in INF101 spring 2023 lab 4.
public class GridTest {

    @Test
    public void sanityTest() {
      Grid<Color> grid = new Grid<Color>(3, 4);
  
      // Check that number of rows and cols match up
      assertEquals(3, grid.rows());
      assertEquals(4, grid.cols());
  
      // Check that default value is null
      assertEquals(null, grid.get(new CellPosition(1, 2)));
  
      // Check that we can set a value and retrieve it again
      grid.set(new CellPosition(1, 2), Color.RED);
      assertEquals(Color.RED, grid.get(new CellPosition(1, 2)));
      assertEquals(null, grid.get(new CellPosition(2, 1)));
  
      // Check that we can set a new value and retrieve it again
      grid.set(new CellPosition(1, 2), Color.GREEN);
      assertEquals(Color.GREEN, grid.get(new CellPosition(1, 2)));
    }
  
    @Test
    public void testDimension() {
      GridDimension gd = new Grid<Color>(10, 20);
      assertEquals(10, gd.rows());
      assertEquals(20, gd.cols());
  
      gd = new Grid<Color>(1, 1);
      assertEquals(1, gd.rows());
      assertEquals(1, gd.cols());
    }
  
    @Test
    public void testGetDefaultValue() {
      IGrid<Color> grid = new Grid<Color>(10, 20);
      assertNull(grid.get(new CellPosition(0, 0)));
      assertNull(grid.get(new CellPosition(2, 3)));
    }
  
    @Test
    public void testSetGetInCorners() {
      IGrid<Color> grid = new Grid<Color>(10, 20);
      // Set color in corners
      grid.set(new CellPosition(0, 0), Color.RED);
      grid.set(new CellPosition(0, 19), Color.GREEN);
      grid.set(new CellPosition(9, 0), Color.BLUE);
      grid.set(new CellPosition(9, 19), Color.YELLOW);
  
      // Get color in corners
      assertEquals(Color.RED, grid.get(new CellPosition(0, 0)));
      assertEquals(Color.GREEN, grid.get(new CellPosition(0, 19)));
      assertEquals(Color.BLUE, grid.get(new CellPosition(9, 0)));
      assertEquals(Color.YELLOW, grid.get(new CellPosition(9, 19)));
    }
  
    @Test
    public void testGetCells() {
      IGrid<Color> grid = new Grid<Color>(2, 2);
  
      grid.set(new CellPosition(0, 0), Color.RED);
      grid.set(new CellPosition(0, 1), Color.GREEN);
      grid.set(new CellPosition(1, 0), Color.BLUE);
      grid.set(new CellPosition(1, 1), Color.BLACK);
  
      List<GridCell<Color>> expected = Arrays.asList(
          new GridCell<Color>(new CellPosition(0, 0), Color.RED),
          new GridCell<Color>(new CellPosition(0, 1), Color.GREEN),
          new GridCell<Color>(new CellPosition(1, 0), Color.BLUE),
          new GridCell<Color>(new CellPosition(1, 1), Color.BLACK)
      );
      List<GridCell<Color>> actual = grid.getCells();
  
      assertEquals(expected.size(), actual.size());
      for (GridCell<Color> cp : actual) {
        assertTrue(expected.contains(cp));
      }
      for (GridCell<Color> cp : expected) {
        assertTrue(actual.contains(cp));
      }
    }
  
    @Test
    public void testGetCellsWithNull() {
      IGrid<Color> grid = new Grid<Color>(3, 1);
  
      grid.set(new CellPosition(2, 0), Color.GREEN);
  
      List<GridCell<Color>> expected = Arrays.asList(
          new GridCell<Color>(new CellPosition(0, 0), null),
          new GridCell<Color>(new CellPosition(1, 0), null),
          new GridCell<Color>(new CellPosition(2, 0), Color.GREEN)
      );
      List<GridCell<Color>> actual = grid.getCells();
  
      assertEquals(expected.size(), actual.size());
      for (GridCell<Color> cp : actual) {
        assertTrue(expected.contains(cp));
      }
      for (GridCell<Color> cp : expected) {
        assertTrue(actual.contains(cp));
      }
    }
  
    @Test
    public void testIndexOutOfBoundsException() {
      IGrid<Color> grid = new Grid<Color>(10, 20);
  
      // Test out of bounds for get
      assertThrows(IndexOutOfBoundsException.class, () -> grid.get(new CellPosition(-1, 0)));
      assertThrows(IndexOutOfBoundsException.class, () -> grid.get(new CellPosition(0, -1)));
      assertThrows(IndexOutOfBoundsException.class, () -> grid.get(new CellPosition(10, 0)));
      assertThrows(IndexOutOfBoundsException.class, () -> grid.get(new CellPosition(0, 20)));
  
      // Test out of bounds for set
      assertThrows(IndexOutOfBoundsException.class, () -> grid.set(new CellPosition(-1, 0), Color.RED));
      assertThrows(IndexOutOfBoundsException.class, () -> grid.set(new CellPosition(0, -1), Color.RED));
      assertThrows(IndexOutOfBoundsException.class, () -> grid.set(new CellPosition(10, 0), Color.RED));
      assertThrows(IndexOutOfBoundsException.class, () -> grid.set(new CellPosition(0, 20), Color.RED));
    }
  

}





// package no.uib.inf101.grid;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertFalse;
// import static org.junit.jupiter.api.Assertions.assertTrue;
// import static org.junit.jupiter.api.Assertions.fail;

// import java.util.ArrayList;
// import java.util.List;

// import org.junit.jupiter.api.Test;

// /**
//  * Testing the class Grid
//  */
// public class GridTest {

// 	@Test
// 	void gridTestGetRowsAndCols() {
// 		IGrid grid = new Grid(3, 2);
// 		assertEquals(3, grid.rows());
// 		assertEquals(2, grid.cols());
// 	}

// 	@Test
// 	void gridSanityTest() {
// 		char defaultValue = 'x';
// 		IGrid grid = new Grid(3, 2, defaultValue);

// 		assertEquals(3, grid.rows());
// 		assertEquals(2, grid.cols());

// 		assertEquals('x', grid.get(new CellPosition(0, 0)));
// 		assertEquals('x', grid.get(new CellPosition(2, 1)));

// 		grid.set(new CellPosition(1, 1), 'y');

// 		assertEquals('y', grid.get(new CellPosition(1, 1)));
// 		assertEquals('x', grid.get(new CellPosition(0, 1)));
// 		assertEquals('x', grid.get(new CellPosition(1, 0)));
// 		assertEquals('x', grid.get(new CellPosition(2, 1)));
// 	}

// 	@Test
// 	void gridCanHoldNull() {
// 		char defaultValue = 'x';
// 		IGrid grid = new Grid(3, 2, defaultValue);

// 		assertEquals('x', grid.get(new CellPosition(0, 0)));
// 		assertEquals('x', grid.get(new CellPosition(2, 1)));

// 		grid.set(new CellPosition(1, 1), null);

// 		assertEquals(null, grid.get(new CellPosition(1, 1)));
// 		assertEquals('x', grid.get(new CellPosition(0, 1)));
// 		assertEquals('x', grid.get(new CellPosition(1, 0)));
// 		assertEquals('x', grid.get(new CellPosition(2, 1)));
// 	}

// 	@Test
// 	void gridNullsInDefaultConstructor() {
// 		IGrid grid = new Grid(3, 2);

// 		assertEquals(null, grid.get(new CellPosition(0, 0)));
// 		assertEquals(null, grid.get(new CellPosition(2, 1)));

// 		grid.set(new CellPosition(1, 1), 'y');

// 		assertEquals('y', grid.get(new CellPosition(1, 1)));
// 		assertEquals(null, grid.get(new CellPosition(0, 1)));
// 		assertEquals(null, grid.get(new CellPosition(1, 0)));
// 		assertEquals(null, grid.get(new CellPosition(2, 1)));
// 	}

// 	@Test
// 	void coordinateIsOnGridTest() {
// 		IGrid grid = new Grid(3, 2, 'z');

// 		assertTrue(grid.positionIsOnGrid(new CellPosition(2, 1)));
// 		assertFalse(grid.positionIsOnGrid(new CellPosition(3, 1)));
// 		assertFalse(grid.positionIsOnGrid(new CellPosition(2, 2)));

// 		assertTrue(grid.positionIsOnGrid(new CellPosition(0, 0)));
// 		assertFalse(grid.positionIsOnGrid(new CellPosition(-1, 0)));
// 		assertFalse(grid.positionIsOnGrid(new CellPosition(0, -1)));
// 	}

// 	@Test
// 	void throwsExceptionWhenGetCoordinateOffGrid() {
// 		IGrid grid = new Grid(3, 2, 'x');

// 		try {
// 			@SuppressWarnings("unused")
// 			char x = grid.get(new CellPosition(3, 1));
// 			fail();
// 		} catch (IndexOutOfBoundsException e) {
// 			// Test passed
// 		}
// 	}

// 	@Test
// 	void throwsExceptionWhenSetCoordinateOffGrid() {
// 		IGrid grid = new Grid(3, 2, 'x');

// 		try {
// 			grid.set(new CellPosition(3, 1), 'y');
// 			fail();
// 		} catch (IndexOutOfBoundsException e) {
// 			// Test passed
// 		}
// 	}

// 	@Test
// 	void testIterator() {
// 		IGrid grid = new Grid(3, 2, 'x');
// 		grid.set(new CellPosition(0, 0), 'a');
// 		grid.set(new CellPosition(1, 1), 'b');
// 		grid.set(new CellPosition(2, 1), 'c');

// 		List<GridCell> items = new ArrayList<>();
// 		for (GridCell coordinateItem : grid) {
// 			items.add(coordinateItem);
// 		}

// 		assertEquals(3 * 2, items.size());
// 		assertTrue(items.contains(new GridCell(new CellPosition(0, 0), 'a')));
// 		assertTrue(items.contains(new GridCell(new CellPosition(1, 1), 'b')));
// 		assertTrue(items.contains(new GridCell(new CellPosition(2, 1), 'c')));
// 		assertTrue(items.contains(new GridCell(new CellPosition(0, 1), 'x')));
// 	}
	
// }
