package cs3500.animator.view;

import cs3500.animator.model.motion.IMotion;
import cs3500.animator.model.shape.IShape;

import java.util.Objects;

/**
 * Class used to "Tween" a specific motion. This class exists because multiple views need to be able
 * to tween, and this class can be used in each view to abstract the math part of the code.
 */
public class Tweening {

  /**
   * 'Tweens' a specific motion by finding out what its shape looks like at a given time interval It
   * achieves this by calculating each value of the shape using a linear pattern. This uses the
   * start and end times of the motion and the start and end values to find how much they have
   * changed at a certain point between the start and end time, assuming they change linearly.
   *
   * @param m The motion to be tweened for a specific time.
   * @param time The time value to tween this motion at. Should be a float value, although the
   *     returned values of each characteristic will be returned as a double.
   * @return The shape corresponding to the input motion, but its values now tweened for the
   *     specific time that exists in between the start and end time.
   */
  public static IShape tween(IMotion m, float time) {
    Objects.requireNonNull(m);
    // copy the shape to avoid mutation issues
    m.getShape().copy();
    int end = m.getEnd();
    int start = m.getStart();
    IShape newShape = m.getShape().copy();

    // time diference
    int change = m.getEnd() - m.getStart();
    // tween the RED
    double r =
        m.getStartColor().getR() * ((end - time) / change)
            + m.getEndColor().getR() * ((time - start) / change);
    // tween the GREEN
    double g =
        m.getStartColor().getG() * ((end - time) / change)
            + m.getEndColor().getG() * ((time - start) / change);
    // tween the BLUE
    double b =
        m.getStartColor().getB() * ((end - time) / change)
            + m.getEndColor().getB() * ((time - start) / change);
    // tween the X position
    double x =
        m.getStartPos().getX() * ((end - time) / change)
            + m.getEndPos().getX() * ((time - start) / change);
    // tween the Y position
    double y =
        m.getStartPos().getY() * ((end - time) / change)
            + m.getEndPos().getY() * ((time - start) / change);
    // tween the WIDTH
    double w =
        m.getStartDim().getWidth() * ((end - time) / change)
            + m.getEndDim().getWidth() * ((time - start) / change);
    // tween the HEIGHT
    double h =
        m.getStartDim().getHeight() * ((end - time) / change)
            + m.getEndDim().getHeight() * ((time - start) / change);

    // if the position doesnt change then the tweening values should just be the start values:

    if (m.getStartPos().getX() == m.getEndPos().getX()) {
      x = m.getStartPos().getX();
    }

    if (m.getStartPos().getY() == m.getEndPos().getY()) {
      y = m.getStartPos().getY();
    }

    if (m.getStartDim().getWidth() == m.getEndDim().getWidth()) {
      w = m.getStartDim().getWidth();
    }

    if (m.getStartDim().getHeight() == m.getEndDim().getHeight()) {
      h = m.getStartDim().getHeight();
    }

    if (m.getStartColor().getR() == m.getEndColor().getR()) {
      r = m.getStartColor().getR();
    }

    if (m.getStartColor().getG() == m.getEndColor().getG()) {
      g = m.getStartColor().getG();
    }

    if (m.getStartColor().getB() == m.getEndColor().getB()) {
      b = m.getStartColor().getB();
    }

    newShape.move(x, y);
    newShape.scale(w, h);
    newShape.changeColor(r, g, b);

    return newShape;
  }
}
