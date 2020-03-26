package view;

import java.io.IOException;
import application.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import utilities.ui.ScreenUtilities;
import utilities.ui.UIUtilities;

/* 
 * The Controller related to the quitMenu.fxml GUI.
 */
public final class QuitMenuUIController {

    // X and Y positions of the backgorundImage in percentage relative to the stage.
    private static final double BACKGROUND_IMG_X = 50;
    private static final double BACKGROUND_IMG_Y = 50;

    // X and Y positions of the quitText in percentage relative to the stage.
    private static final double TEXT_X = 50;
    private static final double TEXT_Y = 35;

    // X and Y positions of the yesButton in percentage relative to the stage.
    private static final double YES_BTN_X = 40;
    private static final double YES_BTN_Y = 50;

    // X and Y positions of the noButton in percentage relative to the stage.
    private static final double NO_BTN_X = 60;
    private static final double NO_BTN_Y = 50;

    @FXML
    private Pane panel;

    @FXML
    private Rectangle background;

    @FXML
    private ImageView backgroundImage;

    @FXML
    private ImageView quitText;

    @FXML
    private ImageView yesButton;

    @FXML
    private ImageView noButton;

    @FXML
    public void noButtonClicked() throws IOException {
        final FXMLLoader fxmlLoader = new FXMLLoader(ClassLoader.getSystemResource("layouts/mainMenu.fxml")); 
        Main.getScene().setRoot(fxmlLoader.load());
        ((MainMenuUIController) fxmlLoader.getController()).draw();
    }

    @FXML
    public void yesButtonClicked() {
        System.exit(0);
    }

    public void draw() {
        UIUtilities.resizeAndReposition(panel, background);
        UIUtilities.resizeAndReposition(backgroundImage, BACKGROUND_IMG_X, BACKGROUND_IMG_Y);
        UIUtilities.resizeAndReposition(quitText, TEXT_X, TEXT_Y);
        UIUtilities.resizeAndReposition(yesButton, YES_BTN_X, YES_BTN_Y);
        UIUtilities.resizeAndReposition(noButton, NO_BTN_X, NO_BTN_Y);
    }

}
