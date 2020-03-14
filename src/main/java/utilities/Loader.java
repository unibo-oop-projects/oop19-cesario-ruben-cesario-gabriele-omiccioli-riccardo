package utilities;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * Provides several methods for loading or reloading objects.
 */
public interface Loader {

    /**
     * Loads and returns the Image specified in the path.
     * @param path
     * @return the Image specified in the path.
     */
    Image loadImage(String path);

    /**
     * Loads and returns the ImageView specified in the path.
     * @param path
     * @return the ImageView specified in the path.
     */
    ImageView loadImageView(String path);

    /**
     * Changes the image in the imageView with the image specified in the path and sets 
     * fitWidth and fitHeight respectively with the width and height of the loaded image.
     * @param path
     * @param imageView
     */
    void changeImageView(String path, ImageView imageView);

}
