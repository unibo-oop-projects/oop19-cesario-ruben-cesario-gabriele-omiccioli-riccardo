package view;

import java.io.IOException;
import application.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;

/**
 * The Controller related to the mainMenu.fxml GUI.
 *
 */
public final class MainMenuUIController {

    @FXML
    private Label label;

    @FXML
    public void startButtonClicked() throws IOException {
        System.out.println("Start button clicked");
        Main.getScene().setRoot(FXMLLoader.load(ClassLoader.getSystemResource("layouts/arena.fxml")));
    }

    @FXML
    public void quitButtonClicked() {
        System.out.println("Quit button clicked");
        System.exit(0);
    }

}
