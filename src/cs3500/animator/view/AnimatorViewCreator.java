package cs3500.animator.view;

import javax.swing.JOptionPane;
import javax.swing.JFrame;
import java.util.Objects;

/**
 * This is a factory class in order to create one of the three views that can exist for an
 * Animation. The view is created based on the model passed into this class from the constructor.
 */
public class AnimatorViewCreator {

  // the model to pass into the view
  private final String animationName;

  /**
   * Constructor for the view creator that takes in only the model.
   *
   * @param animationName name of the animation/filename to be used.
   */
  public AnimatorViewCreator(String animationName) {
    Objects.requireNonNull(animationName);
    this.animationName = animationName;
  }

  /**
   * Factory method to create a view of this type.
   *
   * @param viewType String that represents the name of the view to create an object of.
   * @return This animation view object.
   */
  public IAnimatorView create(String viewType) {

    // decide which view based on the viewType string passed into the model
    switch (viewType) {
      case "text":
        return new TextualView(this.animationName);

      case "svg":
        return new SVGView(this.animationName);

      case "visual":
        return new VisualView(this.animationName);


      default:
        // error in case the viewType string doesnt match any of the view options
        JOptionPane.showMessageDialog(new JFrame("Error"),
            "invalid view type: please choose: text, svg, visual", "Error",
            JOptionPane.ERROR_MESSAGE);
        throw new IllegalArgumentException("invalid view type");
    }
  }
}
