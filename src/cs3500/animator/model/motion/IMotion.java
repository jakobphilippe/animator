package cs3500.animator.model.motion;

import cs3500.animator.model.shape.Color;
import cs3500.animator.model.shape.Dimension;
import cs3500.animator.model.shape.IShape;
import cs3500.animator.model.shape.Position;

/**
 * An IMotion represents the changing of some characteristic of an IShape over the specified range
 * of ticks, starting from a start tick and ending at an end tick.
 */
public interface IMotion {

  /**
   * Getter for the first tick that exists in this animation.
   *
   * @return The integer representing the first tick.
   */
  int getStart();

  /**
   * Getter for the first tick that exists in this animation.
   *
   * @return The integer representing the first tick.
   */
  int getEnd();

  /**
   * Getter for the start position of this motion.
   *
   * @return The Position object at the start time of this motion.
   */
  Position getStartPos();

  /**
   * Getter for the end position of this motion.
   *
   * @return The Position object at the end time of this motion.
   */
  Position getEndPos();

  /**
   * Getter for the start dimension of this motion. Dimensions are the diameter of the vertical and
   * horizontal axes of the shape.
   *
   * @return The Dimension object at the start time of this motion.
   */
  Dimension getStartDim();

  /**
   * Getter for the end dimension of this motion. Dimensions are the diameter of the vertical and
   * horizontal axes of the shape.
   *
   * @return The Dimension object at the end time of this motion.
   */
  Dimension getEndDim();

  /**
   * Getter for the start Color of this motion.
   *
   * @return The Color object at the start time of this motion.
   */
  Color getStartColor();

  /**
   * Getter for the end Color of this motion.
   *
   * @return The Color object at the end time of this motion.
   */
  Color getEndColor();

  /**
   * Getter for the shape that this animation is applied to.
   *
   * @return The Shape that this motion operates on.
   */
  IShape getShape();
}
