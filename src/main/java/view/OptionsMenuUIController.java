package view;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import application.Main;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/* The Controller related to the optionsMenu.fxml GUI.
 *
 */
public final class OptionsMenuUIController {

    @FXML
    private ImageView resolutionImage;

    @FXML
    public void rightArrowButtonMouseClicked() throws MalformedURLException, IOException {
        System.out.println("Right arrow button clicked");

        File file = new File("resources/images/texts/1920x1080textImage.png");
        Image image = new Image(file.toURI().toString());

        Main.getStage().setWidth(1920);
        Main.getStage().setHeight(1080);

        Main.getStage().centerOnScreen();

        resolutionImage.setImage(image);
        resolutionImage.setLayoutX(Main.getStage().getWidth() / 2);
        resolutionImage.setLayoutY(Main.getStage().getHeight() / 2);

    }

    @FXML
    public void leftArrowButtonMouseClicked() {
        System.out.println("Left arrow button clicked");

        Main.getStage().setFullScreen(true);

        //Main.getStage().setWidth(1600);
        //Main.getStage().setHeight(900);
    }
}
