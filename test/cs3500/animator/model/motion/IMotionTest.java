package cs3500.animator.model.motion;

import cs3500.animator.model.shape.IShape;
import cs3500.animator.model.shape.Rectangle;
import cs3500.animator.model.shape.Position;
import cs3500.animator.model.shape.Dimension;
import cs3500.animator.model.shape.Color;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/** Test class for classes that implement IMotion. */
public class IMotionTest {
  private IShape rect;
  private IMotion motion;

  @Before
  public void setup() {
    rect = new Rectangle("r");
    motion =
        new BasicMotion(
            0,
            9,
            rect,
            new Position(0, 0),
            new Position(10, 10),
            new Dimension(),
            new Dimension(10, 10),
            new Color(),
            new Color(10, 10, 10));
  }

  @Test
  public void getStart() {
    assertEquals(0, motion.getStart());
  }

  @Test
  public void getEnd() {
    assertEquals(9, motion.getEnd());
  }

  @Test
  public void getStartPos() {
    assertEquals(new Position(), motion.getStartPos());
  }

  @Test
  public void getEndPos() {
    assertEquals(new Position(10, 10), motion.getEndPos());
  }

  @Test
  public void getStartDim() {
    assertEquals(new Dimension(), motion.getStartDim());
  }

  @Test
  public void getEndDim() {
    assertEquals(new Dimension(10, 10), motion.getEndDim());
  }

  @Test
  public void getStartColor() {
    assertEquals(new Color(0, 0, 0), motion.getStartColor());
  }

  @Test
  public void getEndColor() {
    assertEquals(new Color(10, 10, 10), motion.getEndColor());
  }

  @Test
  public void getShape() {
    assertEquals(rect, motion.getShape());
  }
}
