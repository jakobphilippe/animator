package cs3500.animator.model.shape;

import java.awt.Graphics;
import java.util.Objects;

/**
 * This class represents a 2D shape that can be used with animation. This shape has a position, a
 * dimension, a color, a unique name, and a type. None of these values can be null.
 */
public abstract class AShape implements IShape {

  // represents this shape's position in the image
  private final Position position;
  private final Dimension dimension;
  private final Color color;
  private final String name;
  private final ShapeType type;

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
  public AShape(Position pos, Dimension dim, Color clr, String shapeName, ShapeType type) {
    Objects.requireNonNull(pos);
    Objects.requireNonNull(dim);
    Objects.requireNonNull(clr);
    Objects.requireNonNull(type);
    this.position = pos;
    this.dimension = dim;
    this.color = clr;
    this.name = shapeName;
    this.type = type;
  }

  /**
   * Constructor that creates an uninitialized shape, that has values that come from default
   * constructors.
   *
   * @param shapeName Unique name of this shape.
   * @param type The type of shape to create.
   */
  public AShape(String shapeName, ShapeType type) {
    Objects.requireNonNull(type);
    this.position = new Position();
    this.dimension = new Dimension();
    this.color = new Color();
    this.name = shapeName;
    this.type = type;
  }

  /**
   * Copy constructor that creates a shape with the same fields as the given shape.
   *
   * @param s The shape to be copied.
   */
  public AShape(AShape s) {
    Objects.requireNonNull(s);
    this.position = new Position(s.position);
    this.dimension = new Dimension(s.dimension);
    this.color = new Color(s.color);
    this.name = s.getName();
    this.type = s.getType();
  }

  /**
   * Creates a shape that has no name or type. This is mainly used to draw a shape at a specific
   * time when it is not desirable to mutate the original.
   *
   * @param pos Position of this shape.
   * @param dim Dimension of this shape.
   * @param clr Color of this shape.
   */
  public AShape(Position pos, Dimension dim, Color clr) {
    this.position = pos;
    this.dimension = dim;
    this.color = clr;
    name = null;
    type = null;
  }

  /**
   * Mutates this Shape object by shifting its position by an x and y value. X and Y values can be
   * negative.
   *
   * @param x X-position to add to this Position
   * @param y Y-position to add to this Position
   */
  public void move(double x, double y) {
    position.move(x, y);
  }

  /**
   * Mutates this shape's color to add certain RGB values. Arguments CAN be negative.
   *
   * @param red Red value to add to the Color.
   * @param green Green value to add to the Color.
   * @param blue Blue value to ad to the Color.
   */
  public void changeColor(double red, double green, double blue) {
    color.changeColor(red, green, blue);
  }

  /**
   * Mutates this shape's dimension by adding to its width and height. Input arguments to add to
   * width and height are allowed to be negative.
   *
   * @param w Width to add to this dimension.
   * @param h Height to add to this dimension.
   */
  public void scale(double w, double h) {
    dimension.scale(w, h);
  }

  /**
   * Getter for this shape's Position.
   *
   * @return The position object of this shape.
   */
  public Position getPosition() {
    return position;
  }

  /**
   * Getter for this shape's name.
   *
   * @return The String name of this shape.
   */
  public String getName() {
    return name;
  }

  /**
   * Getter for this shape's Dimension.
   *
   * @return The Dimension object of this shape.
   */
  public Dimension getDimension() {
    return dimension;
  }

  /**
   * Getter for this shape's Color.
   *
   * @return The Color object of this shape.
   */
  public Color getColor() {
    return color;
  }

  /**
   * Creates a string that textually depicts all of the Shape's characteristics except its name and
   * its type.
   *
   * @return The string that represents this shape.
   */
  public String toString() {

    StringBuilder shapeString = new StringBuilder();

    shapeString
        .append((Math.round(position.getX() * 10) / 10.0))
        .append(" ")
        .append((Math.round(position.getY() * 10) / 10.0))
        .append(" ")
        .append((Math.round(dimension.getWidth() * 10) / 10.0))
        .append(" ")
        .append((Math.round(dimension.getHeight() * 10) / 10.0))
        .append(" ")
        .append((Math.round(color.getR() * 10) / 10.0))
        .append(" ")
        .append((Math.round(color.getG() * 10) / 10.0))
        .append(" ")
        .append((Math.round(color.getB() * 10) / 10.0));

    return shapeString.toString();
  }

  /**
   * Determines whether or not THIS shape is equal to a given shape in terms of its object type, its
   * name, its color, its dimension, and its position.
   *
   * @param a The shape to compare THIS one to.
   * @return Whether or not THIS shape is equal to the argument shape.
   */
  @Override
  public boolean equals(Object a) {
    if (this == a) {
      return true;
    }
    if (!(a instanceof AShape)) {
      return false;
    }

    AShape that = (AShape) a;

    return (this.name.equals(that.name)
        && this.getColor().equals(that.color)
        && this.dimension.equals(that.dimension)
        && this.position.equals(that.position));
  }

  /**
   * Generates the hashcode for this specific shape.
   *
   * @return The hashcode for this shape.
   */
  @Override
  public int hashCode() {
    return Objects.hash(this.color, this.dimension, this.name, this.position);
  }

  /**
   * Getter for the type of this shape.
   *
   * @return Type of this shape.
   */
  @Override
  public ShapeType getType() {
    return this.type;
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
        new java.awt.Color((float) color.getR(), (float) color.getG(), (float) color.getB()));
  }

  /**
   * Cannot copy an abstract shape.
   *
   * @throws IllegalArgumentException because an abstract shape object cannot be made.
   */
  public AShape copy(IShape shape) {
    throw new IllegalArgumentException("cannot copy abstract shape");
  }
}
