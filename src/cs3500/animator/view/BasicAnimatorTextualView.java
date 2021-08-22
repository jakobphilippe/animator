package cs3500.animator.view;

import cs3500.animator.model.motion.IMotion;
import cs3500.animator.model.shape.IShape;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Class to represent a basic textual view which is a textual representation of an animation. This
 * textual view shows the motions of each shape at each specific TICK interval in the animation,
 * and can be printed as plain text in the system out or a txt file.
 */
public class BasicAnimatorTextualView implements IAnimatorView {
  private int x;
  private int y;
  private int width;
  private int height;
  private String animationName;

  /**
   * Constructor for a BasicTextualView that takes in the necessary arguments to create one. The
   * textual view merely prints out these arguments since no physical canvas is created.
   *
   * @param animationName The name of the animation.
   */
  public BasicAnimatorTextualView(String animationName) {
    this.x = 0;
    this.y = 0;
    this.width = 0;
    this.height = 0;
    this.animationName = animationName;
  }

  /**
   * 'Draws' the complete list of motions as a textual representation. This method iterates through
   * all of the motions in the list and determines their start and end times, and the values of the
   * shape at these times. It shows the start and end TIMES as opposed to merely the ticks at which
   * animation was to be started at.
   *
   * @param motions The list of motions to be drawn.
   * @param fps The rate of frames per second that this animation will occur at.
   */
  @Override
  public void draw(List<IMotion> motions, List<IShape> shapes, int fps, int lastTick) {

    StringBuilder stringBuilder = new StringBuilder();

    stringBuilder
      .append("canvas")
      .append(" ")
      .append(this.x)
      .append(" ")
      .append(this.y)
      .append(" ")
      .append(this.width)
      .append(" ")
      .append(this.height)
      .append(" ")
      .append("\n");

    for (IShape s : shapes) {
      stringBuilder.append("shape ").append(s.getName()).append(" ").append(s.getType()).append(
          "\n");
    }

    // print the shapes name and type to preface the dietails
    for (IShape s : shapes) {

      Predicate<IMotion> streamsPredicate = m -> m.getShape().getName().equals(s.getName());
      List<IMotion> motionsForShape =
          motions.parallelStream().filter(streamsPredicate).collect(Collectors.toList());

      for (IMotion m : motionsForShape) {
        int startTime = m.getStart();
        int endTime = m.getEnd();

        stringBuilder
          .append("motion ")
          .append(s.getName())
          .append(" ")
          .append(startTime)
          .append(" ")
          .append((int) m.getStartPos().getX())
          .append(" ")
          .append((int) m.getStartPos().getY())
          .append(" ")
          .append((int) m.getStartDim().getWidth())
          .append(" ")
          .append((int) m.getStartDim().getHeight())
          .append(" ")
          .append((int) m.getStartColor().getR())
          .append(" ")
          .append((int) m.getStartColor().getG())
          .append(" ")
          .append((int) m.getStartColor().getB())
          .append(" ")
          .append(endTime)
          .append(" ")
          .append((int) m.getEndPos().getX())
          .append(" ")
          .append((int) m.getEndPos().getY())
          .append(" ")
          .append((int) m.getEndDim().getWidth())
          .append(" ")
          .append((int) m.getEndDim().getHeight())
          .append(" ")
          .append((int) m.getEndColor().getR())
          .append(" ")
          .append((int) m.getEndColor().getG())
          .append(" ")
          .append((int) m.getEndColor().getB())
          .append("\n");
      }
    }
    System.out.println(stringBuilder.toString());

    try {
      File file = new File(animationName);
      if (!file.createNewFile()) {
        throw new IllegalArgumentException("Textual view file already exists!");
      }
    } catch (IOException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }

    try {
      FileWriter writer = new FileWriter(animationName);
      writer.write(stringBuilder.toString());
      writer.close();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  @Override
  public void createWindow(int x, int y, int width, int height) {
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
  }
}
