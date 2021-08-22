package cs3500.animator.model.shape;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/** Test class for Dimension. */
public class DimensionTest {
  private Dimension dim;

  @Before
  public void setup() {
    dim = new Dimension(1, 1);
  }

  @Test
  public void testScale() {
    dim.scale(10.0, 10.0);
    assertEquals(10.0, dim.getWidth(), 0.01);
    assertEquals(10.0, dim.getHeight(), 0.01);
  }

  @Test (expected = IllegalArgumentException.class)
  public void testZeroDim() {
    Dimension badDim = new Dimension(0, 0);
  }

  @Test (expected = IllegalArgumentException.class)
  public void testNegDim() {
    Dimension badDim = new Dimension(-1, -1);
  }

  @Test (expected = IllegalArgumentException.class)
  public void testScaleZeroDim() {
    dim.scale(0, 0);
  }

  @Test (expected = IllegalArgumentException.class)
  public void testScaleNegDim() {
    dim.scale(-10, 10);
  }

  @Test
  public void getHeight() {
    assertEquals(1.0, dim.getHeight(), 0.01);
  }

  @Test
  public void getWidth() {
    assertEquals(1.0, dim.getWidth(), 0.01);
  }

  @Test
  public void testEquals() {
    dim.scale(10, 10);
    Dimension dim2 = new Dimension(10, 10);
    assertEquals(dim, dim2);
  }

  @Test
  public void testHashCode() {
    dim.scale(10, 10);
    Dimension dim2 = new Dimension(10, 10);
    assertEquals(dim.hashCode(), dim2.hashCode());
  }

  @Test
  public void testToString() {
    assertEquals("1.0 1.0", dim.toString());
  }
}