package cs3500.animator.model.shape;

/**
 * Enumeration to represent the type of shape. Can either be a rectangle or an ellipse, which gives
 * the view information on how to display the shape.
 */
public enum ShapeType {
  RECTANGLE,
  ELLIPSE;

  /**
   * Returns the textual representation of the Enumeration.
   *
   * @return The string that corresponds to the type of shape.
   */
  @Override
  public String toString() {

    String shapeAsText = "";

    switch (this) {
      case ELLIPSE:
        shapeAsText = "ellipse";
        break;

      case RECTANGLE:
        shapeAsText = "rectangle";
        break;

      default:
        throw new IllegalStateException("Enum does not exist");
    }
    return shapeAsText;
  }
}
