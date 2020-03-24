package view;

import java.io.IOException;

import application.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;
import utilities.ui.ScreenUtilities;
import utilities.ui.UIUtilities;

/* 
 * The Controller related to the initialMenu.fxml GUI.
 */
public final class InitialMenuUIController {

    // X and Y positions of the backgorundImage in percentage relative to the stage.
    private static final double BACKGROUND_IMG_X = 50;
    private static final double BACKGROUND_IMG_Y = 50;

    // X and Y positions of the backgorundImage in percentage relative to the stage.
    private static final double OK_BTN_X = 50;
    private static final double OK_BTN_Y = 80;

    // X and Y positions of the backgorundImage in percentage relative to the stage.
    private static final double LABEL_X = 0;
    private static final double LABEL_Y = 50;

    @FXML
    private Rectangle background;

    @FXML
    private ImageView backgroundImage;

    @FXML
    private ImageView okButton;

    @FXML
    private Label label;

    @FXML
    public void okButtonClicked() {
        final FXMLLoader fxmlLoader = new FXMLLoader(ClassLoader.getSystemResource("layouts/mainMenu.fxml"));
        utilities.ui.UIUtilities.setMainMenuUIController(fxmlLoader.getController());
        try {
            Main.getScene().setRoot(fxmlLoader.load());
        } catch (IOException e) {
            e.printStackTrace();
        }
        ((MainMenuUIController) fxmlLoader.getController()).draw();
    }

    public void draw() {
        background.resize(ScreenUtilities.getCurrentWidth(), ScreenUtilities.getCurrentHeight());
        UIUtilities.resizeAndReposition(backgroundImage, BACKGROUND_IMG_X, BACKGROUND_IMG_Y);
        UIUtilities.resizeAndReposition(okButton, OK_BTN_X, OK_BTN_Y);

        label.setWrapText(true);
        label.setText("Resolution detected: " + (int) ScreenUtilities.getScreenWidth() + "x" + (int) ScreenUtilities.getScreenHeight() 
                + "    Windows scaling detected: " + ScreenUtilities.getWindowsScaling() + "%\n"
                + "The game will start in: " + (int) ScreenUtilities.getCurrentWidth() + "x" + (int) ScreenUtilities.getCurrentHeight()
                + "\nNote that resolutions not in 16/9 ratio and Windows scaling could cause the game to not display properly");
        UIUtilities.resizeAndReposition(label, LABEL_X, LABEL_Y);
        //System.out.println(label.getWidth() + " | " + label.getHeight() + " | " + label.getPrefWidth() + " | " + label.getBoundsInLocal());

    }

}
