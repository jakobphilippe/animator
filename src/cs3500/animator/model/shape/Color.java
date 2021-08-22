package cs3500.animator.model.shape;

import java.util.Objects;

/**
 * Class that represents an RGB color. The values of Red, Blue, and Green can be anywhere from
 * 0-255. The combination of the value of each specific color come together to create a spectrum of
 * colors that the shapes can have. Invariant: The r, g, and b values will always be between 0 - 255
 * all inclusive.
 */
public class Color {

  private double r;
  private double g;
  private double b;

  /**
   * Default constructor to create a color. This constructor simply initializes all of the color
   * values to 0, which is just BLACK. The color values are simply a placeholder.
   */
  public Color() {
    this.r = 0.0;
    this.g = 0.0;
    this.b = 0.0;
  }

  /**
   * Copy constructor that creates a new Color object with the same RGB values.
   *
   * @param original Color to make a copy of.
   */
  public Color(Color original) {
    Objects.requireNonNull(original);
    this.r = original.getR();
    this.g = original.getG();
    this.b = original.getB();
  }

  /**
   * Constructor that creates a color with specific RGB values.
   *
   * @param r Red value that this color will have (0-255).
   * @param g Green value that this color will have (0-255).
   * @param b Blue value that this color will have (0-255).
   * @throws IllegalArgumentException if any of the color values are not in the range 0-255.
   */
  public Color(double r, double g, double b) {

    if (r < 0 || r > 255 || g < 0 || g > 255 || b < 0 || b > 255) {
      throw new IllegalArgumentException("Color values must be between 0 and 255.");
    }

    this.r = r;
    this.g = g;
    this.b = b;
  }

  /**
   * Mutates this color object to add certain RGB values. Arguments CAN be negative.
   *
   * @param newR Red value to add to the Color.
   * @param newG Green value to add to the Color.
   * @param newB Blue value to ad to the Color.
   * @throws IllegalArgumentException if any of the final calculated values of the color (with the
   *     adds factored in) are not in the range 0-255.
   */
  void changeColor(double newR, double newG, double newB) {

    if ((int) newR < 0
        || (int) newR > 255
        || (int) newG < 0
        || (int) newG > 255
        || (int) newB < 0
        || (int) newB > 255) {
      System.out.print(newR + "  " + newB + "  " + newG);
      throw new IllegalArgumentException("Color values must be between 0 and 255.");
    }

    r = newR;
    g = newG;
    b = newB;
  }

  /**
   * Getter for the Red value of this color.
   *
   * @return The Red value of this color.
   */
  public double getR() {
    return r;
  }

  /**
   * Getter for the Green value of this color.
   *
   * @return The Green value of this color.
   */
  public double getG() {
    return g;
  }

  /**
   * Getter for the Blue value of this color.
   *
   * @return The Blue value of this color.
   */
  public double getB() {
    return b;
  }

  /**
   * Determines whether or not these two colors have the same RGB values, and therefore are equal.
   *
   * @param a The other Color object to compare THIS one to.
   * @return Whether or not the two colors are equal in terms of RGB value.
   */
  @Override
  public boolean equals(Object a) {
    if (this == a) {
      return true;
    }
    if (!(a instanceof Color)) {
      return false;
    }

    Color that = (Color) a;

    return (this.r == that.r && this.g == that.g && this.b == that.b);
  }

  /**
   * Generates a hashcode for this Color object.
   *
   * @return Integer representing the hashcode.
   */
  @Override
  public int hashCode() {
    return Objects.hash(this.r, this.g, this.b);
  }

  /**
   * Generates textual representation of this Color.
   *
   * @return Text that dispalys the RGB values for this Color.
   */
  @Override
  public String toString() {
    return r + " " + g + " " + b;
  }
}
