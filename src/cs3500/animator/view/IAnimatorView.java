package cs3500.animator.view;

import cs3500.animator.model.motion.IMotion;
import cs3500.animator.model.shape.IShape;
import java.util.List;

/**
 * Represents a view for an animator. This view can take different forms such as textual view,
 * visual view, and SVG view.
 */
public interface IAnimatorView {

  /**
   * Draws this list of motions to a certain fps value. This method does different things depending
   * on which class implements it.
   *
   * @param motions The list of motions to be drawn.
   * @param fps The rate of frames per second that this animation will occur at.
   */
  void draw(List<IMotion> motions, List<IShape> shapes, int fps, int lastTick);

  /**
   * This method creates the window that the shapes and their motions will be drawn on. The method
   * contains the creation of multiple listeners and setting them up to enable user interaction.
   *
   * @param x The x position of the top left corner of the position on the screen that the window
   *     starts at.
   * @param y The y position of the top left corner of the position on the screen that the window *
   *     starts at.
   * @param width The total width of the display window.
   * @param height Thetotal height of the display window.
   */
  void createWindow(int x, int y, int width, int height);

}
