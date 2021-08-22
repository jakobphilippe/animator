package cs3500.animator.controller;

/**
 * This interface describes the necessary methods required for a class to be a listener for the
 * interactive view class.
 */
public interface IViewListener {

  /**
   * Tells the view to set the FPS.
   *
   * @param fps Frames per second of animation.
   */
  public void handleSetFps(int fps);

  /** Tells the view to toggle pause. */
  public void handleTogglePause();

  /** Tells the view to toggle looping animation. */
  public void handleToggleLoop();

  /** Tells the view to restart the animation. */
  public void handleRestart();
}
