package view;

import java.io.IOException;
import java.io.InputStream;

import application.Main;
import controller.KeyEvent;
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

        FXMLLoader fxmlLoader = new FXMLLoader(ClassLoader.getSystemResource("layouts/arena.fxml"));
        Main.getScene().setRoot(fxmlLoader.load());

        KeyEvent keyEvent = new KeyEvent();
        keyEvent = Main.getKeyEvent();
        keyEvent.setArenaUIController((ArenaUIController) fxmlLoader.getController());

    }

    @FXML
    public void leaderboardItemCLicked() throws IOException {
        Main.getScene().setRoot(FXMLLoader.load(ClassLoader.getSystemResource("layouts/leaderboard.fxml")));
        new LeaderboardUIController();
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
