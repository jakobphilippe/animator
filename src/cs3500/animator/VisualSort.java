package cs3500.animator;

import cs3500.animator.controller.BasicAnimatorController;
import cs3500.animator.controller.IAnimatorController;
import cs3500.animator.model.BasicAnimatorModel;
import cs3500.animator.model.IAnimatorModel;
import cs3500.animator.model.motion.IMotion;
import cs3500.animator.model.shape.IShape;
import cs3500.animator.view.Tweening;
import cs3500.animator.view.IAnimatorView;
import cs3500.animator.view.BasicAnimatorTextualView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Generates a textual representation of the selection sort algorithm. This is done by creating
 * multiple circles with different intensities of the color blue, and then sorting them in order.
 * Along the way, whenever a selection swap occurs, motions are added to visually represent this
 * swap.
 */
public class VisualSort {

  // distance between each circle
  static final int HORIZONTAL_DISTANCE_APART = 50;
  // height circles go up before being swapped
  static final int RAISE_HEIGHT = 40;
  // ticks it takes to raise circles before swap
  static final int RAISE_TIME = 10;
  // number of ticks per index the circle has to be moved to during swap
  static final int SWAP_SPEED = 10;
  // number of circles to sort
  static final int NUM_CIRCLES = 10;
  // radius of circles
  static final int CIRCLE_RADIUS = 30;

  /**
   * Main method for this selection view class that actually generates the file.
   * @param args Arguments for main, currently there are none.
   */
  public static void main(String[] args) {

    Random rand = new Random();

    BasicAnimatorModel.Builder builder = new BasicAnimatorModel.Builder();

    // Build shapes and set their init positions
    for (int i = 0; i < NUM_CIRCLES; i++) {
      int randomBlue = rand.nextInt(255);

      builder.declareShape("circle" + i, "ellipse");
      builder.addMotion("circle" + i,
          0,
          HORIZONTAL_DISTANCE_APART * i,
          50,
          CIRCLE_RADIUS,
          CIRCLE_RADIUS,
          0,
          0,
          randomBlue,
          0,
          HORIZONTAL_DISTANCE_APART * i,
          50,
          CIRCLE_RADIUS,
          CIRCLE_RADIUS,
          0,
          0,
          randomBlue);
    }

    IAnimatorModel model = builder.build();

    List<IMotion> motions = model.getMotions();
    List<IShape> shapes = new ArrayList<>();

    for (IMotion motion : motions) {
      shapes.add(Tweening.tween(motion, 0));
    }

    // Selection sort algo

    int i;
    int j;
    int min;
    int tick = 0;

    // One by one move boundary of unsorted subarray
    for (i = 0; i < shapes.size() - 1; i++) {
      // Find the minimum element in unsorted array
      min = i;
      for (j = i + 1; j < shapes.size(); j++) {
        if (shapes.get(j).getColor().getB() < shapes.get(min).getColor().getB()) {
          min = j;
        }
      }
      // Swap the found minimum element with the first element

      if (min != i) {
        tick = swapAnimation(shapes, builder, min, i, tick);
      }
    }


    builder.setBounds(500, 500, 500, 500);
    IAnimatorModel finalModel = builder.build();
    IAnimatorView view =
        new BasicAnimatorTextualView("visualsort" + ".txt");
    IAnimatorController controller =
        new BasicAnimatorController(finalModel, view, 0);
    controller.start();
  }

  private static int swapAnimation(
      List<IShape> shapes, BasicAnimatorModel.Builder builder, int min, int i, int tick) {

    int startTick = tick;

    IShape minShape = shapes.get(min);
    IShape maxShape = shapes.get(i);


    // both shapes get moved up // 10 ticks
    builder.addMotion(
        minShape.getName(),
        tick,
        (int) minShape.getPosition().getX(),
        (int) minShape.getPosition().getY(),
        CIRCLE_RADIUS,
        CIRCLE_RADIUS,
        0,
        0,
        (int) minShape.getColor().getB(),
        tick + RAISE_TIME,
        (int) minShape.getPosition().getX(),
        (int) minShape.getPosition().getY() - RAISE_HEIGHT,
        CIRCLE_RADIUS,
        CIRCLE_RADIUS,
        0,
        0,
        (int) minShape.getColor().getB());

    builder.addMotion(
        maxShape.getName(),
        tick,
        (int) maxShape.getPosition().getX(),
        (int) maxShape.getPosition().getY(),
        CIRCLE_RADIUS,
        CIRCLE_RADIUS,
        0,
        0,
        (int) maxShape.getColor().getB(),
        tick + RAISE_TIME,
        (int) maxShape.getPosition().getX(),
        (int) maxShape.getPosition().getY() - RAISE_HEIGHT,
        CIRCLE_RADIUS,
        CIRCLE_RADIUS,
        0,
        0,
        (int) maxShape.getColor().getB());

    maxShape.move(maxShape.getPosition().getX(), maxShape.getPosition().getY() - RAISE_HEIGHT);
    minShape.move(minShape.getPosition().getX(), minShape.getPosition().getY() - RAISE_HEIGHT);

    tick += RAISE_TIME ;

    // shapes swap X positions  /// difference * ticks

    int swapTick = tick + SWAP_SPEED * (min - i);

    // moving min shape to max shape position
    builder.addMotion(
        minShape.getName(),
        tick,
        (int) minShape.getPosition().getX(),
        (int) minShape.getPosition().getY(),
        CIRCLE_RADIUS,
        CIRCLE_RADIUS,
        0,
        0,
        (int) minShape.getColor().getB(),
        swapTick,
        (int) maxShape.getPosition().getX(),
        (int) maxShape.getPosition().getY(),
        CIRCLE_RADIUS,
        CIRCLE_RADIUS,
        0,
        0,
        (int) minShape.getColor().getB());


    builder.addMotion(
        maxShape.getName(),
        tick,
        (int) maxShape.getPosition().getX(),
        (int) maxShape.getPosition().getY(),
        CIRCLE_RADIUS,
        CIRCLE_RADIUS,
        0,
        0,
        (int) maxShape.getColor().getB(),
        swapTick,
        (int) minShape.getPosition().getX(),
        (int) minShape.getPosition().getY(),
        CIRCLE_RADIUS,
        CIRCLE_RADIUS,
        0,
        0,
        (int) maxShape.getColor().getB());

    double maxShapeX = maxShape.getPosition().getX();

    maxShape.move(minShape.getPosition().getX(), maxShape.getPosition().getY());
    minShape.move(maxShapeX, minShape.getPosition().getY());

    tick = swapTick;

    // both shapes move back down same Y distance // 10 ticks
    builder.addMotion(
        minShape.getName(),
        tick,
        (int) minShape.getPosition().getX(),
        (int) minShape.getPosition().getY(),
        CIRCLE_RADIUS,
        CIRCLE_RADIUS,
        0,
        0,
        (int) minShape.getColor().getB(),
        tick + RAISE_TIME,
        (int) minShape.getPosition().getX(),
        (int) minShape.getPosition().getY() + RAISE_HEIGHT,
        CIRCLE_RADIUS,
        CIRCLE_RADIUS,
        0,
        0,
        (int) minShape.getColor().getB());


    builder.addMotion(
        maxShape.getName(),
        tick,
        (int) maxShape.getPosition().getX(),
        (int) maxShape.getPosition().getY(),
        CIRCLE_RADIUS,
        CIRCLE_RADIUS,
        0,
        0,
        (int) maxShape.getColor().getB(),
        tick + RAISE_TIME,
        (int) maxShape.getPosition().getX(),
        (int) maxShape.getPosition().getY() + RAISE_HEIGHT,
        CIRCLE_RADIUS,
        CIRCLE_RADIUS,
        0,
        0,
        (int) maxShape.getColor().getB());

    maxShape.move(maxShape.getPosition().getX(), maxShape.getPosition().getY() + RAISE_HEIGHT);
    minShape.move(minShape.getPosition().getX(), minShape.getPosition().getY() + RAISE_HEIGHT);

    tick += RAISE_TIME;

    for (int s = 0; s < shapes.size(); s++) {
      if (s != min && s != i) {
        IShape curr = shapes.get(s);
        builder.addMotion(
            curr.getName(),
            startTick,
            (int) curr.getPosition().getX(),
            (int) curr.getPosition().getY(),
            CIRCLE_RADIUS,
            CIRCLE_RADIUS,
            0,
            0,
            (int) curr.getColor().getB(),
            tick,
            (int) curr.getPosition().getX(),
            (int) curr.getPosition().getY(),
            CIRCLE_RADIUS,
            CIRCLE_RADIUS,
            0,
            0,
            (int) curr.getColor().getB());
      }
    }
    Collections.swap(shapes, min, i);


    return tick;
  }
}
