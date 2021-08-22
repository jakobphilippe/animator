package cs3500.animator.model.shape;

import java.awt.Graphics;

/** Class represents a 2D rectangle shape which is able to draw itself on a 2D frame. */
public class Rectangle extends AShape implements IShape {

  /**
   * Constructor to create a shape with given fields. None of them can be null.
   *
   * @param pos 2D coordinate position of the shape.
   * @param dim Dimension of the shape, defining its width and height.
   * @param clr Color of the shape as an RGB value.
   * @param shapeName Name of this shape, unique to this shape.
   * @param type Type of shape, indicates how this shape will be drawn.
   * @throws IllegalArgumentException if any arguments are null.
   */
  public Rectangle(Position pos, Dimension dim, Color clr, String shapeName, ShapeType type) {
    super(pos, dim, clr, shapeName, type);
  }

  /**
   * Creates a rectangle with no name or type, mainly to be used for drawing a shape over time.
   *
   * @param pos Position of this shape.
   * @param dim Dimension of this shape.
   * @param clr Color of this shape.
   */
  public Rectangle(Position pos, Dimension dim, Color clr) {
    super(pos, dim, clr);
  }

  /**
   * Constructor that creates an undefined Rectangle that only has its name and type.
   *
   * @param name Name of shape, specific to THIS shape.
   */
  public Rectangle(String name) {
    super(name, ShapeType.RECTANGLE);
  }

  /**
   * Creates a copy of this Shape with all of the same values of fields.
   *
   * @return A duplicate of this shape, with fields also a copies so there is no mutation involved.
   */
  public Rectangle copy() {
    return new Rectangle(
        new Position(this.getPosition()),
        new Dimension(this.getDimension()),
        new Color(this.getColor()),
        this.getName(),
        this.getType());
  }

  /**
   * This method tells this shape to draw ITSELF on to the graphics object that is passed into this
   * method. This graphics object is then used to display the shape onthe canvas in the visual view.
   *
   * @param g Graphics object used in the JFramevisual view.
   */
  @Override
  public void render(Graphics g) {
    g.setColor(
        new java.awt.Color(
            (int) this.getColor().getR(),
            (int) this.getColor().getG(),
            (int) this.getColor().getB()));
    g.fillRect(
        (int) this.getPosition().getX(),
        (int) this.getPosition().getY(),
        (int) this.getDimension().getWidth(),
        (int) this.getDimension().getHeight());
  }

  /**
   * Since an SVG file has specific names for a shape type, we convert the shape's type to the SVG
   * string name. draw.
   *
   * @return The string that represents the shape's type in SVG format.
   */
  @Override
  public String getSvgType() {
    return "rect";
  }

  /**
   * SVG X is the bottom left corner's x position, which is different than the other views.
   *
   * @return Bottom left x coordinate of the shape.
   */
  @Override
  public String getSvgX() {
    return "x";
  }

  /**
   * SVG Y is the bottom left corner's y position, which is different than the other views.
   *
   * @return Bottom left y coordinate of the shape.
   */
  @Override
  public String getSvgY() {
    return "y";
  }

  /**
   * SVG Width is the RADIAL width of the shape. This is different than the usually DIAMETER width.
   *
   * @return Radial width of shape.
   */
  @Override
  public String getSvgW() {
    return "width";
  }

  /**
   * SVG Width is the RADIAL width of the shape. This is different than the usually DIAMETER width.
   *
   * @return Radial height of shape.
   */
  @Override
  public String getSvgH() {
    return "height";
  }
}
