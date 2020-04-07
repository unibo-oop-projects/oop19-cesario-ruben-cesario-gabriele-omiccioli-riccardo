package view;

import java.io.IOException;
import application.Main;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import model.entity.EntityID;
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
    public void startButtonClicked() throws IOException {
        ((ArenaUIController) utilities.ui.Loader.loadFXML("layouts/arena.fxml").getController()).initialize();
        Main.getController().startStageGame(" ", EntityID.SPACESHIP_BASIC); // TODO: player name
    }

    @FXML
    public void leaderboardButtonClicked() throws IOException {
        ((LeaderboardUIController) utilities.ui.Loader.loadFXML("layouts/leaderboard.fxml").getController()).draw();
    }

    @FXML
    public void optionsButtonClicked() throws IOException {
        ((OptionsMenuUIController) utilities.ui.Loader.loadFXML("layouts/optionsMenu.fxml").getController()).draw();
    }

    @FXML
    public void quitButtonClicked() throws IOException {
        ((QuitMenuUIController) utilities.ui.Loader.loadFXML("layouts/quitMenu.fxml").getController()).draw();
    }

    @FXML
    public void buttonMouseEntered(final MouseEvent event) throws IOException {
        Main.getView().getSound().play("mouseOver");
        Main.setCursorOver();
        //((Node) event.getSource()).setEffect(new DropShadow(20, Color.LIME));
        //startButton.setEffect(new DropShadow(20, Color.LIME));
    }

    @FXML
    public void buttonMouseExited(final MouseEvent event) throws IOException {
        Main.setCursorPointer();
        //((Node) event.getSource()).setEffect(new DropShadow(0, Color.BLACK));;
    }

    // This function resizes and reposition all elements when the related FXML file is loaded to adapt them to the resolution of the game
    public void draw() {
        UIUtilities.resizeAndReposition(panel, background);
        UIUtilities.resizeAndReposition(backgroundImage, BACKGROUND_IMG_X, BACKGROUND_IMG_Y);
        UIUtilities.resizeAndReposition(startButton, START_BTN_X, START_BTN_Y);
        UIUtilities.resizeAndReposition(leaderboardButton, LEADERBOARD_BTN_X, LEADERBOARD_BTN_Y);
        UIUtilities.resizeAndReposition(optionsButton, OPTIONS_BTN_X, OPTIONS_BTN_Y);
        UIUtilities.resizeAndReposition(quitButton, QUIT_BTN_X, QUIT_BTN_Y);
    }

}
