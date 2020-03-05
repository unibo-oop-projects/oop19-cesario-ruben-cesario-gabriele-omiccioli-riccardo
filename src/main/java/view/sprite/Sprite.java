package view.sprite;

import javafx.scene.image.Image;

/**
 * 	Models an image referred to an entity in this game.
 */
public interface Sprite {

    /**
     * Load an Image from a specific path
     * @param path the path from where the image is loaded
     * @return the image associated to the path
     */
    public Image loadImage(String path);
}
