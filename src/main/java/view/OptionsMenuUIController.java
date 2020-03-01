package view;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;

/* The Controller related to the optionsMenu.fxml GUI.
 *
 */
public final class OptionsMenuUIController {

    @FXML
    private ImageView resolutionTextImage;

    @FXML
    private ImageView screenModeTextImage;

    @FXML
    public void resolutionLeftArrowClicked() {
        System.out.println("Resolution left arrow clicked");
        /*File file = new File("resources/images/texts/1920x1080textImage.png");
        Image image = new Image(file.toURI().toString());
        Main.getStage().setWidth(1920);
        Main.getStage().setHeight(1080);
        Main.getStage().centerOnScreen();
        resolutionImage.setImage(image);
        resolutionImage.setLayoutX(Main.getStage().getWidth() / 2);
        resolutionImage.setLayoutY(Main.getStage().getHeight() / 2);*/
    }

    @FXML
    public void resolutionRightArrowClicked() {
        System.out.println("Resolution right arrow clicked");
    }

    @FXML
    public void screenModeLeftArrowClicked() {
        System.out.println("Screen mode left arrow clicked");
    }

    @FXML
    public void screenModeRightArrowClicked() {
        System.out.println("Screen mode right arrow clicked");
    }

}
