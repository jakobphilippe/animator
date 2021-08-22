package cs3500.animator.controller;

/**
 * Represents a controller that is used to start a specific model and output a specific view. The
 * controller right now does not do much besides link these of the animation, and only has 1 method
 * that is used to begin the animator.
 */
public interface IAnimatorController {

  /**
   * This method starts the animator program with the desired model and view. As of now, this method
   * simply calls the view's respective draw() method to draw the model it is given.
   */
  void start();
}
