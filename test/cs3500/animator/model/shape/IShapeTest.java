package cs3500.animator.model.shape;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/** Test class for classes that implement IShape. */
public class IShapeTest {
  private IShape rect;
  private IShape ellipse;

  @Before
  public void setUp() {
    rect = new Rectangle("r1");
    ellipse = new Ellipse("e1");
  }

  @Test
  public void moveRect() {
    rect.move(10, 10);
    assertEquals(new Position(10, 10), rect.getPosition());
  }

  @Test
  public void moveEllipse() {
    ellipse.move(10, 10);
    assertEquals(new Position(10, 10), ellipse.getPosition());
  }

  @Test
  public void changeColorRect() {
    rect.changeColor(10, 10, 10);
    assertEquals(new Color(10, 10, 10), rect.getColor());
  }

  @Test
  public void changeColorEllipse() {
    ellipse.changeColor(10, 10, 10);
    assertEquals(new Color(10, 10, 10), ellipse.getColor());
  }

  @Test
  public void scaleRect() {
    rect.scale(10, 10);
    assertEquals(new Dimension(10, 10), rect.getDimension());
  }

  @Test
  public void scaleEllipse() {
    ellipse.scale(10, 10);
    assertEquals(new Dimension(10, 10), ellipse.getDimension());
  }

  @Test
  public void getPositionRect() {
    assertEquals(new Position(0, 0), rect.getPosition());
  }

  @Test
  public void getPositionEllipse() {
    assertEquals(new Position(0, 0), ellipse.getPosition());
  }

  @Test
  public void getNameRect() {
    assertEquals("r1", rect.getName());
  }

  @Test
  public void getNameEllipse() {
    assertEquals("e1", ellipse.getName());
  }

  @Test
  public void getDimensionRect() {
    assertEquals(new Dimension(1, 1), rect.getDimension());
  }

  @Test
  public void getDimensionEllipse() {
    assertEquals(new Dimension(1, 1), ellipse.getDimension());
  }

  @Test
  public void getColorRect() {
    assertEquals(new Color(0, 0, 0), rect.getColor());
  }

  @Test
  public void getColorEllipse() {
    assertEquals(new Color(0, 0, 0), ellipse.getColor());
  }

  @Test
  public void copy() {
    IShape newShape = rect.copy();
    assertEquals(newShape, rect);
  }

  @Test
  public void getTypeRect() {
    assertEquals(ShapeType.RECTANGLE, rect.getType());
  }

  @Test
  public void getTypeEllipse() {
    assertEquals(ShapeType.ELLIPSE, ellipse.getType());
  }

  @Test
  public void getSvgTypeRect() {
    assertEquals("rect", rect.getSvgType());
  }

  @Test
  public void getSvgTypeEllipse() {
    assertEquals("ellipse", ellipse.getSvgType());
  }

  @Test
  public void getSvgXRect() {
    assertEquals("x", rect.getSvgX());
  }

  @Test
  public void getSvgXEllipse() {
    assertEquals("cx", ellipse.getSvgX());
  }

  @Test
  public void getSvgYRect() {
    assertEquals("y", rect.getSvgY());
  }

  @Test
  public void getSvgYEllipse() {
    assertEquals("cy", ellipse.getSvgY());
  }

  @Test
  public void getSvgWRect() {
    assertEquals("width", rect.getSvgW());
  }

  @Test
  public void getSvgWEllipse() {
    assertEquals("rx", ellipse.getSvgW());
  }

  @Test
  public void getSvgHRect() {
    assertEquals("height", rect.getSvgH());
  }

  @Test
  public void getSvgHEllipse() {
    assertEquals("ry", ellipse.getSvgH());
  }
}
