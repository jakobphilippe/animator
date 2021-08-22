package cs3500.animator.model;

import cs3500.animator.model.motion.BasicMotion;
import cs3500.animator.model.motion.IMotion;
import cs3500.animator.model.shape.Rectangle;
import cs3500.animator.model.shape.Ellipse;
import cs3500.animator.model.shape.IShape;
import cs3500.animator.model.shape.Color;
import cs3500.animator.model.shape.Position;
import cs3500.animator.model.shape.Dimension;
import cs3500.animator.util.AnimationBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents an animator that can handle the movement of shapes over time throughout multiple ticks
 * (or frames). These shapes are commanded to move at certain times by a list of motions input by
 * the user.
 *
 * <p>shapes represents a list of shapes that exist to be used with animation. motions represents
 * the list of motions that are performed on the shapes. frames represents the rendered list of list
 * of shapes for each "frame" of the animation.
 *
 * <p>Invariant: In the list of shapes, there will never be two shapes with the same name.
 * Invariant: In the list of motions, no two motions will overlap and no shape will teleport away
 * from the ending position of the previous motion.
 */
public final class BasicAnimatorModel implements IAnimatorModel {

  private final List<IShape> shapes;
  private final List<IMotion> motions;
  private final int x;
  private final int y;
  private final int w;
  private final int h;

  public static Builder builder() {
    return new Builder();
  }

  /**
   * Constructor for BasicAnimatorModel. This constructor is private since the only appropriate way
   * to create an instance of this model is to utilize its Builder subclass which allows the safe
   * use of setters to modify the arguments to the constructor. Information about the builder is
   * shown in its javadoc. This method creates a which stores data necessary for the animation to
   * occur.
   *
   * @param shapes List of shapes to be used in the animation.
   * @param motions List of motions for each shape in the animation.
   */
  private BasicAnimatorModel(
      List<IShape> shapes, List<IMotion> motions, int xval, int yval, int width, int height) {
    this.shapes = shapes;
    this.motions = motions;
    this.x = xval;
    this.y = yval;
    this.w = width;
    this.h = height;
  }

  /**
   * This is a BUILDER subclass for this BasicAnimatorModel. Since the constructor to that class is
   * private, this builder's build method must be used in order to create an object of this class.
   * The builder allows safe use of setters even though the fields of the Animator class are private
   * and final.
   */
  public static final class Builder implements AnimationBuilder<IAnimatorModel> {

    private final List<IShape> shapes = new ArrayList<IShape>();
    private final List<IMotion> motions = new ArrayList<IMotion>();
    private int xBuilder = 0;
    private int yBuilder = 0;
    private int wBuilder = 0;
    private int hBuilder = 0;

    /**
     * Constructs a final document.
     *
     * @return the newly constructed document
     */
    @Override
    public IAnimatorModel build() {
      return new BasicAnimatorModel(shapes, motions, xBuilder, yBuilder, wBuilder, hBuilder);
    }

    /**
     * Specify the bounding box to be used for the animation.
     *
     * @param x The leftmost x value
     * @param y The topmost y value
     * @param width The width of the bounding box
     * @param height The height of the bounding box
     * @return This {@link AnimationBuilder}
     */
    @Override
    public AnimationBuilder<IAnimatorModel> setBounds(int x, int y, int width, int height) {

      if (width < 1) {
        throw new IllegalArgumentException("Width of canvas must be at least 1.");
      } else {
        this.wBuilder = width;
      }

      if (height < 1) {
        throw new IllegalArgumentException("Height of canvas must be at least 1.");
      } else {
        this.hBuilder = height;
      }

      // these two can really be anything, in case the client wants the window to start off screen
      this.xBuilder = x;
      this.yBuilder = y;

      return this;
    }

    /**
     * Adds a new shape to the growing document.
     *
     * @param name The unique name of the shape to be added. No shape with this name should already
     *     exist.
     * @param type The type of shape (e.g. "ellipse", "rectangle") to be added. The set of supported
     *     shapes is unspecified, but should include "ellipse" and "rectangle" as a minimum.
     * @return This {@link AnimationBuilder}
     */
    @Override
    public AnimationBuilder<IAnimatorModel> declareShape(String name, String type) {
      Objects.requireNonNull(type);

      IShape shape;

      for (IShape s : shapes) {
        if (s.getName().equals(name)) {
          throw new IllegalArgumentException("Name given already in use by another shape!");
        }
      }

      switch (type) {
        case "rectangle":
          shape = new Rectangle(name);
          break;

        case "ellipse":
          shape = new Ellipse(name);
          break;

        default:
          throw new IllegalArgumentException("Shape type not recognized");
      }

      shapes.add(shape);

      return this;
    }

    /**
     * Adds a transformation to the growing document.
     *
     * @param name The name of the shape (added with {@link AnimationBuilder#declareShape})
     * @param t1 The start time of this transformation
     * @param x1 The initial x-position of the shape
     * @param y1 The initial y-position of the shape
     * @param w1 The initial width of the shape
     * @param h1 The initial height of the shape
     * @param r1 The initial red color-value of the shape
     * @param g1 The initial green color-value of the shape
     * @param b1 The initial blue color-value of the shape
     * @param t2 The end time of this transformation
     * @param x2 The final x-position of the shape
     * @param y2 The final y-position of the shape
     * @param w2 The final width of the shape
     * @param h2 The final height of the shape
     * @param r2 The final red color-value of the shape
     * @param g2 The final green color-value of the shape
     * @param b2 The final blue color-value of the shape
     * @return This {@link AnimationBuilder}
     */
    @Override
    public AnimationBuilder<IAnimatorModel> addMotion(
        String name,
        int t1,
        int x1,
        int y1,
        int w1,
        int h1,
        int r1,
        int g1,
        int b1,
        int t2,
        int x2,
        int y2,
        int w2,
        int h2,
        int r2,
        int g2,
        int b2) {

      if (t1 < 0 || t2 < 0 || t2 < t1) {
        throw new IllegalArgumentException("Tick cannot be less than zero or end before start!");
      }

      Position p1 = new Position(x1, y1);
      Position p2 = new Position(x2, y2);
      Dimension d1 = new Dimension(w1, h1);
      Dimension d2 = new Dimension(w2, h2);
      Color c1 = new Color(r1, g1, b1);
      Color c2 = new Color(r2, g2, b2);

      IMotion motion = new BasicMotion(t1, t2, getShape(name), p1, p2, d1, d2, c1, c2);
      motions.add(motion);

      return this;
    }

    /**
     * Searches the shapes list for shape with the same name as the name input into this method.
     * Returns this found shape, if it exists.
     *
     * @param name Name of the shape to search for.
     * @return A copy of the shape in the list that matches the input name.
     * @throws IllegalArgumentException a shape with this name was not found.
     */
    public IShape getShape(String name) {
      for (IShape s : shapes) {
        if (s.getName().equals(name)) {
          return s;
        }
      }
      throw new IllegalArgumentException("Shape with given name doesn't exist!");
    }
  }

  /**
   * Gets the x position of this model, representing the position of its canvas on the screen.
   *
   * @return Top left position's x value of the canvas of this model.
   */
  @Override
  public int getX() {
    return x;
  }

  /**
   * Gets the Y position of this model, representing the position of its canvas on the screen.
   *
   * @return Top left position's Y value of the canvas of this model.
   */
  @Override
  public int getY() {
    return y;
  }

  /**
   * Gets the width of this model that represents how big its canvas is on the screen.
   *
   * @return The width of the window of the canvas.
   */
  @Override
  public int getWidth() {
    return w;
  }

  /**
   * Gets the height of this model that represents how big its canvas is on the screen.
   *
   * @return The height of the window of the canvas.
   */
  @Override
  public int getHeight() {
    return h;
  }

  /**
   * Determine the last tick that exists in the list of motions, which is also the last tick in the
   * frames list.
   *
   * @return An integer that represents the number of the last tick to occur.
   */
  @Override
  public int getLastTick() {
    int maxFrame = 0;
    for (IMotion a : motions) {
      if (maxFrame < a.getEnd()) {
        maxFrame = a.getEnd();
      }
    }
    return maxFrame;
  }

  /**
   * Getter method to create and return a copy of the motions (list of motions that the user has
   * created with any 3 of the addXXXXXXMotion() methods).
   *
   * @return Copy of the list of motions.
   */
  public List<IMotion> getMotions() {
    return new ArrayList<>(motions);
  }

  /**
   * Getter method to create and return a copy of the shapes (list of shapes that the user has
   * created with the addShape() method).
   *
   * @return Copy of the list of shapes.
   */
  public List<IShape> getShapes() {
    return new ArrayList<>(shapes);
  }
}
