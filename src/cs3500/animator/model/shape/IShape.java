package cs3500.animator.model.shape;

import java.awt.Graphics;

/**
 * An IShape represents a general implementation for a shape with a position, dimension and color.
 */
public interface IShape {

  /**
   * Mutates this Shape object by shifting its position by an x and y value. X and Y values can be
   * negative.
   *
   * @param x X-position to add to this Position
   * @param y Y-position to add to this Position
   */
  void move(double x, double y);

  /**
   * Mutates this shape's color to add certain RGB values. Arguments CAN be negative.
   *
   * @param red Red value to add to the Color.
   * @param green Green value to add to the Color.
   * @param blue Blue value to ad to the Color.
   */
  void changeColor(double red, double green, double blue);

  /**
   * Mutates this shape's dimension by adding to its width and height. Input arguments to add to
   * width and height are allowed to be negative.
   *
   * @param w Width to add to this dimension.
   * @param h Height to add to this dimension.
   */
  void scale(double w, double h);

  /**
   * Getter for this shape's Position.
   *
   * @return The position object of this shape.
   */
  Position getPosition();

  /**
   * Getter for this shape's name.
   *
   * @return The String name of this shape.
   */
  String getName();

  /**
   * Getter for this shape's Dimension. (diameter)
   *
   * @return The Dimension object of this shape.
   */
  Dimension getDimension();

  /**
   * Getter for this shape's Color.
   *
   * @return The Color object of this shape.
   */
  Color getColor();

  /**
   * Creates a copy of this Shape with all of the same values of fields.
   *
   * @return A duplicate of this shape, with fields also a copies so there is no mutation involved.
   */
  IShape copy();

  /**
   * Getter for the type of this shape.
   *
   * @return Type of this shape.
   */
  ShapeType getType();

  /**
   * This method tells this shape to draw ITSELF on to the graphics object that is passed into this
   * method. This graphics object is then used to display the shape onthe canvas in the visual view.
   *
   * @param g Graphics object used in the JFramevisual view.
   */
  void render(Graphics g);

  /**
   * Since an SVG file has specific names for a shape type, we convert the shape's type to the SVG
   * string name. draw.
   *
   * @return The string that represents the shape's type in SVG format.
   */
  String getSvgType();

  /**
   * SVG X is the bottom left corner's x position, which is different than the other views.
   *
   * @return Bottom left x coordinate of the shape.
   */
  String getSvgX();

  /**
   * SVG Y is the bottom left corner's y position, which is different than the other views.
   *
   * @return Bottom left y coordinate of the shape.
   */
  String getSvgY();

  /**
   * SVG Width is the RADIAL width of the shape. This is different than the usually DIAMETER width.
   *
   * @return Radial width of shape.
   */
  String getSvgW();

  /**
   * SVG Width is the RADIAL width of the shape. This is different than the usually DIAMETER width.
   *
   * @return Radial height of shape.
   */
  String getSvgH();
}
