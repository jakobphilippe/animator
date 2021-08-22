package cs3500.animator.controller;

/**
 * This controller is a more complex version of the BasicAnimatorController. This controller
 * allows interaction between the program and the user after it has already been started. It does
 * this with handler methods that are called by the view and then passed back to the view. By
 * passing these methods through the controller, we are able to modify the model as well based on
 * a listener action.
 */
public interface IInteractiveController extends IAnimatorController, IViewListener {

  /**
   * Tells the view to set the FPS.
   *
   * @param fps Frames per second of animation.
   */
  public void handleSetFps(int fps);

  /**
   * Tells the view to toggle pause.
   */
  public void handleTogglePause();

  /**
   * Tells the view to toggle looping animation.
   */
  public void handleToggleLoop();


  /**
   * Tells the view to restart the animation.
   */
  public void handleRestart();
}


