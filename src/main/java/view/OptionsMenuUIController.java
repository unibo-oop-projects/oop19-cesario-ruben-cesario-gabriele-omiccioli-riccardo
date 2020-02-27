package view;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;

/* The Controller related to the optionsMenu.fxml GUI.
 *
 */
public final class OptionsMenuUIController {

    @FXML
    private ImageView resolutionImage;

    @FXML
    public void rightArrowButtonMouseClicked() {
        System.out.println("Right arrow button clicked");
        //resolutionImage.imageProperty().set(new Image(getClass().getResourceAsStream("resources/images/texts/1600x900textImage.png")));

    }

    @FXML
    public void leftArrowButtonMouseClicked() {
        System.out.println("Left arrow button clicked");
    }
}
