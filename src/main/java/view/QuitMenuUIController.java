package view;

import java.io.IOException;
import application.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

/* The Controller related to the quitMenu.fxml GUI.
 *
 */
public final class QuitMenuUIController {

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
