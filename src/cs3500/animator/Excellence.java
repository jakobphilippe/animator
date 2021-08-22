package cs3500.animator;

import cs3500.animator.controller.BasicAnimatorController;
import cs3500.animator.controller.BasicInteractiveController;
import cs3500.animator.controller.IAnimatorController;
import cs3500.animator.controller.IInteractiveController;
import cs3500.animator.model.BasicAnimatorModel;
import cs3500.animator.model.BasicAnimatorModel.Builder;
import cs3500.animator.model.IAnimatorModel;
import cs3500.animator.util.AnimationReader;
import cs3500.animator.view.AnimatorViewCreator;
import cs3500.animator.view.IAnimatorView;
import cs3500.animator.view.IInteractiveView;
import cs3500.animator.view.InteractiveView;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

/** The main class which holds the main method to be used to run the program. */
public final class Excellence {

  /**
   * This is the main method to run the animation. Takes in command line args that select the speed,
   * output file, input file, and type of view for the animation.
   */
  public static void main(String[] args) {

    // -speed |  integer ticks per second -> any integer greater than 0
    // OPTIONAL
    int ticksPerSec = 1;

    // -out   |  where output show go
    // OPTIONAL
    // default value is system.out
    String outputFile = "system.out";

    // -view  |  the type of view  -> "text" "visual" "svg"
    // MANDATORY
    String viewType = null;

    // -in    |  name of animation file
    // MANDATORY
    String inputFile = null;

    int numArgs = args.length;

    // args must come in pairs of 2 so total args is even
    if (numArgs % 2 != 0) {
      JOptionPane.showMessageDialog(
          new JFrame("Error"),
          "Please enter args in pairs: " + "the total number of args should be even.",
          "Error",
          JOptionPane.ERROR_MESSAGE);
      return;
    }

    // set up the program correctly with this array of arguments
    for (int argIndex = 0; argIndex < numArgs; argIndex = argIndex + 2) {
      switch (args[argIndex]) {
        case "-view":
          viewType = args[argIndex + 1];
          break;

        case "-in":
          inputFile = args[argIndex + 1];
          break;

        case "-out":
          outputFile = args[argIndex + 1];
          break;

        case "-speed":
          ticksPerSec = Integer.parseInt(args[argIndex + 1]);
          break;

        default:
          JOptionPane.showMessageDialog(
              new JFrame("Error"),
              "One of the main args did not match" + " -view, -in, -out, or -speed",
              "Error",
              JOptionPane.ERROR_MESSAGE);
          return;
      }
    }

    // make sure at least 1 view and in are selected
    if (viewType == null || inputFile == null) {
      JOptionPane.showMessageDialog(
          new JFrame("Error"),
          "Must specify a -view and -in to run program.",
          "Error",
          JOptionPane.ERROR_MESSAGE);
      return;
    }

    // make sure ticks is positive
    if (ticksPerSec < 0) {
      JOptionPane.showMessageDialog(
          new JFrame("Error"),
          "Ticks per second cannot be negative.",
          "Error",
          JOptionPane.ERROR_MESSAGE);
      return;
    }

    // create builder and set model equal to this builder
    Builder builder = new Builder();
    IAnimatorModel model = builder.build();

    // create animationreader object to be used with the builder to add animation data to basicanim
    AnimationReader animationReader = new AnimationReader();

    // try to parse the input file in order to add its data to the IAnimatorModel
    try {
      model =
          AnimationReader.parseFile(
              new FileReader(new File(inputFile)), BasicAnimatorModel.builder());
    } catch (FileNotFoundException e) {
      e.printStackTrace();
      throw new IllegalArgumentException(
          "Input file not found, current directory is: " + System.getProperty("user.dir"));
    }



    // create a controller with the respective model and view
    if (viewType.equals("interactive")) {

      IInteractiveView view = new InteractiveView(outputFile);
      IInteractiveController controller = new BasicInteractiveController(model,view,ticksPerSec);
      controller.start();
    } else {
      // use the view creator to create a view of the correct type with th e model passed into it
      AnimatorViewCreator viewCreator = new AnimatorViewCreator(outputFile);
      IAnimatorView view = viewCreator.create(viewType);
      IAnimatorController controller = new BasicAnimatorController(model, view, ticksPerSec);
      controller.start();
    }

  }

}
