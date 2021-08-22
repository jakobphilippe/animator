package cs3500.animator.view;

import cs3500.animator.model.shape.IShape;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Class that extends the JPanel class that is used to create a GUI that can have elements added to
 * it. This drawing panel is specifically used as the canvas to append the animation's shapes.
 */
public class DrawingPanel extends JPanel {

  // the list of shapes that need to be drawn onto this specific panel
  List<IShape> shapesToDraw;

  /**
   * Default Constructor for DrawingPanel. Automatically sets the background to white and empties
   * the shapesToDraw, initializing it to an empty array list since the shapes are added in the
   * paint
   * method.
   */
  public DrawingPanel() {
    super();
    setBackground(Color.WHITE);
    shapesToDraw = new ArrayList<>();
  }

  /**
   * This method goes through a list of shapes and asks each of them to draw themselves onto the
   * graphics object that is passed into their render() method.
   *
   * @param g The graphics object to append the shapes on to.
   */
  @Override
  public void paint(Graphics g) {
    Objects.requireNonNull(g);
    super.paint(g);

    for (IShape shape : shapesToDraw) {
      shape.render(g);
    }

    shapesToDraw.clear();
  }

  /**
   * Adds a shape to the list of shapes that is used in the paint() method to ask the shapes to draw
   * themselves.
   *
   * @param shape The shape to be added to the list.
   */
  public void drawShape(IShape shape) {

    Objects.requireNonNull(shape);
    shapesToDraw.add(shape);
  }
}
