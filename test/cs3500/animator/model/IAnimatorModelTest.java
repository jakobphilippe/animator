package cs3500.animator.model;

import cs3500.animator.model.motion.BasicMotion;
import cs3500.animator.model.motion.IMotion;

import org.junit.Before;
import org.junit.Test;
import cs3500.animator.model.shape.IShape;
import cs3500.animator.model.shape.Rectangle;
import cs3500.animator.model.shape.Ellipse;
import cs3500.animator.model.shape.Dimension;
import cs3500.animator.model.shape.Color;
import cs3500.animator.model.shape.Position;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

/** Test class for classes that implement IAnimatorModel. */
public class IAnimatorModelTest {
  private IAnimatorModel model;
  private BasicAnimatorModel.Builder builder;

  @Before
  public void setUp() {
    builder = new BasicAnimatorModel.Builder();
    builder.setBounds(0, 0, 500, 550);
    builder.declareShape("c", "ellipse");
    builder.declareShape("r", "rectangle");
    builder.addMotion("r", 0, 0, 0, 1, 1, 0, 0, 0, 9, 10, 10, 10, 10, 10, 10, 10);
    builder.addMotion("c", 0, 0, 0, 1, 1, 0, 0, 0, 9, 10, 10, 10, 10, 10, 10, 10);

    model = builder.build();
  }

  @Test (expected = IllegalArgumentException.class)
  public void addSameShapeNameError() {
    builder.declareShape("c", "ellipse");
  }

  @Test
  public void getShapes() {
    IShape rect = new Rectangle("r");
    IShape ellipse = new Ellipse("c");

    List<IShape> shapes = new ArrayList<>();
    shapes.add(ellipse);
    shapes.add(rect);
    assertEquals(shapes, model.getShapes());
  }

  @Test
  public void getMotions() {
    IShape rect = new Rectangle("r");
    IShape ellipse = new Ellipse("c");

    IMotion m1 =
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

    IMotion m2 =
        new BasicMotion(
            0,
            9,
            ellipse,
            new Position(0, 0),
            new Position(10, 10),
            new Dimension(),
            new Dimension(10, 10),
            new Color(),
            new Color(10, 10, 10));

    List<IMotion> motions = new ArrayList<>();
    motions.add(m1);
    motions.add(m2);

    assertEquals(motions.toString(), model.getMotions().toString());
  }

  @Test
  public void getLastTick() {
    assertEquals(model.getLastTick(), 9);
  }

  @Test
  public void getX() {
    assertEquals(model.getX(), 0);
  }

  @Test
  public void getY() {
    assertEquals(model.getY(), 0);
  }

  @Test
  public void getWidth() {
    assertEquals(model.getWidth(), 500);
  }

  @Test
  public void getHeight() {
    assertEquals(model.getHeight(), 550);
  }
}
