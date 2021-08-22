package cs3500.animator.view;

import cs3500.animator.controller.IInteractiveController;
import cs3500.animator.controller.IViewListener;

import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JToolBar;
import javax.swing.WindowConstants;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.util.Objects;

/**
 * This view is similar to the Visual view, but contains extra functionality to give the user more
 * control. This view is able to take in information from the user regarding the change in fps,
 * toggling the pause of the animation, the looping of the animation, and restarting the animation.
 */
public class InteractiveView extends VisualView implements IInteractiveView, ActionListener {

  private String animationName;
  private boolean paused;
  private boolean loops;
  private IViewListener viewListener;

  // buttons and interactive stuff etc
  private JButton togglePauseButton;
  private JButton toggleLoopButton;
  private JTextField fpsTextField;
  private JLabel currentfps;

  /**
   * Constructor for InteractiveView, starts with the paused, loops, and restart value was false.
   * Constructor inherits from the visual view constructor which this class extends.
   * @param animationName The name of the animation that is shown as the window's name.
   */
  public InteractiveView(String animationName) {
    super(animationName);

    paused = false;
    loops = false;
  }

  /**
   * This method creates the window that the shapes and their motions will be drawn on. The method
   * contains the creation of multiple listeners and setting them up to enable user interaction.
   *
   * @param x The x position of the top left corner of the position on the screen that the window
   *     starts at.
   * @param y The y position of the top left corner of the position on the screen that the window *
   *     starts at.
   * @param width The total width of the display window.
   * @param height The total height of the display window.
   */
  @Override
  public void createWindow(int x, int y, int width, int height) {

    setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    super.drawPanel = new DrawingPanel();
    setSize(new java.awt.Dimension(width, height));
    this.setLocation(x, y);
    drawPanel.setPreferredSize(new java.awt.Dimension(width, height));

    this.setTitle(animationName);
    setVisible(true);

    // initialize the buttons with their names

    togglePauseButton = new JButton("Pause");

    toggleLoopButton = new JButton("Start Looping");

    JButton restartButton = new JButton("Restart Animation");
    fpsTextField = new JTextField(3);
    JButton setFpsButton = new JButton("Set FPS");
    currentfps = new JLabel(" Current Fps: " + super.fps);

    // set the action commands for the buttons

    togglePauseButton.setActionCommand("togglePause");
    toggleLoopButton.setActionCommand("toggleLoop");
    restartButton.setActionCommand("restart");
    setFpsButton.setActionCommand("setfps");

    // add action listeners for each button
    togglePauseButton.addActionListener(this);
    toggleLoopButton.addActionListener(this);
    restartButton.addActionListener(this);
    setFpsButton.addActionListener(this);

    // add the buttons etc to the panel view
    JToolBar toolbar = new JToolBar();
    toolbar.add(togglePauseButton);
    toolbar.add(toggleLoopButton);
    toolbar.add(restartButton);

    toolbar.add(setFpsButton);
    toolbar.add(fpsTextField);
    toolbar.add(currentfps);

    add(toolbar, BorderLayout.PAGE_START);
    add(drawPanel, BorderLayout.CENTER);

    pack();
    setVisible(true);
  }

  /**
   * This method takes in an action event and uses a switch statement in order to decide which
   * handle method should be called to respond to the action input.
   *
   * @param ae ActionEvent listener.
   * @throws IllegalArgumentException if the action event is not in the switch statement options.
   */
  @Override
  public void actionPerformed(ActionEvent ae) {
    switch (ae.getActionCommand()) {
      case "togglePause":
        this.viewListener.handleTogglePause();
        break;
      case "toggleLoop":
        this.viewListener.handleToggleLoop();
        break;
      case "restart":
        this.viewListener.handleRestart();
        break;
      case "setfps":
        try {
          this.viewListener.handleSetFps(Integer.parseInt(fpsTextField.getText()));
        } catch (Exception e) {
          System.out.println("Enter text!");
        }
        break;
      default:
        throw new IllegalArgumentException("Invalid action command");
    }
  }

  /**
   * Sets the FPS of this animation currently, even while running.
   *
   * @param fps The integer representing frames per second.
   */
  @Override
  public void setFps(int fps) {
    timer.setDelay(1000 / fps);
    currentfps.setText(" Current Fps: " + fps);
  }

  /**
   * This toggle the pause state of the animation, stopping it at the current frame if it is
   * running, or running it from the current frame if it is already paused.
   */
  @Override
  public void togglePause() {
    if (paused) {
      timer.start();
      paused = false;
      togglePauseButton.setText("Pause");
    } else {
      timer.stop();
      paused = true;
      togglePauseButton.setText("Unpause");
    }
  }

  /**
   * This toggles whether the animation loops back after its final tick and restarts from the
   * first tick.
   */
  @Override
  public void toggleLoop() {
    if (loops) {
      loops = false;
      toggleLoopButton.setText("Start Looping");
    } else {
      loops = true;
      toggleLoopButton.setText("Stop Looping");
    }
    timer.setActionCommand("loop");
  }

  /**
   * This restarts the animation from the first possible tick.
   */
  @Override
  public void restart() {
    timer.setActionCommand("restart");
  }

  /**
   * This sets the view listener of this view as the input controller. The controller knows how
   * to handle the events it listens and receives.
   *
   * @param controller  the controller.
   */
  @Override
  public void addListener(IInteractiveController controller) {
    Objects.requireNonNull(controller);
    this.viewListener = controller;
  }

  /**
   * Resets the focus of the window currently selected.
   */
  public void resetFocus() {
    this.setFocusable(true);
    this.requestFocus();
  }

  public void setAnimationName(String animationName) {
    this.animationName = animationName;
  }
}
