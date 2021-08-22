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
 * Class to represent an SVG view, a form of animations in HTML format that can be run on many
 * internet browsers. The methods in this class are used to generate an Appendable object of this
 * SVG format.
 */
public class SVGView implements IAnimatorView {
  private int width;
  private int height;
  private final String fileName;

  /**
   * Main constructor for the SVG view.
   *
   * @param fileName The name of the output file.
   */
  public SVGView(String fileName) {
    this.width = 0;
    this.height = 0;
    this.fileName = fileName;
  }

  /**
   * The primary method used to generate this HTML SVG formatted view Appendable. The method
   * iterated through all of the motions and uses the data to translate to an SVG format.
   *
   * @param motions The list of motions to be drawn.
   * @param fps The rate of frames per second that this animation will occur at.
   */
  @Override
  public void draw(List<IMotion> motions, List<IShape> shapes, int fps, int lastTick) {
    StringBuilder stringBuilder = new StringBuilder();

    // HTML HEADING
    stringBuilder.append(
        "<?xml version=\"1.0\" standalone=\"no\"?>\n"
            + "<!DOCTYPE svg PUBLIC \"-//W3C//DTD SVG 1.1//EN\" \n"
            + "  \"http://www.w3.org/Graphics/SVG/1.1/DTD/svg11.dtd\">");

    stringBuilder
        .append("<svg width=\"")
        .append(width)
        .append("\" height=\"")
        .append(height)
        .append("\" version=\"1.1\"\n")
        .append(" xmlns=\"http://www.w3.org/2000/svg\">");

    for (IShape s : shapes) {

      stringBuilder
          .append("<")
          .append(s.getSvgType())
          .append(" id=\"")
          .append(s.getName())
          .append("\" ")
          .append(s.getSvgX())
          .append("=\"0\" ")
          .append(s.getSvgY())
          .append("=\"0\" ")
          .append(s.getSvgW())
          .append("=\"0\" ")
          .append(s.getSvgH())
          .append("=\"0\" fill")
          .append("=\"rgb(0,0,0)\"\n>");

      Predicate<IMotion> streamsPredicate = mo -> mo.getShape().getName().equals(s.getName());
      List<IMotion> motionsForShape =
          motions.parallelStream().filter(streamsPredicate).collect(Collectors.toList());

      for (IMotion m : motionsForShape) {
        float dur = (m.getEnd() - m.getStart()) / (float) fps;
        float start = m.getStart() / (float) fps;
        stringBuilder.append(
            "<animate attributeName=\""
                + s.getSvgX()
                + "\" attributeType=\"XML\" "
                + "begin=\""
                + start
                + "s\" dur=\""
                + dur
                + "s\" fill=\"freeze"
                + "\" from=\""
                + m.getStartPos().getX()
                + "\" to=\""
                + m.getEndPos().getX()
                + " \"/>\n");

        stringBuilder.append(
            "<animate attributeName=\""
                + s.getSvgY()
                + "\" attributeType=\"XML\" "
                + "begin=\""
                + start
                + "s\" dur=\""
                + dur
                + "s\" fill=\"freeze"
                + "\" from=\""
                + m.getStartPos().getY()
                + "\" to=\""
                + m.getEndPos().getY()
                + " \"/>\n");

        double startWidth = 0;
        double startHeight = 0;
        double endWidth = 0;
        double endHeight = 0;

        if (s.getSvgType().equals("rect")) {
          startWidth = m.getStartDim().getWidth();
          startHeight = m.getStartDim().getHeight();
          endWidth = m.getEndDim().getWidth();
          endHeight = m.getEndDim().getHeight();
        } else if (s.getSvgType().equals("ellipse")) {
          startWidth = m.getStartDim().getWidth() / 2;
          startHeight = m.getStartDim().getHeight() / 2;
          endWidth = m.getEndDim().getWidth() / 2;
          endHeight = m.getEndDim().getHeight() / 2;
        }

        stringBuilder.append(
            "<animate attributeName=\""
                + s.getSvgW()
                + "\" attributeType=\"XML\" "
                + "begin=\""
                + start
                + "s\" dur=\""
                + dur
                + "s\" fill=\"freeze"
                + "\" from=\""
                + startWidth
                + "\" to=\""
                + endWidth
                + " \"/>\n");

        stringBuilder.append(
            "<animate attributeName=\""
                + s.getSvgH()
                + "\" attributeType=\"XML\" "
                + "begin=\""
                + start
                + "s\" dur=\""
                + dur
                + "s\" fill=\"freeze"
                + "\" from=\""
                + startHeight
                + "\" to=\""
                + endHeight
                + " \"/>\n");

        String rgb =
            " from=\"rgb("
                + m.getStartColor().getR()
                + ", "
                + m.getStartColor().getG()
                + ", "
                + m.getStartColor().getB()
                + ")\" "
                + " to=\"rgb("
                + m.getEndColor().getR()
                + ", "
                + m.getEndColor().getG()
                + ", "
                + m.getEndColor().getB()
                + ")\"";

        stringBuilder.append(
            "<animate attributeName=\"fill\" attributeType=\"CSS\" "
                + rgb
                + " begin=\""
                + start
                + "s\" dur=\""
                + dur
                + "s\" fill=\"freeze\" />\n");
      }
      stringBuilder.append("</" + s.getSvgType() + ">\n");
    }
    stringBuilder.append("</svg>");

    System.out.println(stringBuilder);

    try {
      File file = new File(fileName);
      if (!file.createNewFile()) {
        throw new IllegalArgumentException("Textual view file already exists!");
      }
    } catch (IOException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }

    try {
      FileWriter writer = new FileWriter(fileName);
      writer.write(stringBuilder.toString());
      writer.close();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  @Override
  public void createWindow(int x, int y, int width, int height) {
    this.width = width;
    this.height = height;
  }
}
