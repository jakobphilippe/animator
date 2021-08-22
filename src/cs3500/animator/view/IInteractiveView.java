package cs3500.animator.view;

import cs3500.animator.controller.IInteractiveController;

/**
 * This is an interface that describes the required methods that a view needs to have to be an
 * interactive view. This view is able to take in information from the user regarding the change
 * in fps, toggling the pause of the animation, the looping of the animation, and restarting the
 * animation.
 */
public interface IInteractiveView extends IAnimatorView {

  /**
   * Sets the FPS of this animation currently, even while running.
   *
   * @param fps The integer representing frames per second.
   */
  void setFps(int fps);

  /**
   * This sets the view listener of this view as the input controller. The controller knows how
   * to handle the events it listens and receives.
   *
   * @param controller  the controller.
   */
  void addListener(IInteractiveController controller);

  /**
   * This toggle the pause state of the animation, stopping it at the current frame if it is
   * running, or running it from the current frame if it is already paused.
   */
  void togglePause();

  /**
   * This toggles whether the animation loops back after its final tick and restarts from the
   * first tick.
   */
  void toggleLoop();

  /**
   * This restarts the animation from the first possible tick.
   */
  void restart();
}
