package view;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.api.FxRobotException;
import org.testfx.assertions.api.Assertions;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Tests SpaceshipSelectionUIController checking the correct response
 * of the graphic components to the inputs and checking if the constraints
 * placed to start a game are correctly passed or not.
 */
@ExtendWith(ApplicationExtension.class)
public class TestSpaceshipSelectionUIController {

    @Start
    public final void start(final Stage stage) throws IOException {
        final FXMLLoader fxmlLoader = new FXMLLoader(ClassLoader.getSystemResource("layouts/spaceshipSelection.fxml"));
        stage.setScene(new Scene(fxmlLoader.load()));
        stage.show();
        stage.toFront();
    }

    @Test
    public void testCorrectWindow(final FxRobot robot) {
        /* FxRobotException must be thrown if an action is performed in a non existing node. */
        Assertions.assertThatExceptionOfType(FxRobotException.class).isThrownBy(() -> robot.clickOn("#nonExistingNode"));
        /* No Exception must be thrown if an action is performed in an existing node. */
        Assertions.assertThatCode(() -> robot.clickOn("#playerNamePanel")).doesNotThrowAnyException();
        Assertions.assertThatCode(() -> robot.clickOn("#firstSelectionItem")).doesNotThrowAnyException();
        Assertions.assertThatCode(() -> robot.clickOn("#secondSelectionItem")).doesNotThrowAnyException();
        Assertions.assertThatCode(() -> robot.clickOn("#thirdSelectionItem")).doesNotThrowAnyException();
        Assertions.assertThatCode(() -> robot.clickOn("#startGame")).doesNotThrowAnyException();
    }

    @Test
    public void testNameInputAndSpaceshipSelection(final FxRobot robot) {
        final TextField node = new FxRobot().lookup("#playerNamePanel").queryAs(TextField.class);
        Assertions.assertThat(node.getPromptText()).isEqualTo("Insert your name here");
        /* This name is longer than 10 letters so it must not be accepted. */
        robot.clickOn("#playerNamePanel").write("TooMuchLenghtName");
        /* Check if the node correctly take the input. */
        Assertions.assertThat(node.getText()).isEqualTo("TooMuchLenghtName");
        /* When this button is pressed the controls to the name typed and
           the selection of the ship are performed. */
        robot.clickOn("#startGame");
        Assertions.assertThat(node.getPromptText()).isEqualTo("Please insert a valid name");
        /* This name contains a special character so it must not be accepted. */
        robot.clickOn("#playerNamePanel").write("NameWith@");
        Assertions.assertThat(node.getText()).isEqualTo("NameWith@");
        robot.clickOn("#startGame");
        Assertions.assertThat(node.getPromptText()).isEqualTo("Please insert a valid name");
        /* This name is valid so it must be accepted. */
        robot.clickOn("#playerNamePanel").write("ValidName");
        Assertions.assertThat(node.getText()).isEqualTo("ValidName");
        robot.clickOn("#startGame");
        /* No spaceship is selected so it must not start the game. */
        Assertions.assertThat(node.getPromptText()).isEqualTo("You must select your spaceship first");
        robot.clickOn("#thirdSelectionItem");
        robot.clickOn("#startGame");
        /* No name is inserted so it must not start the game. */
        Assertions.assertThat(node.getPromptText()).isEqualTo("Please insert a valid name");
        Assertions.assertThatCode(() -> robot.clickOn("#playerNamePanel").write("ValidName")).doesNotThrowAnyException();
    }
}
