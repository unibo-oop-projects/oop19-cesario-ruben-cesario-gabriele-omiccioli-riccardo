package utilities;

import java.io.File;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * Provides methods for loading or reloading objects.
 */
public final class Loader {

    private Loader() {
    }

    /**
     * Loads and returns the Image specified in the path.
     * @param path
     * @return the Image specified in the path.
     */
    public static Image loadImage(final String path) {
        final File file = new File(path);
        return new Image(file.toURI().toString());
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
