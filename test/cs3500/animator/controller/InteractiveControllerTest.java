package cs3500.animator.controller;

import cs3500.animator.BasicInteractiveControllerMock;
import cs3500.animator.InteractiveViewMock;
import cs3500.animator.model.BasicAnimatorModel;
import cs3500.animator.model.IAnimatorModel;
import cs3500.animator.view.IInteractiveView;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.assertEquals;

/** Test class for the controller that affects the interactive view. */
public class InteractiveControllerTest {
  private final IInteractiveView mockView = new InteractiveViewMock("test");
  private IInteractiveController mockController;
  private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();

  @Before
  public void setUp() {
    System.setOut(new PrintStream(outContent));
    BasicAnimatorModel.Builder builder = new BasicAnimatorModel.Builder();
    IAnimatorModel model = builder.build();

    mockController = new BasicInteractiveControllerMock(model, mockView, 1);
  }

  @Test
  public void testFps() {
    mockController.handleSetFps(10);
    assertEquals("New FPS: 10\n", outContent.toString());
  }

  @Test
  public void testPauseWhenRunning() {
    mockController.handleTogglePause();
    assertEquals("Paused\n", outContent.toString());
  }

  @Test
  public void testPauseWhenPaused() {
    mockController.handleTogglePause();
    mockController.handleTogglePause();

    assertEquals("Paused\n" + "Resume\n", outContent.toString());
  }

  @Test
  public void testLoopWhenNotLooping() {
    mockController.handleToggleLoop();
    assertEquals("Looping\n", outContent.toString());
  }

  @Test
  public void testLoopWhenLooping() {
    mockController.handleToggleLoop();
    mockController.handleToggleLoop();

    assertEquals("Looping\n" + "Not looping\n", outContent.toString());
  }

  @Test
  public void testRestart() {
    mockController.handleRestart();

    assertEquals("Restart\n", outContent.toString());
  }



}
