package cs3500.animator.model.shape;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/** Test class for Position. */
public class PositionTest {
  private Position pos;

  @Before
  public void setup() {
    pos = new Position(0, 0);
  }

  @Test
  public void testMovePos() {
    pos.move(10.0, 10.0);
    assertEquals(10.0, pos.getX(), 0.01);
    assertEquals(10.0, pos.getY(), 0.01);
  }

  @Test
  public void testMoveNeg() {
    pos.move(-10.0, -10.0);
    assertEquals(-10.0, pos.getX(), 0.01);
    assertEquals(-10.0, pos.getY(), 0.01);
  }

  @Test
  public void testGetX() {
    assertEquals(0, pos.getX(), 0.01);
  }

  @Test
  public void testGetY() {
    assertEquals(0, pos.getY(), 0.01);
  }

  @Test
  public void testEquals() {
    pos.move(10, 10);
    Position pos2 = new Position(10, 10);
    assertEquals(pos, pos2);
  }

  @Test
  public void testHashCode() {
    pos.move(10, 10);
    Position pos2 = new Position(10, 10);
    assertEquals(pos.hashCode(), pos2.hashCode());
  }

  @Test
  public void testToString() {
    assertEquals("0.0 0.0", pos.toString());
  }
}