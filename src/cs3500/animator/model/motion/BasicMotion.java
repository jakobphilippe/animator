package cs3500.animator.model.motion;

import cs3500.animator.model.shape.Color;
import cs3500.animator.model.shape.Dimension;
import cs3500.animator.model.shape.IShape;
import cs3500.animator.model.shape.Position;

import java.util.Objects;

/**
 * An BasicMotion represents the changing of some characteristic of an IShape over the specified
 * range of ticks, starting from a start tick and ending at an end tick.
 */
public class BasicMotion implements IMotion {
  private final int startTick;
  private final int endTick;
  private final IShape shape;
  private final Position startPos;
  private final Position endPos;
  private final Dimension startDim;
  private final Dimension endDim;
  private final Color startColor;
  private final Color endColor;

  /**
   * Constructor for an BasicMotion that creates an abstract motion with only the start time, end
   * time, and the shape that is used in this motion. This constructor is used to build the more
   * specific non-abstract Motion constructors.
   *
   * @throws IllegalArgumentException if input shape is null.
   */
  public BasicMotion(
      int startTime,
      int endTime,
      IShape shape,
      Position startPos,
      Position endPos,
      Dimension startDim,
      Dimension endDim,
      Color startColor,
      Color endColor) {
    Objects.requireNonNull(shape);
    this.startTick = startTime;
    this.endTick = endTime;
    this.shape = shape;
    this.startPos = startPos;
    this.endPos = endPos;
    this.startDim = startDim;
    this.endDim = endDim;
    this.startColor = startColor;
    this.endColor = endColor;
  }

  /**
   * Getter for the first tick that exists in this animation.
   *
   * @return The integer representing the first tick.
   */
  public int getStart() {
    return startTick;
  }

  /**
   * Getter for the first tick that exists in this animation.
   *
   * @return The integer representing the first tick.
   */
  public int getEnd() {
    return endTick;
  }

  /**
   * Getter for the start position of this motion.
   *
   * @return The Position object at the start time of this motion.
   */
  @Override
  public Position getStartPos() {
    return startPos;
  }

  /**
   * Getter for the end position of this motion.
   *
   * @return The Position object at the end time of this motion.
   */
  @Override
  public Position getEndPos() {
    return endPos;
  }

  /**
   * Getter for the start dimension of this motion. Dimensions are the diameter of the vertical and
   * horizontal axes of the shape.
   *
   * @return The Dimension object at the start time of this motion.
   */
  @Override
  public Dimension getStartDim() {
    return startDim;
  }

  /**
   * Getter for the end dimension of this motion. Dimensions are the diameter of the vertical and
   * horizontal axes of the shape.
   *
   * @return The Dimension object at the end time of this motion.
   */
  @Override
  public Dimension getEndDim() {
    return endDim;
  }

  /**
   * Getter for the start Color of this motion.
   *
   * @return The Color object at the start time of this motion.
   */
  @Override
  public Color getStartColor() {
    return startColor;
  }

  /**
   * Getter for the end Color of this motion.
   *
   * @return The Color object at the end time of this motion.
   */
  @Override
  public Color getEndColor() {
    return endColor;
  }

  /**
   * Getter for the shape that this animation is applied to.
   *
   * @return The Shape that this motion operates on.
   */
  public IShape getShape() {
    return shape;
  }

  /**
   * Creates a string representation of this motion.
   *
   * @return Textual representation of this motion.
   */
  @Override
  public String toString() {
    return startTick
        + " "
        + startPos.toString()
        + " "
        + startDim.toString()
        + " "
        + startColor.toString()
        + " "
        + +endTick
        + " "
        + endPos.toString()
        + " "
        + endDim.toString()
        + " "
        + endColor.toString();
  }
}
