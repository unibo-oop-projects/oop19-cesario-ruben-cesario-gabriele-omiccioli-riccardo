package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

/**
 * The Controller related to the main.fxml GUI.
 *
 */
public final class UIController {
    @FXML
    private Label label;

    @FXML
    private Button button;

    @FXML
    public void btnOnClickHandler() {
        label.setText("Clicked");
    }
}
