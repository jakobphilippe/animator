package cs3500.animator.view;

import cs3500.animator.model.motion.IMotion;
import cs3500.animator.model.shape.IShape;

import javax.swing.JFrame;
import javax.swing.WindowConstants;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Visual view to view an animation visually in a 2D canvas on the screen. This class extends the
 * JFrame class so that a GUI frame can be used to depict the animations.
 */
public class VisualView extends JFrame implements IAnimatorView {

  protected Timer timer;

  /**
   * The drawing panel element that exists within the frame that will house the actual rendered
   * shapes.
   */
  protected DrawingPanel drawPanel;
  protected final String name;
  protected int fps;

  /**
   * Default constructor for the visual view. This constructor initializes the window it creates to
   * the specified dimensions. Puts it in the correct part of the screen. Sets the window to exit on
   * close, adds the draw panel, and sets this window to visible.
   */
  public VisualView(String animationName) {
    super();
    this.name = animationName;
  }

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
  @Override
  public void createWindow(int x, int y, int width, int height) {
    setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    drawPanel = new DrawingPanel();
    setSize(new java.awt.Dimension(width, height));
    this.setLocation(x, y);
    drawPanel.setPreferredSize(new java.awt.Dimension(width, height));
    add(drawPanel);
    this.setTitle(name);
    setVisible(true);
  }

  /**
   * This method controls the drawing of a visual view on the screen. It utilizes a timer in order
   * to display the correct number of fps of the changing animation. This method iterates through
   * all of the motions and tweens them for each specific time in the animation, specified by the
   * timer. It paints each frame and then repaints the frame to refresh the view.
   *
   * @param motions The list of motions to be drawn.
   * @param fps The rate of frames per second that this animation will occur at.
   */
  @Override
  public void draw(List<IMotion> motions, List<IShape> shapes, int fps, int lastTick) {
    Objects.requireNonNull(motions);
    this.fps = fps;

    timer =
        new Timer(
        1000 / fps,
        new ActionListener() {
          float time = 1;
          boolean loops = false;
          @Override
          public void actionPerformed(ActionEvent e) {
            System.out.println(time);
            if (e.getActionCommand().equals("restart")) {
              time = 1;
              timer.setActionCommand("none");
            }

            if (e.getActionCommand().equals("loop")) {
              loops = !loops;
              timer.setActionCommand("none");
            }

            if (loops && time == lastTick) {
              time = 1;
            }

            if (time == lastTick && e.getActionCommand().equals("none")) {
              System.exit(0);
            }


            Predicate<IMotion> streamsPredicate = m -> m.getStart() <= time
                && time <= m.getEnd();

            List<IMotion> current =
                motions.parallelStream().filter(streamsPredicate).collect(Collectors.toList());

            for (IMotion m : current) {
              IShape newShape = Tweening.tween(m, time);
              drawPanel.drawShape(newShape);
            }
            drawPanel.repaint();
            time++;
          }
        });
    timer.start();
    timer.setActionCommand("none");
  }
}
