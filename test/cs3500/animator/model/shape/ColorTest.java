package cs3500.animator.model.shape;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/** Test class for Color. */
public class ColorTest {
  private Color clr;

  @Before
  public void setup() {
    clr = new Color();
  }

  @Test
  public void changeColor() {
    clr.changeColor(100, 100, 100);
    assertEquals(100, clr.getR(), 0.01);
    assertEquals(100, clr.getG(), 0.01);
    assertEquals(100, clr.getB(), 0.01);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testColorConstructorOutsideRangePos() {
    Color color = new Color(300, 255, 256);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testColorConstructorOutsideRangeNeg() {
    Color color = new Color(-1, 255, 255);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testChangeColorOutsideRangePos() {
    clr.changeColor(300, 255, 256);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testChangeColorOutsideRangeNeg() {
    clr.changeColor(-1, 255, 256);
  }

  @Test
  public void getR() {
    assertEquals(0.0, clr.getR(), 0.01);
  }

  @Test
  public void getG() {
    assertEquals(0.0, clr.getG(), 0.01);
  }

  @Test
  public void getB() {
    assertEquals(0.0, clr.getB(), 0.01);
  }

  @Test
  public void testEquals() {
    clr.changeColor(255, 255, 255);
    Color clr2 = new Color(255, 255, 255);
    assertEquals(clr, clr2);
  }

  @Test
  public void testHashCode() {
    clr.changeColor(255, 255, 255);
    Color clr2 = new Color(255, 255, 255);
    assertEquals(clr.hashCode(), clr2.hashCode());
  }

  @Test
  public void testToString() {
    assertEquals("0.0 0.0 0.0", clr.toString());
  }
}
