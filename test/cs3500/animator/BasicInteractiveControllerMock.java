package cs3500.animator;

import cs3500.animator.controller.IInteractiveController;
import cs3500.animator.controller.IViewListener;
import cs3500.animator.model.IAnimatorModel;
import cs3500.animator.view.IInteractiveView;

/**
 * Basic version of the controller that is simply used to draw the model with the view, using the
 * correct frames per second.
 */
public class BasicInteractiveControllerMock implements IInteractiveController, IViewListener {

  private final int framesPerSecond;
  private final IAnimatorModel model;
  private final IInteractiveView view;

  /**
   * The basic constructor for the controller that is able to output the view of the model with a
   * correct fps.
   *
   * @param model The model contains all of the data of the animation that needs to be drawn.
   * @param view The view determines how to display the contents of the model.
   * @param fps Frames per second of the animation to be displayed.
   */
  public BasicInteractiveControllerMock(IAnimatorModel model, IInteractiveView view, int fps) {
    this.model = model;
    this.view = view;
    framesPerSecond = fps;
  }

  /** Calls the respective view's draw method with the model's motions and the fps. */
  @Override
  public void start() {
    this.view.addListener(this);
    view.createWindow(model.getX(), model.getY(), model.getWidth(), model.getHeight());
    view.draw(model.getMotions(), model.getShapes(), framesPerSecond, model.getLastTick());
    view.setFps(framesPerSecond);
  }

  /**
   * Tells the view to set the FPS.
   *
   * @param fps Frames per second of animation.
   */
  @Override
  public void handleSetFps(int fps) {
    view.setFps(fps);
  }

  /**
   * Tells the view to toggle pause.
   */
  @Override
  public void handleTogglePause() {
    view.togglePause();
  }

  /**
   * Tells the view to toggle looping animation.
   */
  @Override
  public void handleToggleLoop() {
    view.toggleLoop();
  }

  /**
   * Tells the view to restart the animation.
   */
  @Override
  public void handleRestart() {
    view.restart();
  }


}
