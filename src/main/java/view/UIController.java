package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * The Controller related to the main.fxml GUI.
 *
 */
public final class UIController {

    @FXML
    private Label label;

    @FXML
    public void startButtonClicked() {
        System.out.println("Start button clicked");
    }

    @FXML
    public void quitButtonClicked() {
        System.out.println("Quit button clicked");
    }
}
