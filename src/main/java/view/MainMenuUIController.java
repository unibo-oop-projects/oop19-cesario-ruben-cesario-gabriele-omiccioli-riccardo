package view;

import java.io.IOException;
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
        //KeyEvent keyEvent = new KeyEvent();
        //keyEvent = Main.getKeyEvent();
        //keyEvent.setArenaUIController((ArenaUIController) fxmlLoader.getController());

    }

    @FXML
    public void leaderboardButtonClicked() throws IOException {
        Main.getScene().setRoot(FXMLLoader.load(ClassLoader.getSystemResource("layouts/leaderboard.fxml")));
    }

    @FXML
    public void optionsButtonClicked() throws IOException {
        System.out.println("Options button clicked");
        //Main.getScene().setRoot(FXMLLoader.load(ClassLoader.getSystemResource("layouts/optionsMenu.fxml")));
        FXMLLoader fxmlLoader = new FXMLLoader(ClassLoader.getSystemResource("layouts/optionsMenu.fxml"));
        Main.getScene().setRoot(fxmlLoader.load());
        OptionsMenuUIController controller = fxmlLoader.getController();
        controller.draw();
    }

    @FXML
    public void quitButtonClicked() throws IOException {
        System.out.println("Quit button clicked");
        Main.getScene().setRoot(FXMLLoader.load(ClassLoader.getSystemResource("layouts/quitMenu.fxml")));
    }

}
