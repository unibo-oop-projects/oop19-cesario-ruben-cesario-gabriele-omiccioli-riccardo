package view;

import java.io.IOException;
import application.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

/* The Controller related to the quitMenu.fxml GUI.
 *
 */
public final class QuitMenuUIController {

    @FXML
    private Rectangle background;

    @FXML
    private ImageView menuBackgroundImage;

    @FXML
    private ImageView quitMenuText;

    @FXML
    private ImageView yesButton;

    @FXML
    private ImageView noButton;

    @FXML
    public void noButtonClicked() throws IOException {
        System.out.println("No button clicked");
        Main.getScene().setRoot(FXMLLoader.load(ClassLoader.getSystemResource("layouts/mainMenu.fxml")));
    }

    @FXML
    public void yesButtonClicked() throws IOException {
        System.out.println("Yes button clicked");
        System.exit(0);
    }

}
