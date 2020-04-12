package utilities.ui;

import java.io.IOException;
import java.util.EnumMap;
import java.util.Map;
import java.util.Set;

import application.Main;
import javafx.fxml.FXMLLoader;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import utilities.exception.IllegalInitializationException;

/**
 * Provides methods for loading or reloading objects.
 */
public final class Loader {

    private static final Map<ImageID, Image> IMAGE_TABLE = new EnumMap<>(ImageID.class);

    static {
        initializeData();
    }

    private Loader() { }

    /**
     * Loads the FXML file and sets it in the root of the scene.
     * @param path The path of the FXML file.
     * @return The fxmlLoader used to load the FXML file.
     * @throws IOException
     */
    public static FXMLLoader loadFXML(final String path) throws IOException {
        final FXMLLoader fxmlLoader = new FXMLLoader(ClassLoader.getSystemResource(path));
        Main.getScene().setRoot(fxmlLoader.load());
        return fxmlLoader;
    }

    /**
     * Loads and returns the Image specified in the path.
     * @param path
     * @return the Image specified in the path.
     */
    public static Image loadImage(final String path) {
        //return new Image(new File(path).toURI().toString());
        return new Image(ClassLoader.getSystemResource(path).toString());
    }

    /**
     * Returns the Image specified by the specified id.
     * @param imageID
     * @return the Image specified in the path.
     */
    public static Image loadImage(final ImageID imageID) {
        //return new Image(new File(path).toURI().toString());
        return IMAGE_TABLE.get(imageID);
    }

    /**
     * Loads and returns the ImageView specified in the path.
     * @param imageID
     * @return the ImageView specified in the path.
     */
    public static ImageView loadImageView(final ImageID imageID) {
        final Image image = loadImage(imageID);
        final ImageView imageView = new ImageView();
        imageView.setImage(image);
        imageView.setFitWidth(image.getWidth());
        imageView.setFitHeight(image.getHeight());
        return imageView;
    }

    /**
     * Loads and returns the ImageView specified in the path but already resized to the correct scale.
     * @param imageID
     * @return the ImageView specified in the path.
     */
    public static ImageView loadResizeImageView(final ImageID imageID) {
        final ImageView imageView = loadImageView(imageID);
        imageView.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        imageView.setScaleY(ScreenUtilities.getCurrentScaleFactor());
        imageView.setFitWidth(imageView.getFitWidth() * ScreenUtilities.getCurrentScaleFactor());
        imageView.setFitHeight(imageView.getFitHeight() * ScreenUtilities.getCurrentScaleFactor());
        return imageView;
    }

    /**
     * Changes the image in the imageView with the image specified in the path and sets 
     * fitWidth and fitHeight respectively with the width and height of the loaded image.
     * @param imageID
     * @param imageView
     */
    public static void changeImageView(final ImageID imageID, final ImageView imageView) {
        final Image image = loadImage(imageID);
        imageView.setImage(image);
        imageView.setFitWidth(image.getWidth());
        imageView.setFitHeight(image.getHeight());
    }

    private static void initializeData() {
        IMAGE_TABLE.putAll(Map.ofEntries(
                Map.entry(ImageID.DEFAULT, Loader.loadImage("images/spaceships/reference.png")),

                Map.entry(ImageID.BACKGROUND_INITIAL_MENU, Loader.loadImage("images/initialMenuBackground.png")),
                Map.entry(ImageID.BACKGROUND_MAIN_MENU, Loader.loadImage("images/mainMenuBackground.png")),
                Map.entry(ImageID.BACKGROUND_MENU, Loader.loadImage("images/menuBackground.png")),

                Map.entry(ImageID.BUTTON_START, Loader.loadImage("images/buttons/startButton.png")),
                Map.entry(ImageID.BUTTON_LEADERBOARD, Loader.loadImage("images/buttons/leaderboardButton.png")),
                Map.entry(ImageID.BUTTON_OPTIONS, Loader.loadImage("images/buttons/optionsButton.png")),
                Map.entry(ImageID.BUTTON_QUIT, Loader.loadImage("images/buttons/quitButton.png")),
                Map.entry(ImageID.BUTTON_YES, Loader.loadImage("images/buttons/yesButton.png")),
                Map.entry(ImageID.BUTTON_NO, Loader.loadImage("images/buttons/noButton.png")),
                Map.entry(ImageID.BUTTON_OK, Loader.loadImage("images/buttons/okButton.png")),
                Map.entry(ImageID.BUTTON_BACK, Loader.loadImage("images/buttons/backButton.png")),
                Map.entry(ImageID.BUTTON_RADIO, Loader.loadImage("images/buttons/radioButton.png")),
                Map.entry(ImageID.BUTTON_PLUS, Loader.loadImage("images/buttons/plusButton.png")),
                Map.entry(ImageID.BUTTON_MINUS, Loader.loadImage("images/buttons/minusButton.png")),
                Map.entry(ImageID.BUTTON_RIGHTARROW, Loader.loadImage("images/buttons/rightArrowButton.png")),
                Map.entry(ImageID.BUTTON_LEFTARROW, Loader.loadImage("images/buttons/leftArrowButton.png")),

                Map.entry(ImageID.MOUSE_POINTER, Loader.loadImage("images/mousePointer.png")),
                Map.entry(ImageID.MOUSE_OVER, Loader.loadImage("images/mouseOver.png")),

                Map.entry(ImageID.TEXT_1280X720, Loader.loadImage("images/texts/1280x720Text.png")),
                Map.entry(ImageID.TEXT_1600X900, Loader.loadImage("images/texts/1600x900Text.png")),
                Map.entry(ImageID.TEXT_1920X1080, Loader.loadImage("images/texts/1920x1080Text.png")),
                Map.entry(ImageID.TEXT_2560X1440, Loader.loadImage("images/texts/2560x1440Text.png")),
                Map.entry(ImageID.TEXT_3840X2160, Loader.loadImage("images/texts/3840x2160Text.png")),
                Map.entry(ImageID.TEXT_MUSIC, Loader.loadImage("images/texts/musicText.png")),
                Map.entry(ImageID.TEXT_AUDIOVOLUME, Loader.loadImage("images/texts/audioVolText.png")),
                Map.entry(ImageID.TEXT_FULLSCREEN, Loader.loadImage("images/texts/fullscreenText.png")),
                Map.entry(ImageID.TEXT_WINDOWED, Loader.loadImage("images/texts/windowedText.png")),
                Map.entry(ImageID.TEXT_QUIT, Loader.loadImage("images/texts/quitText.png")),

                Map.entry(ImageID.WINDOW_QUITMENU, Loader.loadImage("images/quitMenu.png")),

                Map.entry(ImageID.OBJECT_BONUS, Loader.loadImage("images/objects/bonus.png")),
                Map.entry(ImageID.OBJECT_CROSSHAIR, Loader.loadImage("images/objects/crosshair.png")),
                Map.entry(ImageID.OBJECT_ENEMY_THRUSTER, Loader.loadImage("images/objects/enemy_thruster.png")),
                Map.entry(ImageID.OBJECT_PLAYER_THRUSTER, Loader.loadImage("images/objects/player_thruster.png")),

                Map.entry(ImageID.SPACESHIP_ENEMY_FIGHTER, Loader.loadImage("images/spaceships/enemy_spaceship_1.png")),
                Map.entry(ImageID.SPACESHIP_ENEMY_JUGGERNAUT, Loader.loadImage("images/spaceships/enemy_spaceship_2.png")),
                Map.entry(ImageID.SPACESHIP_PLAYER_FIGHTER, Loader.loadImage("images/spaceships/player_spaceship_1.png")),
                Map.entry(ImageID.SPACESHIP_PLAYER_JUGGERNAUT, Loader.loadImage("images/spaceships/player_spaceship_2.png")),
                Map.entry(ImageID.SPACESHIP_PLAYER_CUTTER, Loader.loadImage("images/spaceships/player_spaceship_3.png")),
                Map.entry(ImageID.SPACESHIP_EASTER_EGG, Loader.loadImage("images/spaceships/easter_egg_ship.png")),

                Map.entry(ImageID.PROJECTILE_ENEMY_1, Loader.loadImage("images/objects/enemy_projectile.png")),
                Map.entry(ImageID.PROJECTILE_PLAYER_1, Loader.loadImage("images/objects/player_projectile.png")),

                Map.entry(ImageID.TEST_SPACESHIP_ENEMY_1, Loader.loadImage("images/spaceships/enemy_spaceship_1_test.png")),
                Map.entry(ImageID.TEST_SPACESHIP_ENEMY_2, Loader.loadImage("images/spaceships/enemy_spaceship_1_test.png")),
                Map.entry(ImageID.TEST_SPACESHIP_PLAYER_1, Loader.loadImage("images/spaceships/player_spaceship_1_test.png")),
                Map.entry(ImageID.TEST_SPACESHIP_PLAYER_2, Loader.loadImage("images/spaceships/player_spaceship_2_test.png")),
                Map.entry(ImageID.TEST_SPACESHIP_PLAYER_3, Loader.loadImage("images/spaceships/player_spaceship_3_test.png"))
        ));
        if (!IMAGE_TABLE.keySet().containsAll(Set.of(ImageID.values()))) {
            throw new IllegalInitializationException("Loader.initializeData: the image table doesn't have a key for each possible ImageID.");
        }
    }

    public enum ImageID {

        DEFAULT,

        BACKGROUND_INITIAL_MENU,
        BACKGROUND_MAIN_MENU,
        BACKGROUND_MENU,

        BUTTON_START,
        BUTTON_LEADERBOARD,
        BUTTON_OPTIONS,
        BUTTON_QUIT,
        BUTTON_YES,
        BUTTON_NO,
        BUTTON_OK,
        BUTTON_BACK,
        BUTTON_RADIO,
        BUTTON_PLUS,
        BUTTON_MINUS,
        BUTTON_RIGHTARROW,
        BUTTON_LEFTARROW,

        MOUSE_POINTER,
        MOUSE_OVER,

        TEXT_1280X720,
        TEXT_1600X900,
        TEXT_1920X1080,
        TEXT_2560X1440,
        TEXT_3840X2160,
        TEXT_MUSIC,
        TEXT_AUDIOVOLUME,
        TEXT_FULLSCREEN,
        TEXT_WINDOWED,
        TEXT_QUIT,

        WINDOW_QUITMENU,

        OBJECT_BONUS,
        OBJECT_CROSSHAIR,
        OBJECT_ENEMY_THRUSTER,
        OBJECT_PLAYER_THRUSTER,

        PROJECTILE_ENEMY_1,
        PROJECTILE_PLAYER_1,

        SPACESHIP_ENEMY_FIGHTER,
        SPACESHIP_ENEMY_JUGGERNAUT,
        //TODO: SPACESHIP_ENEMY_CUTTER,
        SPACESHIP_PLAYER_FIGHTER,
        SPACESHIP_PLAYER_JUGGERNAUT,
        SPACESHIP_PLAYER_CUTTER,
        SPACESHIP_EASTER_EGG,

        TEST_SPACESHIP_ENEMY_1,
        TEST_SPACESHIP_ENEMY_2,
        TEST_SPACESHIP_PLAYER_1,
        TEST_SPACESHIP_PLAYER_2,
        TEST_SPACESHIP_PLAYER_3

    }

}
