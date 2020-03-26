package view;

import java.io.IOException;
import application.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import utilities.ui.ScreenUtilities;
import utilities.ui.UIUtilities;

/**
 * The Controller related to the mainMenu.fxml GUI.
 */
public final class MainMenuUIController {

    // X and Y positions of the backgroundImage in percentage relative to the stage.
    private static final double BACKGROUND_IMG_X = 50;
    private static final double BACKGROUND_IMG_Y = 50;

    // X and Y positions of the startButton image in percentage relative to the stage.
    private static final double START_BTN_X = 50;
    private static final double START_BTN_Y = 40;

    // X and Y positions of the leaderboardButton image in percentage relative to the stage.
    private static final double LEADERBOARD_BTN_X = 50;
    private static final double LEADERBOARD_BTN_Y = 55;

    // X and Y positions of the optionsButton image in percentage relative to the stage.
    private static final double OPTIONS_BTN_X = 50;
    private static final double OPTIONS_BTN_Y = 70;

    // X and Y positions of the quitButton image in percentage relative to the stage.
    private static final double QUIT_BTN_X = 50;
    private static final double QUIT_BTN_Y = 85;

    // X and Y positions of the label in percentage relative to the stage.
    private static final double LABEL_X = 82;
    private static final double LABEL_Y = 98;

    @FXML
    private Pane panel;

    @FXML
    private Rectangle background;

    @FXML
    private ImageView backgroundImage;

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
        final FXMLLoader fxmlLoader = new FXMLLoader(ClassLoader.getSystemResource("layouts/arena.fxml"));
        Main.getScene().setRoot(fxmlLoader.load());
        ((ArenaUIController) fxmlLoader.getController()).draw();
    }

    @FXML
    public void leaderboardButtonClicked() throws IOException {
        //TODO: all 4 methods have same code aside the path. Hint: method to load, save all path in set or similar (reflection) ?
        final FXMLLoader fxmlLoader = new FXMLLoader(ClassLoader.getSystemResource("layouts/leaderboard.fxml"));
        Main.getScene().setRoot(fxmlLoader.load());
        ((LeaderboardUIController) fxmlLoader.getController()).draw();
    }

    @FXML
    public void optionsButtonClicked() throws IOException {
        final FXMLLoader fxmlLoader = new FXMLLoader(ClassLoader.getSystemResource("layouts/optionsMenu.fxml"));
        Main.getScene().setRoot(fxmlLoader.load());
        ((OptionsMenuUIController) fxmlLoader.getController()).draw();
    }

    @FXML
    public void quitButtonClicked() throws IOException {
        final FXMLLoader fxmlLoader = new FXMLLoader(ClassLoader.getSystemResource("layouts/quitMenu.fxml"));
        Main.getScene().setRoot(fxmlLoader.load());
        ((QuitMenuUIController) fxmlLoader.getController()).draw();
    }

    public void draw() {
        UIUtilities.resizeAndReposition(panel, background);
        UIUtilities.resizeAndReposition(backgroundImage, BACKGROUND_IMG_X, BACKGROUND_IMG_Y);
        UIUtilities.resizeAndReposition(startButton, START_BTN_X, START_BTN_Y);
        UIUtilities.resizeAndReposition(leaderboardButton, LEADERBOARD_BTN_X, LEADERBOARD_BTN_Y);
        UIUtilities.resizeAndReposition(optionsButton, OPTIONS_BTN_X, OPTIONS_BTN_Y);
        UIUtilities.resizeAndReposition(quitButton, QUIT_BTN_X, QUIT_BTN_Y);
        UIUtilities.resizeAndReposition(label, LABEL_X, LABEL_Y);
        //printStatistics();
    }

    private void printStatistics() {
        System.out.println("Monitor width: " + ScreenUtilities.getMonitorWidth() + "    Monitor height: " + ScreenUtilities.getMonitorHeight());
        System.out.println("Screen width: " + ScreenUtilities.getScreenWidth() + "    Screen height: " + ScreenUtilities.getScreenHeight());
        System.out.println("Current width: " + ScreenUtilities.getCurrentWidth() + "    Current height: " + ScreenUtilities.getCurrentHeight());
        System.out.println("Aspect ratio: " + ScreenUtilities.getAspectRatio() + "    Current scale factor: " + ScreenUtilities.getCurrentScaleFactor());
        System.out.println("Windows scaling: " + ScreenUtilities.getWindowsScaling() + "%");
    }

}
