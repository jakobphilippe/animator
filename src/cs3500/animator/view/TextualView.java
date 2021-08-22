package cs3500.animator.view;

import cs3500.animator.model.motion.IMotion;
import cs3500.animator.model.shape.IShape;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Class to represent a textualView which is a textual representation of an animation. This textual
 * view shows the motions of each shape at each specific TIME interval in the animation, and can be
 * printed as plain text in the system out or a txt file.
 */
public class TextualView implements IAnimatorView {
  private int x;
  private int y;
  private int width;
  private int height;
  private final String animationName;

  /**
   * Constructor for a textualView that takes in the necessary arguments to create one. The textual
   * view merely prints out these arguments since no physical canvas is created.
   *
   * @param animationName The name of the animation.
   */
  public TextualView(String animationName) {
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
        .append(x)
        .append(" ")
        .append(y)
        .append(" ")
        .append(width)
        .append(" ")
        .append(height)
        .append(" ")
        .append("\n");

    // print the shapes name and type to preface the dietails
    for (IShape s : shapes) {
      stringBuilder
          .append("shape ")
          .append(s.getName())
          .append(" ")
          .append(s.getType().toString())
          .append("\n");

      Predicate<IMotion> streamsPredicate = m -> m.getShape().getName().equals(s.getName());
      List<IMotion> motionsForShape =
          new ArrayList<>(
              motions.parallelStream().filter(streamsPredicate).collect(Collectors.toList()));

      for (IMotion m : motionsForShape) {
        DecimalFormat twoDForm = new DecimalFormat("#.##");
        String startTime = twoDForm.format((float) m.getStart() / fps);
        String endTime = twoDForm.format(((float) m.getEnd()) / fps);

        stringBuilder
            .append(startTime)
            .append(" ")
            .append(m.getStartPos().toString())
            .append(" ")
            .append(m.getStartDim().toString())
            .append(" ")
            .append(m.getStartColor().toString())
            .append(" ")
            .append(endTime)
            .append(" ")
            .append(m.getEndPos().toString())
            .append(" ")
            .append(m.getEndDim().toString())
            .append(" ")
            .append(m.getEndColor().toString())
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
