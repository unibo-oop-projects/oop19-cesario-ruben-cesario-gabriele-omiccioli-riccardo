package view.sprite;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class SpriteImpl extends ViewComponentImpl implements Sprite {

    private Image image;
    private final ImageView component;
    
    public SpriteImpl(final ImageView component, final double xPosition, final double yPosition) {
        super(xPosition, yPosition);
        this.component = component;
    }
    
    public SpriteImpl(final ImageView component, final double xPosition, final double yPosition, final Image image) {
        super(xPosition, yPosition);
        this.component = component;
        this.image = image;
    }

    public ImageView getComponent() {
        return component;
    }

    public Image getImage() {
        return image;
    }

    public void setImage(final Image image) {
        this.image = image;
    }
    
    
}
