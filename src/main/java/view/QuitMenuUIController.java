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
        FXMLLoader fxmlLoader = new FXMLLoader(ClassLoader.getSystemResource("layouts/mainMenu.fxml")); 
        try {
            Main.getScene().setRoot(fxmlLoader.load());
        } catch (IOException e) {
            e.printStackTrace();
        }
        ((MainMenuUIController) fxmlLoader.getController()).draw();
    }

    @FXML
    public void yesButtonClicked() throws IOException {
        System.out.println("Yes button clicked");
        System.exit(0);
    }

    public void backgroundTrasform(final double width, final double height) {
        background.resize(width, height);
    }

    public void quitMenuBackgorundImageTransform(final double xScale, final double yScale, final double x, final double y) {
        menuBackgroundImage.setScaleX(xScale);
        menuBackgroundImage.setScaleY(yScale);
        menuBackgroundImage.setLayoutX(x);
        menuBackgroundImage.setLayoutY(y);
    }

    public void quitMenuTextTransform(final double xScale, final double yScale, final double x, final double y) {
        quitMenuText.setScaleX(xScale);
        quitMenuText.setScaleY(yScale);
        quitMenuText.setLayoutX(x);
        quitMenuText.setLayoutY(y);
    }

    public void yesButtonTransform(final double xScale, final double yScale, final double x, final double y) {
        yesButton.setScaleX(xScale);
        yesButton.setScaleY(yScale);
        yesButton.setLayoutX(x);
        yesButton.setLayoutY(y);
    }

    public void noButtonTransform(final double xScale, final double yScale, final double x, final double y) {
        noButton.setScaleX(xScale);
        noButton.setScaleY(yScale);
        noButton.setLayoutX(x);
        noButton.setLayoutY(y);
    }

    public Rectangle getBackground() {
        return background;
    }

    public ImageView getBackgorundImage() {
        return menuBackgroundImage;
    }

    public ImageView getQuitMenuText() {
        return quitMenuText;
    }

    public ImageView getYesButton() {
        return yesButton;
    }

    public ImageView getNoButton() {
        return noButton;
    }
}
