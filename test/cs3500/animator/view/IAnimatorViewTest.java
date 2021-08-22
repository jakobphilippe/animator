package cs3500.animator.view;

import cs3500.animator.controller.BasicAnimatorController;
import cs3500.animator.controller.IAnimatorController;
import cs3500.animator.model.BasicAnimatorModel;
import cs3500.animator.model.IAnimatorModel;
import cs3500.animator.util.AnimationReader;
import org.junit.Before;
import org.junit.Test;
import java.io.File;
import java.io.FileReader;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.FileNotFoundException;

import static org.junit.Assert.assertEquals;

/** Tests for classes that use IAnimatorView. */
public class IAnimatorViewTest {
  private final BasicAnimatorModel.Builder builder = new BasicAnimatorModel.Builder();
  private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
  private IAnimatorController controller;
  private IAnimatorModel model;

  @Before
  public void setup() {
    System.setOut(new PrintStream(outContent));

    builder.setBounds(0, 0, 500, 550);
    builder.declareShape("r", "rectangle");
    builder.declareShape("e", "ellipse");
    builder.addMotion("r", 0, 0, 0, 1, 1, 0, 0, 0, 9, 10, 10, 10, 10, 10, 10, 10);
    builder.addMotion("e", 0, 0, 0, 1, 1, 0, 0, 0, 9, 10, 10, 10, 10, 10, 10, 10);
    model = builder.build();
  }

  @Test
  public void testEmptyModelTextualView() {
    BasicAnimatorModel.Builder build = new BasicAnimatorModel.Builder();
    IAnimatorModel model = build.build();
    controller =
      new BasicAnimatorController(
        model, new TextualView(System.currentTimeMillis() + ".txt"), 60);

    assertEquals("", outContent.toString());
  }

  @Test
  public void testEmptyModelSVGView() {
    BasicAnimatorModel.Builder build = new BasicAnimatorModel.Builder();
    IAnimatorModel model = build.build();
    controller =
      new BasicAnimatorController(
        model, new SVGView(System.currentTimeMillis() + ".svg"), 60);

    assertEquals("", outContent.toString());
  }

  @Test
  public void testEmptyModelVisualView() {
    BasicAnimatorModel.Builder build = new BasicAnimatorModel.Builder();
    IAnimatorModel model = build.build();
    controller =
      new BasicAnimatorController(
        model, new VisualView( "anim"), 60);

    assertEquals("", outContent.toString());
  }

  @Test
  public void testTextualView() {
    controller =
      new BasicAnimatorController(
        model, new TextualView( System.currentTimeMillis() + ".txt"), 60);
    controller.start();
    assertEquals("canvas 0 0 500 550 \n"
        + "shape r rectangle\n"
        + "0 0.0 0.0 1.0 1.0 0.0 0.0 0.0 0.15 10.0 10.0 10.0 10.0 10.0 10.0 10.0\n"
        + "shape e ellipse\n"
        + "0 0.0 0.0 1.0 1.0 0.0 0.0 0.0 0.15 10.0 10.0 10.0 10.0 10.0 10.0 10.0\n"
        + "\n", outContent.toString());
  }

  @Test
  public void testSvgView() {
    controller =
      new BasicAnimatorController(
        model, new SVGView(System.currentTimeMillis() + ".txt"), 60);
    controller.start();
    assertEquals("<?xml version=\"1.0\" standalone=\"no\"?>\n"
        + "<!DOCTYPE svg PUBLIC \"-//W3C//DTD SVG 1.1//EN\" \n"
        + "  \"http://www.w3.org/Graphics/SVG/1.1/DTD/svg11.dtd\"><svg width=\"500\" "
        + "height=\"550\" version=\"1.1\"\n"
        + " xmlns=\"http://www.w3.org/2000/svg\"><rect id=\"r\" x=\"0\" y=\"0\" width=\"0\" "
        + "height=\"0\" fill=\"rgb(0,0,0)\"\n"
        + "><animate attributeName=\"x\" attributeType=\"XML\" begin=\"0.0s\" dur=\"0.15s\" "
        + "fill=\"freeze\" from=\"0.0\" to=\"10.0 \"/>\n"
        + "<animate attributeName=\"y\" attributeType=\"XML\" begin=\"0.0s\" dur=\"0.15s\" "
        + "fill=\"freeze\" from=\"0.0\" to=\"10.0 \"/>\n"
        + "<animate attributeName=\"width\" attributeType=\"XML\" begin=\"0.0s\" dur=\"0"
        + ".15s\" fill=\"freeze\" from=\"1.0\" to=\"10.0 \"/>\n"
        + "<animate attributeName=\"height\" attributeType=\"XML\" begin=\"0.0s\" dur=\"0"
        + ".15s\" fill=\"freeze\" from=\"1.0\" to=\"10.0 \"/>\n"
        + "<animate attributeName=\"fill\" attributeType=\"CSS\"  from=\"rgb(0.0, 0.0, 0.0)"
        + "\"  to=\"rgb(10.0, 10.0, 10.0)\" begin=\"0.0s\" dur=\"0.15s\" fill=\"freeze\" />\n"
        + "</rect>\n"
        + "<ellipse id=\"e\" cx=\"0\" cy=\"0\" rx=\"0\" ry=\"0\" fill=\"rgb(0,0,0)\"\n"
        + "><animate attributeName=\"cx\" attributeType=\"XML\" begin=\"0.0s\" dur=\"0.15s\""
        + " fill=\"freeze\" from=\"0.0\" to=\"10.0 \"/>\n"
        + "<animate attributeName=\"cy\" attributeType=\"XML\" begin=\"0.0s\" dur=\"0.15s\" "
        + "fill=\"freeze\" from=\"0.0\" to=\"10.0 \"/>\n"
        + "<animate attributeName=\"rx\" attributeType=\"XML\" begin=\"0.0s\" dur=\"0.15s\" "
        + "fill=\"freeze\" from=\"0.5\" to=\"5.0 \"/>\n"
        + "<animate attributeName=\"ry\" attributeType=\"XML\" begin=\"0.0s\" dur=\"0.15s\" "
        + "fill=\"freeze\" from=\"0.5\" to=\"5.0 \"/>\n"
        + "<animate attributeName=\"fill\" attributeType=\"CSS\"  from=\"rgb(0.0, 0.0, 0.0)"
        + "\"  to=\"rgb(10.0, 10.0, 10.0)\" begin=\"0.0s\" dur=\"0.15s\" fill=\"freeze\" />\n"
        + "</ellipse>\n"
        + "</svg>\n", outContent.toString());
  }

  @Test
  public void testTextualViewWithSmallDemo() {

    // create builder and set model equal to this builder
    BasicAnimatorModel.Builder builder = new BasicAnimatorModel.Builder();
    IAnimatorModel model = builder.build();

    // create animationreader object to be used with the builder to add animation data to basicanim
    AnimationReader animationReader = new AnimationReader();

    // try to parse the input file in order to add its data to the IAnimatorModel
    try {
      model =
        AnimationReader.parseFile(
          new FileReader(new File("smalldemo.txt")), BasicAnimatorModel.builder());
    } catch (FileNotFoundException e) {
      e.printStackTrace();
      throw new IllegalArgumentException(
        "Input file not found, current directory is: " + System.getProperty("user.dir"));
    }

    controller =
      new BasicAnimatorController(
        model,
        new TextualView(System.currentTimeMillis() + ".txt"),
        60);
    controller.start();

    assertEquals("canvas 200 70 360 360 \n"
        + "shape R rectangle\n"
        + "0.02 200.0 200.0 50.0 100.0 255.0 0.0 0.0 "
        + "0.17 200.0 200.0 50.0 100.0 255.0 0.0 0.0\n"
        + "0.17 200.0 200.0 50.0 100.0 255.0 0.0 0.0 "
        + "0.83 300.0 300.0 50.0 100.0 255.0 0.0 0.0\n"
        + "0.83 300.0 300.0 50.0 100.0 255.0 0.0 0.0 "
        + "0.85 300.0 300.0 50.0 100.0 255.0 0.0 0.0\n"
        + "0.85 300.0 300.0 50.0 100.0 255.0 0.0 0.0 "
        + "1.17 300.0 300.0 25.0 100.0 255.0 0.0 0.0\n"
        + "1.17 300.0 300.0 25.0 100.0 255.0 0.0 0.0 "
        + "1.67 200.0 200.0 25.0 100.0 255.0 0.0 0.0\n"
        + "shape C ellipse\n"
        + "0.1 440.0 70.0 120.0 60.0 0.0 0.0 255.0 "
        + "0.33 440.0 70.0 120.0 60.0 0.0 0.0 255.0\n"
        + "0.33 440.0 70.0 120.0 60.0 0.0 0.0 255.0 "
        + "0.83 440.0 250.0 120.0 60.0 0.0 0.0 255.0\n"
        + "0.83 440.0 250.0 120.0 60.0 0.0 0.0 255.0 "
        + "1.17 440.0 370.0 120.0 60.0 0.0 170.0 85.0\n"
        + "1.17 440.0 370.0 120.0 60.0 0.0 170.0 85.0 "
        + "1.33 440.0 370.0 120.0 60.0 0.0 255.0 0.0\n"
        + "1.33 440.0 370.0 120.0 60.0 0.0 255.0 0.0 "
        + "1.67 440.0 370.0 120.0 60.0 0.0 255.0 0.0\n"
        + "\n", outContent.toString());
  }

  @Test
  public void testSVGViewWithSmallDemo() {

    // create builder and set model equal to this builder
    BasicAnimatorModel.Builder builder = new BasicAnimatorModel.Builder();
    IAnimatorModel model = builder.build();

    // create animationreader object to be used with the builder to add animation data to basicanim
    AnimationReader animationReader = new AnimationReader();

    // try to parse the input file in order to add its data to the IAnimatorModel
    try {
      model =
        AnimationReader.parseFile(
          new FileReader(new File("smalldemo.txt")), BasicAnimatorModel.builder());
    } catch (FileNotFoundException e) {
      e.printStackTrace();
      throw new IllegalArgumentException(
        "Input file not found, current directory is: " + System.getProperty("user.dir"));
    }

    controller =
      new BasicAnimatorController(
        model,
        new SVGView(System.currentTimeMillis() + ".txt"), 60);
    controller.start();

    assertEquals("<?xml version=\"1.0\" standalone=\"no\"?>\n"
        + "<!DOCTYPE svg PUBLIC \"-//W3C//DTD SVG 1.1//EN\" \n"
        + "  \"http://www.w3.org/Graphics/SVG/1.1/DTD/svg11.dtd\">"
        + "<svg width=\"360\" height=\"360\" version=\"1.1\"\n"
        + " xmlns=\"http://www.w3.org/2000/svg\"><rect id=\"R\" "
        + "x=\"0\" y=\"0\" width=\"0\" height=\"0\" fill=\"rgb(0,0,0)\"\n"
        + "><animate attributeName=\"x\" attributeType=\"XML\" "
        + "begin=\"0.016666668s\" dur=\"0.15s\" fill=\"freeze\" from=\"200.0\" to=\"200.0 \"/>\n"
        + "<animate attributeName=\"y\" attributeType=\"XML\" "
        + "begin=\"0.016666668s\" dur=\"0.15s\" fill=\"freeze\" from=\"200.0\" to=\"200.0 \"/>\n"
        + "<animate attributeName=\"width\" attributeType=\"XML\" "
        + "begin=\"0.016666668s\" dur=\"0.15s\" fill=\"freeze\" from=\"50.0\" to=\"50.0 \"/>\n"
        + "<animate attributeName=\"height\" attributeType=\"XML\" "
        + "begin=\"0.016666668s\" dur=\"0.15s\" fill=\"freeze\" from=\"100.0\" to=\"100.0 \"/>\n"
        + "<animate attributeName=\"fill\" attributeType=\"CSS\"  from=\"rgb(255.0, 0.0, 0.0)"
        + "\"  "
        + "to=\"rgb(255.0, 0.0, 0.0)\" begin=\"0.016666668s\" dur=\"0.15s\" fill=\"freeze\" />\n"
        + "<animate attributeName=\"x\" attributeType=\"XML\" "
        + "begin=\"0.16666667s\" dur=\"0.6666667s\" fill=\"freeze\" "
        + "from=\"200.0\" to=\"300.0 \"/>\n"
        + "<animate attributeName=\"y\" attributeType=\"XML\" "
        + "begin=\"0.16666667s\" dur=\"0.6666667s\" fill=\"freeze\" "
        + "from=\"200.0\" to=\"300.0 \"/>\n"
        + "<animate attributeName=\"width\" attributeType=\"XML\" "
        + "begin=\"0.16666667s\" dur=\"0.6666667s\" fill=\"freeze\" from=\"50.0\" to=\"50.0 \"/>\n"
        + "<animate attributeName=\"height\" attributeType=\"XML\" "
        + "begin=\"0.16666667s\" dur=\"0.6666667s\" fill=\"freeze\" "
        + "from=\"100.0\" to=\"100.0 \"/>\n"
        + "<animate attributeName=\"fill\" attributeType=\"CSS\"  "
        + "from=\"rgb(255.0, 0.0, 0.0)\"  "
        + "to=\"rgb(255.0, 0.0, 0.0)\" begin=\"0.16666667s\" "
        + "dur=\"0.6666667s\" fill=\"freeze\" />\n"
        + "<animate attributeName=\"x\" attributeType=\"XML\" "
        + "begin=\"0.8333333s\" dur=\"0.016666668s\" fill=\"freeze\" "
        + "from=\"300.0\" to=\"300.0 \"/>\n"
        + "<animate attributeName=\"y\" attributeType=\"XML\" "
        + "begin=\"0.8333333s\" dur=\"0.016666668s\" fill=\"freeze\" "
        + "from=\"300.0\" to=\"300.0 \"/>\n"
        + "<animate attributeName=\"width\" attributeType=\"XML\" "
        + "begin=\"0.8333333s\" dur=\"0.016666668s\" fill=\"freeze\" "
        + "from=\"50.0\" to=\"50.0 \"/>\n"
        + "<animate attributeName=\"height\" attributeType=\"XML\" "
        + "begin=\"0.8333333s\" dur=\"0.016666668s\" fill=\"freeze\" "
        + "from=\"100.0\" to=\"100.0 \"/>\n"
        + "<animate attributeName=\"fill\" attributeType=\"CSS\"  "
        + "from=\"rgb(255.0, 0.0, 0.0)\"  "
        + "to=\"rgb(255.0, 0.0, 0.0)\" begin=\"0.8333333s\" "
        + "dur=\"0.016666668s\" fill=\"freeze\" />\n"
        + "<animate attributeName=\"x\" attributeType=\"XML\" "
        + "begin=\"0.85s\" dur=\"0.31666666s\" fill=\"freeze\" from=\"300.0\" to=\"300.0 \"/>\n"
        + "<animate attributeName=\"y\" attributeType=\"XML\" "
        + "begin=\"0.85s\" dur=\"0.31666666s\" fill=\"freeze\" from=\"300.0\" to=\"300.0 \"/>\n"
        + "<animate attributeName=\"width\" attributeType=\"XML\" "
        + "begin=\"0.85s\" dur=\"0.31666666s\" fill=\"freeze\" from=\"50.0\" to=\"25.0 \"/>\n"
        + "<animate attributeName=\"height\" attributeType=\"XML\" "
        + "begin=\"0.85s\" dur=\"0.31666666s\" fill=\"freeze\" from=\"100.0\" to=\"100.0 \"/>\n"
        + "<animate attributeName=\"fill\" attributeType=\"CSS\"  from=\"rgb(255.0, 0.0, 0.0)\"  "
        + "to=\"rgb(255.0, 0.0, 0.0)\" begin=\"0.85s\" dur=\"0.31666666s\" fill=\"freeze\" />\n"
        + "<animate attributeName=\"x\" attributeType=\"XML\" "
        + "begin=\"1.1666666s\" dur=\"0.5s\" fill=\"freeze\" from=\"300.0\" to=\"200.0 \"/>\n"
        + "<animate attributeName=\"y\" attributeType=\"XML\" "
        + "begin=\"1.1666666s\" dur=\"0.5s\" fill=\"freeze\" from=\"300.0\" to=\"200.0 \"/>\n"
        + "<animate attributeName=\"width\" attributeType=\"XML\" "
        + "begin=\"1.1666666s\" dur=\"0.5s\" fill=\"freeze\" from=\"25.0\" to=\"25.0 \"/>\n"
        + "<animate attributeName=\"height\" attributeType=\"XML\" "
        + "begin=\"1.1666666s\" dur=\"0.5s\" fill=\"freeze\" from=\"100.0\" to=\"100.0 \"/>\n"
        + "<animate attributeName=\"fill\" attributeType=\"CSS\"  "
        + "from=\"rgb(255.0, 0.0, 0.0)\"  to=\"rgb(255.0, 0.0, 0.0)\" begin=\"1.1666666s\" "
        + "dur=\"0.5s\" fill=\"freeze\" />\n"
        + "</rect>\n"
        + "<ellipse id=\"C\" cx=\"0\" cy=\"0\" rx=\"0\" ry=\"0\" fill=\"rgb(0,0,0)\"\n"
        + "><animate attributeName=\"cx\" attributeType=\"XML\" "
        + "begin=\"0.1s\" dur=\"0.23333333s\" fill=\"freeze\" from=\"440.0\" to=\"440.0 \"/>\n"
        + "<animate attributeName=\"cy\" attributeType=\"XML\" "
        + "begin=\"0.1s\" dur=\"0.23333333s\" fill=\"freeze\" from=\"70.0\" to=\"70.0 \"/>\n"
        + "<animate attributeName=\"rx\" attributeType=\"XML\" "
        + "begin=\"0.1s\" dur=\"0.23333333s\" fill=\"freeze\" from=\"60.0\" to=\"60.0 \"/>\n"
        + "<animate attributeName=\"ry\" attributeType=\"XML\" "
        + "begin=\"0.1s\" dur=\"0.23333333s\" fill=\"freeze\" from=\"30.0\" to=\"30.0 \"/>\n"
        + "<animate attributeName=\"fill\" attributeType=\"CSS\"  from=\"rgb(0.0, 0.0, 255.0)"
        + "\"  "
        + "to=\"rgb(0.0, 0.0, 255.0)\" begin=\"0.1s\" dur=\"0.23333333s\" fill=\"freeze\" />\n"
        + "<animate attributeName=\"cx\" attributeType=\"XML\" "
        + "begin=\"0.33333334s\" dur=\"0.5s\" fill=\"freeze\" from=\"440.0\" to=\"440.0 \"/>\n"
        + "<animate attributeName=\"cy\" attributeType=\"XML\" "
        + "begin=\"0.33333334s\" dur=\"0.5s\" fill=\"freeze\" from=\"70.0\" to=\"250.0 \"/>\n"
        + "<animate attributeName=\"rx\" attributeType=\"XML\" "
        + "begin=\"0.33333334s\" dur=\"0.5s\" fill=\"freeze\" from=\"60.0\" to=\"60.0 \"/>\n"
        + "<animate attributeName=\"ry\" attributeType=\"XML\" "
        + "begin=\"0.33333334s\" dur=\"0.5s\" fill=\"freeze\" from=\"30.0\" to=\"30.0 \"/>\n"
        + "<animate attributeName=\"fill\" attributeType=\"CSS\"  from=\"rgb(0.0, 0.0, 255.0)"
        + "\"  "
        + "to=\"rgb(0.0, 0.0, 255.0)\" begin=\"0.33333334s\" dur=\"0.5s\" fill=\"freeze\" />\n"
        + "<animate attributeName=\"cx\" attributeType=\"XML\" "
        + "begin=\"0.8333333s\" dur=\"0.33333334s\" fill=\"freeze\" from=\"440.0\" "
        + "to=\"440.0 \"/>\n"
        + "<animate attributeName=\"cy\" attributeType=\"XML\" "
        + "begin=\"0.8333333s\" dur=\"0.33333334s\" fill=\"freeze\" from=\"250.0\" "
        + "to=\"370.0 \"/>\n"
        + "<animate attributeName=\"rx\" attributeType=\"XML\" "
        + "begin=\"0.8333333s\" dur=\"0.33333334s\" fill=\"freeze\" from=\"60.0\" "
        + "to=\"60.0 \"/>\n"
        + "<animate attributeName=\"ry\" attributeType=\"XML\" "
        + "begin=\"0.8333333s\" dur=\"0.33333334s\" fill=\"freeze\" from=\"30.0\" "
        + "to=\"30.0 \"/>\n"
        + "<animate attributeName=\"fill\" attributeType=\"CSS\"  "
        + "from=\"rgb(0.0, 0.0, 255.0)\"  to=\"rgb(0.0, 170.0, 85.0)\" "
        + "begin=\"0.8333333s\" dur=\"0.33333334s\" fill=\"freeze\" />\n"
        + "<animate attributeName=\"cx\" attributeType=\"XML\" "
        + "begin=\"1.1666666s\" dur=\"0.16666667s\" fill=\"freeze\" "
        + "from=\"440.0\" to=\"440.0 \"/>\n"
        + "<animate attributeName=\"cy\" attributeType=\"XML\" "
        + "begin=\"1.1666666s\" dur=\"0.16666667s\" fill=\"freeze\" "
        + "from=\"370.0\" to=\"370.0 \"/>\n"
        + "<animate attributeName=\"rx\" attributeType=\"XML\" "
        + "begin=\"1.1666666s\" dur=\"0.16666667s\" fill=\"freeze\" from=\"60.0\" to=\"60.0 \"/>\n"
        + "<animate attributeName=\"ry\" attributeType=\"XML\" "
        + "begin=\"1.1666666s\" dur=\"0.16666667s\" fill=\"freeze\" from=\"30.0\" to=\"30.0 \"/>\n"
        + "<animate attributeName=\"fill\" attributeType=\"CSS\"  from=\"rgb(0.0, 170.0, 85"
        + ".0)\"  "
        + "to=\"rgb(0.0, 255.0, 0.0)\" begin=\"1.1666666s\" dur=\"0.16666667s\" "
        + "fill=\"freeze\" />\n"
        + "<animate attributeName=\"cx\" attributeType=\"XML\" "
        + "begin=\"1.3333334s\" dur=\"0.33333334s\" fill=\"freeze\" from=\"440.0\" "
        + "to=\"440.0 \"/>\n"
        + "<animate attributeName=\"cy\" attributeType=\"XML\" "
        + "begin=\"1.3333334s\" dur=\"0.33333334s\" fill=\"freeze\" from=\"370.0\" "
        + "to=\"370.0 \"/>\n"
        + "<animate attributeName=\"rx\" attributeType=\"XML\" "
        + "begin=\"1.3333334s\" dur=\"0.33333334s\" fill=\"freeze\" from=\"60.0\" "
        + "to=\"60.0 \"/>\n"
        + "<animate attributeName=\"ry\" attributeType=\"XML\" "
        + "begin=\"1.3333334s\" dur=\"0.33333334s\" fill=\"freeze\" from=\"30.0\" to=\"30.0 \"/>\n"
        + "<animate attributeName=\"fill\" attributeType=\"CSS\"  from=\"rgb(0.0, 255.0, 0.0)"
        + "\"  "
        + "to=\"rgb(0.0, 255.0, 0.0)\" begin=\"1.3333334s\" dur=\"0.33333334s\" "
        + "fill=\"freeze\" />\n"
        + "</ellipse>\n"
        + "</svg>\n", outContent.toString());
  }
}
