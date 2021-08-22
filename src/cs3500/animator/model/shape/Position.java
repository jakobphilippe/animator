package cs3500.animator.model.shape;

import java.util.Objects;

/**
 * Represents a 2D position on a 2D coordinate plane. The x value is the horizontal offset and the y
 * value is the vertical offset.
 */
public class Position {

  // horizontal x coordinate
  private double x;

  // vertical y coordinate
  private double y;

  /** Default constructor, sets both positions to 0. */
  public Position() {
    this.x = 0.0;
    this.y = 0.0;
  }

  /** Copy constructor, creates a new Position with same values as input one. */
  public Position(Position original) {
    Objects.requireNonNull(original);
    this.x = original.x;
    this.y = original.y;
  }

  /** Creates a new Position with a given x and y coordinate. */
  public Position(double xpos, double ypos) {
    this.x = xpos;
    this.y = ypos;
  }

  /**
   * Mutates this position object by shifting it by an x and y value. X and Y values can be
   * negative.
   *
   * @param xmov X-position to add to this Position
   * @param ymov Y-position to add to this Position
   */
  public void move(double xmov, double ymov) {
    x = xmov;
    y = ymov;
  }

  /**
   * Getter for the X coorindate of this Position.
   *
   * @return X coordinate of this Position.
   */
  public double getX() {
    return x;
  }

  /**
   * Getter for the Y coorindate of this Position.
   *
   * @return Y coordinate of this Position.
   */
  public double getY() {
    return y;
  }

  /**
   * Determines whether or not this Position is equal to a given position, based on their x and y
   * coordinates.
   *
   * @param a The other Position object to compare to THIS.
   * @return Whether or not THIS position is equal to the given position
   */
  @Override
  public boolean equals(Object a) {
    if (this == a) {
      return true;
    }
    if (!(a instanceof Position)) {
      return false;
    }

    Position that = (Position) a;

    return (this.x == that.x && this.y == that.y);
  }

  /**
   * Generates a hashcode for this Position.
   *
   * @return Integer that represents the hashcode
   */
  @Override
  public int hashCode() {
    return Objects.hash(this.x, this.y);
  }

  /**
   * Generates a textual representation of a Position object.
   *
   * @return String representing the X and Y coordinates of a position.
   */
  @Override
  public String toString() {
    return x + " " + y;
  }
}
