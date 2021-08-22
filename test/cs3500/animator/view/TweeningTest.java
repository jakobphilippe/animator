package cs3500.animator.view;

import cs3500.animator.model.motion.BasicMotion;
import cs3500.animator.model.motion.IMotion;
import cs3500.animator.model.shape.IShape;
import cs3500.animator.model.shape.Rectangle;
import cs3500.animator.model.shape.Position;
import cs3500.animator.model.shape.Color;
import cs3500.animator.model.shape.Dimension;
import cs3500.animator.model.shape.ShapeType;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

/**
 * Tests for the tweening class and all of its methods.
 */
public class TweeningTest {
  IMotion m;
  IShape rect;

  @Before
  public void setup() {
    rect = new Rectangle("r");
    m = new BasicMotion(0, 9, rect, new Position(0, 0),
      new Position(10, 10),
      new Dimension(),
      new Dimension(10, 10),
      new Color(),
      new Color(10, 10, 10));
  }

  @Test
  public void testBeforeTween() {
    IShape shapeAfterTween = new Rectangle(new Position(0, 0), new Dimension(1, 1),
        new Color(0, 0, 0), "r", ShapeType.RECTANGLE);

    assertEquals(shapeAfterTween, Tweening.tween(m, 0.0f));
  }

  @Test
  public void testDuringTween() {
    IShape shapeAfterTween = new Rectangle(new Position(5.6, 5.6), new Dimension(6, 6),
        new Color(5.6, 5.6, 5.6), "r", ShapeType.RECTANGLE);

    assertEquals(shapeAfterTween.toString(), Tweening.tween(m, 5.0f).toString());
  }

  @Test
  public void testAfterTween() {
    IShape shapeAfterTween = new Rectangle(new Position(10, 10), new Dimension(10, 10),
        new Color(10, 10, 10), "r", ShapeType.RECTANGLE);

    assertEquals(shapeAfterTween.toString(), Tweening.tween(m, 9f).toString());
  }
}