package cs3500.animator.model.shape;

import java.util.Objects;

/**
 * Class that represents a Dimension that consists of a width and a height. The minimum width or
 * height for a Dimension is 1. Invariant: The width and height will never be less than 1.
 */
public class Dimension {

  private double width;
  private double height;

  /** Default constructor that initializes the values of width and height to 1. */
  public Dimension() {
    this.width = 1.0;
    this.height = 1.0;
  }

  /**
   * Copy constructor for Dimension that creates a new Dimension with the same Width and Height.
   *
   * @param original Dimension to make a copy of.
   */
  public Dimension(Dimension original) {
    Objects.requireNonNull(original);
    this.width = original.getWidth();
    this.height = original.getHeight();
  }

  /**
   * Constructor for dimension that sets the width and height to arguments.
   *
   * @param w Width of the dimension to create.
   * @param h Height of the dimension to create.
   */
  public Dimension(double w, double h) {

    if (w < 1 || h < 1) {
      throw new IllegalArgumentException("Width or Height of shape cannot be less than 1.");
    }

    width = w;
    height = h;
  }

  /**
   * Mutates this Dimension object by adding to its width and height. Input arguments to add to
   * width and height are allowed to be negative.
   *
   * @param w Width to add to this dimension.
   * @param h Height to add to this dimension.
   * @throws IllegalArgumentException if the width or height after being increased by inputs is less
   *     than 1.
   */
  public void scale(double w, double h) {
    if (w < 1 || h < 1) {
      throw new IllegalArgumentException("Width or Height of shape cannot be less than 1.");
    }

    width = w;
    height = h;
  }

  /**
   * Getter for the height of this dimension.
   *
   * @return Height value of this dimension.
   */
  public double getHeight() {
    return height;
  }

  /**
   * Getter for the width of this dimension.
   *
   * @return Width value of this dimension.
   */
  public double getWidth() {
    return width;
  }

  /**
   * Determines whether or not two Dimension objects are equal in terms of their width and height.
   *
   * @param a The other Dimension obejct to compare THIS one to.
   * @return Whether or not the width and height of the two dimensions are both equal.
   */
  @Override
  public boolean equals(Object a) {
    if (this == a) {
      return true;
    }

    if (!(a instanceof Dimension)) {
      return false;
    }

    Dimension that = (Dimension) a;

    return (this.height == that.height && this.width == that.width);
  }

  /**
   * Generates a hashcode for this Dimension.
   *
   * @return Integer that represents hashcode.
   */
  @Override
  public int hashCode() {
    return Objects.hash(this.height, this.width);
  }

  /**
   * Generates a textual representation of this Dimension.
   *
   * @return String that shows the width and height of the dimension.
   */
  @Override
  public String toString() {
    return width + " " + height;
  }
}
