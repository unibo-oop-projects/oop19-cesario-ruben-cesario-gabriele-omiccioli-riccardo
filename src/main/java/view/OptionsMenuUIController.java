package view;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;
import utilities.ImageLoader;
import utilities.ScreenUtilities;

/* The Controller related to the optionsMenu.fxml GUI.
 *
 */
public final class OptionsMenuUIController {

    private final double backgroundImagePX = 50;
    private final double backgroundImagePY = 50;

    private final double resolutionTextImagePX = 50;
    private final double resolutionTextImagePY = 40;

    private final double resolutionLeftArrowButtonPX = 35;
    private final double resolutionLeftArrowButtonPY = 40;

    private final double resolutionRightArrowButtonPX = 65;
    private final double resolutionRightArrowButtonPY = 40;

    private final double screenModeTextImagePX = 50;
    private final double screenModeTextImagePY = 60;

    private final double screenModeLeftArrowButtonPX = 35;
    private final double screenModeLeftArrowButtonPY = 60;

    private final double screenModeRightArrowButtonPX = 65;
    private final double screenModeRightArrowButtonPY = 60;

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
        /*File file = new File("resources/images/texts/1920x1080textImage.png");
        Image image = new Image(file.toURI().toString());
        resolutionImage.setImage(image);
        resolutionImage.setLayoutX(Main.getStage().getWidth() / 2);
        resolutionImage.setLayoutY(Main.getStage().getHeight() / 2);*/
        ScreenUtilities.setPreviousResolution();
        this.draw();
    }

    @FXML
    public void resolutionRightArrowClicked() {
        System.out.println("Resolution right arrow clicked");
        ScreenUtilities.setNextResolution();
        this.draw();
    }

    @FXML
    public void screenModeLeftArrowClicked() {
        System.out.println("Screen mode left arrow clicked");
    }

    @FXML
    public void screenModeRightArrowClicked() {
        System.out.println("Screen mode right arrow clicked");
    }

    public void draw() {
        //view.DrawOptionsMenu.resize(this);
        //view.DrawOptionsMenu.reposition(this);

        //--------------------------------------------------BACKGROUND--------------------------------------------------
        background.resize(ScreenUtilities.getCurrentWidth(), ScreenUtilities.getCurrentHeight());

        //--------------------------------------------------BACKGROUND IMAGE--------------------------------------------
        backgroundImage.setImage(ImageLoader.loadImage("resources/images/menuBackground.png"));
        //backgroundImage.setFitWidth(backgroundImage.imageProperty().get().getWidth());
        //backgroundImage.setFitHeight(backgroundImage.imageProperty().get().getHeight());
        backgroundImage.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        backgroundImage.setScaleY(ScreenUtilities.getCurrentScaleFactor());
        backgroundImage.setLayoutX(backgroundImagePX * ScreenUtilities.getCurrentWidth() / 100 - backgroundImage.getFitWidth() / 2);
        backgroundImage.setLayoutY(backgroundImagePY * ScreenUtilities.getCurrentHeight() / 100 - backgroundImage.getFitHeight() / 2);

        //--------------------------------------------------RESOLUTION TEXT---------------------------------------------
        /*if (ScreenUtilities.getCurrentHeight() == ScreenUtilities.get4KHeight()) {
            System.out.println("4K !");

        } else if (ScreenUtilities.getCurrentHeight() == ScreenUtilities.getQHDHeight()) {
            System.out.println("QHD !");
            //resolutionTextImage.setImage(ImageLoader.loadImage("resources/images/texts/2560x1440.png"));
        } else if (ScreenUtilities.getCurrentHeight() == ScreenUtilities.getFHDHeight()) {
            System.out.println("FHD !");
            //resolutionTextImage.setImage(ImageLoader.loadImage("resources/images/texts/1920x1080.png"));
        } else if (ScreenUtilities.getCurrentHeight() == ScreenUtilities.getHDPHeight()) {
            System.out.println("HDP !");
            //resolutionTextImage.setImage(ImageLoader.loadImage("resources/images/texts/1600x900.png"));
        } else if (ScreenUtilities.getCurrentHeight() == ScreenUtilities.getHDHeight()) {
            System.out.println("HD !");
            //resolutionTextImage.setImage(ImageLoader.loadImage("resources/images/texts/1280x720.png"));
        } else {
            System.out.println("Resolution text image not found");
            System.exit(-1);
        }*/

        //System.out.println(resolutionTextImage.getFitWidth() + " | " + resolutionTextImage.getFitHeight());
        resolutionTextImage.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        resolutionTextImage.setScaleY(ScreenUtilities.getCurrentScaleFactor());
        //System.out.println(resolutionTextImage.getFitWidth() + " | " + resolutionTextImage.getFitHeight());
        //System.out.println(resolutionTextImage.getFitWidth() * ScreenUtilities.getCurrentScaleFactor() + " | " + resolutionTextImage.getFitHeight() * ScreenUtilities.getCurrentScaleFactor());
        resolutionTextImage.setLayoutX(resolutionTextImagePX * ScreenUtilities.getCurrentWidth() / 100 - resolutionTextImage.getFitWidth() / 2);
        resolutionTextImage.setLayoutY(resolutionTextImagePY * ScreenUtilities.getCurrentHeight() / 100 - resolutionTextImage.getFitHeight() / 2);
        //System.out.println(resolutionTextImage.getLayoutX() + " | " + resolutionTextImage.getLayoutY());

        //--------------------------------------------------RESOLUTION LEFT ARROW---------------------------------------
        //resolutionLeftArrowButton.setImage(ImageLoader.loadImage("resources/images/buttons/leftArrowButton.png"));
        resolutionLeftArrowButton.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        resolutionLeftArrowButton.setScaleY(ScreenUtilities.getCurrentScaleFactor());
        resolutionLeftArrowButton.setLayoutX(resolutionLeftArrowButtonPX * ScreenUtilities.getCurrentWidth() / 100 - resolutionLeftArrowButton.getFitWidth() / 2);
        resolutionLeftArrowButton.setLayoutY(resolutionLeftArrowButtonPY * ScreenUtilities.getCurrentHeight() / 100 - resolutionLeftArrowButton.getFitHeight() / 2);

        //--------------------------------------------------RESOLUTION RIGHT ARROW--------------------------------------
        //resolutionRightArrowButton.setImage(ImageLoader.loadImage("resources/images/buttons/rightArrowButton.png"));
        resolutionRightArrowButton.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        resolutionRightArrowButton.setScaleY(ScreenUtilities.getCurrentScaleFactor());
        resolutionRightArrowButton.setLayoutX(resolutionRightArrowButtonPX * ScreenUtilities.getCurrentWidth() / 100 - resolutionRightArrowButton.getFitWidth() / 2);
        resolutionRightArrowButton.setLayoutY(resolutionRightArrowButtonPY * ScreenUtilities.getCurrentHeight() / 100 - resolutionRightArrowButton.getFitHeight() / 2);

        //--------------------------------------------------SCREEN MODE TEXT--------------------------------------------
        screenModeTextImage.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        screenModeTextImage.setScaleY(ScreenUtilities.getCurrentScaleFactor());
        screenModeTextImage.setLayoutX(screenModeTextImagePX * ScreenUtilities.getCurrentWidth() / 100 - screenModeTextImage.getFitWidth() / 2);
        screenModeTextImage.setLayoutY(screenModeTextImagePY * ScreenUtilities.getCurrentHeight() / 100 - screenModeTextImage.getFitHeight() / 2);

        //--------------------------------------------------RESOLUTION LEFT ARROW---------------------------------------
        //resolutionLeftArrowButton.setImage(ImageLoader.loadImage("resources/images/buttons/leftArrowButton.png"));
        screenModeLeftArrowButton.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        screenModeLeftArrowButton.setScaleY(ScreenUtilities.getCurrentScaleFactor());
        screenModeLeftArrowButton.setLayoutX(screenModeLeftArrowButtonPX * ScreenUtilities.getCurrentWidth() / 100 - screenModeLeftArrowButton.getFitWidth() / 2);
        screenModeLeftArrowButton.setLayoutY(screenModeLeftArrowButtonPY * ScreenUtilities.getCurrentHeight() / 100 - screenModeLeftArrowButton.getFitHeight() / 2);

        //--------------------------------------------------RESOLUTION RIGHT ARROW--------------------------------------
        //resolutionRightArrowButton.setImage(ImageLoader.loadImage("resources/images/buttons/rightArrowButton.png"));
        screenModeRightArrowButton.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        screenModeRightArrowButton.setScaleY(ScreenUtilities.getCurrentScaleFactor());
        screenModeRightArrowButton.setLayoutX(screenModeRightArrowButtonPX * ScreenUtilities.getCurrentWidth() / 100 - screenModeRightArrowButton.getFitWidth() / 2);
        screenModeRightArrowButton.setLayoutY(screenModeRightArrowButtonPY * ScreenUtilities.getCurrentHeight() / 100 - screenModeRightArrowButton.getFitHeight() / 2);

    }

}
