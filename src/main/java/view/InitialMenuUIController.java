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

    @FXML
    private Rectangle background;

    @FXML
    private ImageView backgroundImage;

    @FXML
    private ImageView okButton;

    @FXML
    private Label label1;

    @FXML
    private Label label2;

    @FXML
    private Label label3;

    @FXML
    private Label label4;

    @FXML
    private Label label5;

    @FXML
    private Label label6;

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
        UIUtilities.resizeAndReposition(okButton, 50, 50);

        UIUtilities.resizeAndReposition(label1, 20, 25);
        UIUtilities.resizeAndReposition(label2, 15, 30);
        UIUtilities.resizeAndReposition(label3, 10, 35);

        label4.setText("Resolution detected: " + (int) ScreenUtilities.getScreenWidth() + "x" + (int) ScreenUtilities.getScreenHeight() 
                + " the game will start in: " + (int) ScreenUtilities.getCurrentWidth() + "x" + (int) ScreenUtilities.getCurrentHeight());
        UIUtilities.resizeAndReposition(label4, 0, 55);

        label5.setText("Windows scaling detected: " + (int) ScreenUtilities.getWindowsScaling() * 100 + "%");
        UIUtilities.resizeAndReposition(label5, 25, 60);

        UIUtilities.resizeAndReposition(label6, 0, 65);
    }

}
