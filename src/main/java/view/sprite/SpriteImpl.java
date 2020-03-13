package view.sprite;

import java.io.File;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * 
 * @author Ruben
 *
 */
public class SpriteImpl extends ViewComponentImpl implements Sprite {

    private Image image;
    private final ImageView component;
    
    public SpriteImpl(final ImageView component, final double xPosition, final double yPosition) {
        super(xPosition, yPosition);
        this.component = component;
    }
    
    public SpriteImpl(final ImageView component, final double xPosition, final double yPosition, final String path) {
        super(xPosition, yPosition);
        this.component = component;
        setImage(path);
    }

    public ImageView getComponent() {
        return component;
    }

    public Image getImage() {
        return image;
    }

    /**
     * {@inheritDoc}
     */
    public void setImage(final String path) {
        this.image = new Image((new File(path)).toURI().toString());
    }
    
    /**
     * {@inheritDoc}
     */
    public void loadCurrentImage() {
        if (this.image.getUrl() == null)
            throw new NullPointerException("No image is loaded.");
        this.component.setImage(this.image);
        
    }
}
