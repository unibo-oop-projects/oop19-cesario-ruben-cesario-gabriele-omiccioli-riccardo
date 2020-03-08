package view;

import java.io.IOException;
import application.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import utilities.UIUtilities;

/**
 * The Controller related to the mainMenu.fxml GUI.
 */
public final class MainMenuUIController {

    // X and Y positions of the mainMenuBackgorundImage in percentage relative to the stage.
    private final double mainMenuBackgroundImagePX = 50;
    private final double mainMenuBackgroundImagePY = 50;

    // X and Y positions of the startButton in percentage relative to the stage.
    private final double startButtonPX = 50;
    private final double startButtonPY = 40;

    // X and Y positions of the leaderboardButton in percentage relative to the stage.
    private final double leaderboardButtonPX = 50;
    private final double leaderboardButtonPY = 55;

    // X and Y positions of the optionsButton in percentage relative to the stage.
    private final double optionsButtonPX = 50;
    private final double optionsButtonPY = 70;

    // X and Y positions of the quitButton in percentage relative to the stage.
    private final double quitButtonPX = 50;
    private final double quitButtonPY = 85;

    // X and Y positions of the label in percentage relative to the stage.
    private final double labelPX = 82;
    private final double labelPY = 98;

    @FXML
    private ImageView mainMenuBackgroundImage;

    @FXML
    private ImageView startButton;

    @FXML
    private ImageView leaderboardButton;

    @FXML
    private ImageView optionsButton;

    @FXML
    private ImageView quitButton;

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
        //Main.getScene().setRoot(FXMLLoader.load(ClassLoader.getSystemResource("layouts/quitMenu.fxml")));
        FXMLLoader fxmlLoader = new FXMLLoader(ClassLoader.getSystemResource("layouts/quitMenu.fxml"));
        Main.getScene().setRoot(fxmlLoader.load());
        QuitMenuDrawer.setController(fxmlLoader.getController());
        QuitMenuDrawer.draw();
    }

    public void draw() {
        UIUtilities.resizeAndReposition(mainMenuBackgroundImage, mainMenuBackgroundImagePX, mainMenuBackgroundImagePY);
        UIUtilities.resizeAndReposition(startButton, startButtonPX, startButtonPY);
        UIUtilities.resizeAndReposition(leaderboardButton, leaderboardButtonPX, leaderboardButtonPY);
        UIUtilities.resizeAndReposition(optionsButton, optionsButtonPX, optionsButtonPY);
        UIUtilities.resizeAndReposition(quitButton, quitButtonPX, quitButtonPY);
        UIUtilities.resizeAndReposition(label, labelPX, labelPY);
    }

}
