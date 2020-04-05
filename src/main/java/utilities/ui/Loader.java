package utilities.ui;

import java.io.File;
import java.io.IOException;
import application.Main;
import javafx.fxml.FXMLLoader;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * Provides methods for loading or reloading objects.
 */
public final class Loader {

    private Loader() {
    }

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
     * Loads and returns the ImageView specified in the path.
     * @param path
     * @return the ImageView specified in the path.
     */
    public static ImageView loadImageView(final String path) {
        final Image image = loadImage(path);
        final ImageView imageView = new ImageView();
        imageView.setImage(image);
        imageView.setFitWidth(image.getWidth());
        imageView.setFitHeight(image.getHeight());
        return imageView;
    }

    /**
     * Loads and returns the ImageView specified in the path but already resized to the correct scale.
     * @param path
     * @return the ImageView specified in the path.
     */
    public static ImageView loadResizeImageView(final String path) {
        final ImageView imageView = loadImageView(path);
        imageView.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        imageView.setScaleY(ScreenUtilities.getCurrentScaleFactor());
        imageView.setFitWidth(imageView.getFitWidth() * ScreenUtilities.getCurrentScaleFactor());
        imageView.setFitHeight(imageView.getFitHeight() * ScreenUtilities.getCurrentScaleFactor());
        return imageView;
    }

    /**
     * Changes the image in the imageView with the image specified in the path and sets 
     * fitWidth and fitHeight respectively with the width and height of the loaded image.
     * @param path
     * @param imageView
     */
    public static void changeImageView(final String path, final ImageView imageView) {
        final Image image = loadImage(path);
        imageView.setImage(image);
        imageView.setFitWidth(image.getWidth());
        imageView.setFitHeight(image.getHeight());
    }

}
