package view;

import application.Main;
import javafx.fxml.FXML;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import utilities.ui.Loader;
import utilities.ui.ScreenUtilities;
import utilities.ui.UIUtilities;

/* 
 * The Controller related to the optionsMenu.fxml GUI.
 */
public final class OptionsMenuUIController {

    // X and Y positions of the backgorundImage in percentage relative to the stage.
    private static final double BACKGROUND_IMG_X = 50;
    private static final double BACKGROUND_IMG_Y = 50;

    // X and Y positions of the resText image in percentage relative to the stage.
    private static final double RES_TEXT_X = 50;
    private static final double RES_TEXT_Y = 40;

    // X and Y positions of the resLButton image in percentage relative to the stage.
    private static final double RES_L_BTN_X = 35;
    private static final double RES_L_BTN_Y = 40;

    // X and Y positions of the resRButton image in percentage relative to the stage.
    private static final double RES_R_BTN_X = 65;
    private static final double RES_R_BTN_Y = 40;

    // X and Y positions of the modeText image in percentage relative to the stage.
    private static final double MODE_TEXT_X = 50;
    private static final double MODE_TEXT_Y = 60;

    // X and Y positions of the modeLButton image in percentage relative to the stage.
    private static final double MODE_L_BTN_X = 35;
    private static final double MODE_L_BTN_Y = 60;

    // X and Y positions of the modeRButton image in percentage relative to the stage.
    private static final double MODE_R_BTN_X = 65;
    private static final double MODE_R_BTN_Y = 60;

    @FXML
    private Pane panel;
    @FXML
    private Rectangle background;

    @FXML
    private ImageView backgroundImage;

    @FXML
    private ImageView resText;

    @FXML
    private ImageView resLButton;

    @FXML
    private ImageView resRButton;

    @FXML
    private ImageView modeText;

    @FXML
    private ImageView modeLButton;

    @FXML
    private ImageView modeRButton;

    @FXML
    private ProgressBar effectsVolume;

    @FXML
    private ProgressBar musicVolume;

    @FXML
    public void resLButtonClicked() {
        Main.getStage().setFullScreen(false);
        ScreenUtilities.setPreviousResolution();
        this.draw();
    }

    @FXML
    public void resRButtonClicked() {
        Main.getStage().setFullScreen(false);
        ScreenUtilities.setNextResolution();
        this.draw();
    }

    @FXML
    public void modeButtonClicked() {
        if (Main.getStage().isFullScreen()) { 
            Main.getStage().setFullScreen(false);
            this.draw();
        } else if (ScreenUtilities.screenResolutionIsAllowed()) {
            ScreenUtilities.setMaxResolution();
            Main.getStage().setFullScreen(true);
            this.draw();
        } else {
            ScreenUtilities.setMaxResolution();
            Main.getStage().setFullScreen(true);
            this.draw();
        }
        musicVolume.setProgress(Sound.getVolume());
    }

    @FXML
    public void buttonMouseEntered() {
        Sound.play("mouseOver");
        Main.setCursorOver();
    }

    @FXML
    public void buttonMouseExited() {
        Main.setCursorPointer();
    }

    // This function resizes and reposition all elements when the related FXML file is loaded to adapt them to the resolution of the game
    public void draw() {
        UIUtilities.resizeAndReposition(panel, background);
        UIUtilities.resizeAndReposition(backgroundImage, BACKGROUND_IMG_X, BACKGROUND_IMG_Y);

        String path = null;
        if (ScreenUtilities.getCurrentHeight() == ScreenUtilities.get4KHeight()) {
            path = "images/texts/3840x2160Text.png";
        } else if (ScreenUtilities.getCurrentHeight() == ScreenUtilities.getQHDHeight()) {
            path = "images/texts/2560x1440Text.png";
        } else if (ScreenUtilities.getCurrentHeight() == ScreenUtilities.getFHDHeight()) {
            path = "images/texts/1920x1080Text.png";
        } else if (ScreenUtilities.getCurrentHeight() == ScreenUtilities.getHDPHeight()) {
            path = "images/texts/1600x900Text.png";
        } else if (ScreenUtilities.getCurrentHeight() == ScreenUtilities.getHDHeight()) {
            path = "images/texts/1280x720Text.png";
        } else {
            System.out.println("Resolution text image not found");
            System.exit(-1);
        }
        Loader.changeImageView(path, resText);
        UIUtilities.resizeAndReposition(resText, RES_TEXT_X, RES_TEXT_Y);

        UIUtilities.resizeAndReposition(resLButton, RES_L_BTN_X, RES_L_BTN_Y);
        UIUtilities.resizeAndReposition(resRButton, RES_R_BTN_X, RES_R_BTN_Y);

        if (Main.getStage().isFullScreen()) {
            path = "images/texts/fullscreenText.png";
        } else {
            path = "images/texts/windowedText.png";
        }
        Loader.changeImageView(path, modeText);
        UIUtilities.resizeAndReposition(modeText, MODE_TEXT_X, MODE_TEXT_Y);

        UIUtilities.resizeAndReposition(modeLButton, MODE_L_BTN_X, MODE_L_BTN_Y);
        UIUtilities.resizeAndReposition(modeRButton, MODE_R_BTN_X, MODE_R_BTN_Y);

        UIUtilities.resizeAndReposition(effectsVolume, 50, 70);
        UIUtilities.resizeAndReposition(musicVolume, 50, 80);
    }

}
