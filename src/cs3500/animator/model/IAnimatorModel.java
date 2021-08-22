package cs3500.animator.model;

import cs3500.animator.model.motion.IMotion;
import cs3500.animator.model.shape.IShape;

import java.util.List;

/**
 * Interface represents an Animator. It should be capable of taking in shapes and motions and
 * rendering out ticks for later use in visually representing an animation.
 */
public interface IAnimatorModel {

  /**
   * Getter method to create and return a copy of the shapes (list of shapes that the user has
   * created with the addShape() method).
   *
   * @return Copy of the list of shapes.
   */
  List<IShape> getShapes();

  /**
   * Getter method to create and return a copy of the motions (list of motions that the user has
   * created with any 3 of the addXXXXXXMotion() methods).
   *
   * @return Copy of the list of motions.
   */
  List<IMotion> getMotions();

  /**
   * Determine the last tick that exists in the list of motions, which is also the last tick in the
   * frames list.
   *
   * @return An integer that represents the number of the last tick to occur.
   */
  int getLastTick();

  /**
   * Gets the x position of this model, representing the position of its canvas on the screen.
   *
   * @return Top left position's x value of the canvas of this model.
   */
  int getX();

  /**
   * Gets the Y position of this model, representing the position of its canvas on the screen.
   *
   * @return Top left position's Y value of the canvas of this model.
   */
  int getY();

  /**
   * Gets the width of this model that represents how big its canvas is on the screen.
   *
   * @return The width of the window of the canvas.
   */
  int getWidth();

  /**
   * Gets the height of this model that represents how big its canvas is on the screen.
   *
   * @return The height of the window of the canvas.
   */
  int getHeight();
}
