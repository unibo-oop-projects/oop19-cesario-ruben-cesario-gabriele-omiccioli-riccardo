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
    public void optionsButtonClicked() throws IOException {
        System.out.println("Options button clicked");
        Main.getScene().setRoot(FXMLLoader.load(ClassLoader.getSystemResource("layouts/optionsMenu.fxml")));
    }

    @FXML
    public void quitButtonClicked() throws IOException {
        System.out.println("Quit button clicked");
        Main.getScene().setRoot(FXMLLoader.load(ClassLoader.getSystemResource("layouts/quit.fxml")));
    }

}
