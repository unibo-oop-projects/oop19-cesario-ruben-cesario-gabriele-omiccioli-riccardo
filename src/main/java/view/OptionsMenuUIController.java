package view;

import application.Main;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;
import utilities.ImageLoader;
import utilities.ScreenUtilities;

/* The Controller related to the optionsMenu.fxml GUI.
 */
public final class OptionsMenuUIController {

    // X and Y positions of the backgorundImage in percentage relative to the stage.
    private final double backgroundImagePX = 50;
    private final double backgroundImagePY = 50;

    // X and Y positions of the resolutionTextImage in percentage relative to the stage.
    private final double resolutionTextImagePX = 50;
    private final double resolutionTextImagePY = 40;

    // X and Y positions of the resolutionLeftArrowButton in percentage relative to the stage.
    private final double resolutionLeftArrowButtonPX = 35;
    private final double resolutionLeftArrowButtonPY = 40;

    // X and Y positions of the reoslutionRightArrowButton in percentage relative to the stage.
    private final double resolutionRightArrowButtonPX = 65;
    private final double resolutionRightArrowButtonPY = 40;

    // X and Y positions of the screenModeTextImage in percentage relative to the stage.
    private final double screenModeTextImagePX = 50;
    private final double screenModeTextImagePY = 60;

    // X and Y positions of the screenModeLeftArrowButton in percentage relative to the stage.
    private final double screenModeLeftArrowButtonPX = 35;
    private final double screenModeLeftArrowButtonPY = 60;

    // X and Y positions of the screenModeRightArrowButton in percentage relative to the stage.
    private final double screenModeRightArrowButtonPX = 65;
    private final double screenModeRightArrowButtonPY = 60;

    /* Boolean value used to set if images are rendered with smooth property.
     * (for the moment it can only be changed in the source code depending on the game performance)
     */
    private boolean smoothImages = false;

    @FXML
    private Rectangle background;

    @FXML
    private ImageView backgroundImage;

    @FXML
    private ImageView resolutionTextImage;

    @FXML
    private ImageView resolutionLeftArrowButton;

    @FXML
    private ImageView resolutionRightArrowButton;

    @FXML
    private ImageView screenModeTextImage;

    @FXML
    private ImageView screenModeLeftArrowButton;

    @FXML
    private ImageView screenModeRightArrowButton;

    @FXML
    public void resolutionLeftArrowClicked() {
        System.out.println("Resolution left arrow clicked");
        Main.getStage().setFullScreen(false);
        ScreenUtilities.setPreviousResolution();
        this.draw();
    }

    @FXML
    public void resolutionRightArrowClicked() {
        System.out.println("Resolution right arrow clicked");
        Main.getStage().setFullScreen(false);
        ScreenUtilities.setNextResolution();
        this.draw();
    }

    @FXML
    public void screenModeLeftArrowClicked() {
        System.out.println("Screen mode left arrow clicked");
        if (Main.getStage().isFullScreen()) { 
        Main.getStage().setFullScreen(false);
        this.draw();
        } else if (ScreenUtilities.screenResolutionIsAllowed()) {
            ScreenUtilities.setMaxResolution();
            Main.getStage().setFullScreen(true);
            this.draw();
        }
    }

    @FXML
    public void screenModeRightArrowClicked() {
        System.out.println("Screen mode right arrow clicked");
        if (Main.getStage().isFullScreen()) { 
            Main.getStage().setFullScreen(false);
            this.draw();
        } else if (ScreenUtilities.screenResolutionIsAllowed()) {
            ScreenUtilities.setMaxResolution();
            Main.getStage().setFullScreen(true);
            this.draw();
        }
    }

    public void draw() {
        //--------------------------------------------------BACKGROUND--------------------------------------------------
        background.resize(ScreenUtilities.getCurrentWidth(), ScreenUtilities.getCurrentHeight());

        //--------------------------------------------------BACKGROUND IMAGE--------------------------------------------
        resizeAndReposition(backgroundImage, backgroundImagePX, backgroundImagePY);

        //--------------------------------------------------RESOLUTION TEXT---------------------------------------------
        String path = null;
        if (ScreenUtilities.getCurrentHeight() == ScreenUtilities.get4KHeight()) {
            path = "resources/images/texts/3840x2160Text.png";
        } else if (ScreenUtilities.getCurrentHeight() == ScreenUtilities.getQHDHeight()) {
            path = "resources/images/texts/2560x1440Text.png";
        } else if (ScreenUtilities.getCurrentHeight() == ScreenUtilities.getFHDHeight()) {
            path = "resources/images/texts/1920x1080Text.png";
        } else if (ScreenUtilities.getCurrentHeight() == ScreenUtilities.getHDPHeight()) {
            path = "resources/images/texts/1600x900Text.png";
        } else if (ScreenUtilities.getCurrentHeight() == ScreenUtilities.getHDHeight()) {
            path = "resources/images/texts/1280x720Text.png";
        } else {
            System.out.println("Resolution text image not found");
            System.exit(-1);
        }
        Image image = ImageLoader.loadImage(path);
        resolutionTextImage.setImage(image);
        resolutionTextImage.setFitWidth(image.getWidth());
        resolutionTextImage.setFitHeight(image.getHeight());
        resizeAndReposition(resolutionTextImage, resolutionTextImagePX, resolutionTextImagePY);

        //--------------------------------------------------RESOLUTION LEFT ARROW---------------------------------------
        resizeAndReposition(resolutionLeftArrowButton, resolutionLeftArrowButtonPX, resolutionLeftArrowButtonPY);

        //--------------------------------------------------RESOLUTION RIGHT ARROW--------------------------------------
        resizeAndReposition(resolutionRightArrowButton, resolutionRightArrowButtonPX, resolutionRightArrowButtonPY);

        //--------------------------------------------------SCREEN MODE TEXT--------------------------------------------
        if (Main.getStage().isFullScreen()) {
            path = "resources/images/texts/fullscreenText.png";
        } else {
            path = "resources/images/texts/windowedText.png";
        }
        image = ImageLoader.loadImage(path);
        screenModeTextImage.setImage(image);
        screenModeTextImage.setFitWidth(image.getWidth());
        screenModeTextImage.setFitHeight(image.getHeight());
        resizeAndReposition(screenModeTextImage, screenModeTextImagePX, screenModeTextImagePY);

        //--------------------------------------------------RESOLUTION LEFT ARROW---------------------------------------
        resizeAndReposition(screenModeLeftArrowButton, screenModeLeftArrowButtonPX, screenModeLeftArrowButtonPY);

        //--------------------------------------------------RESOLUTION RIGHT ARROW--------------------------------------
        resizeAndReposition(screenModeRightArrowButton, screenModeRightArrowButtonPX, screenModeRightArrowButtonPY);
    }

    /*private void resize(final ImageView image) {
        image.setSmooth(smoothImages);
        image.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        image.setScaleY(ScreenUtilities.getCurrentScaleFactor());
    }

    private void reposition(final ImageView image, final double x, final double y) {
        image.setLayoutX(ScreenUtilities.getPercXPos(x, image));
        image.setLayoutY(ScreenUtilities.getPercYPos(y, image));
    }*/

    private void resizeAndReposition(final ImageView image, final double x, final double y) {
        image.setSmooth(smoothImages);
        image.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        image.setScaleY(ScreenUtilities.getCurrentScaleFactor());
        image.setLayoutX(ScreenUtilities.getPercXPos(x, image));
        image.setLayoutY(ScreenUtilities.getPercYPos(y, image));
    }

}
