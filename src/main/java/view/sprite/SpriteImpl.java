package view.sprite;

import java.io.File;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * 
 * @author Ruben
 *
 */
public class SpriteImpl implements Sprite {

    private final ImageView image;
    private File file;
    
    public SpriteImpl(ImageView image) {
        this.image = image;
    }

    public ImageView getImage() {
        return image;
    }

    public File getFile() {
        return file;
    }
    
    /**
     * {@inheritDoc}
     */
    public Image loadImage(String path) {
        return new Image(new File(path).toURI().toString());
    }
    
}
