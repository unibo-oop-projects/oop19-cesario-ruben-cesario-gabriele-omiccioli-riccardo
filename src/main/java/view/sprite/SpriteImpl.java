package view.sprite;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class SpriteImpl extends ViewComponentImpl implements Sprite {

    private Image image;
    private ImageView component;
    
    public SpriteImpl(ImageView component, double xPosition, double yPosition) {
        super(xPosition, yPosition);
        this.component = component;
    }
    
    public SpriteImpl(ImageView component, double xPosition, double yPosition, Image image) {
        super(xPosition, yPosition);
        this.component = component;
        this.image = image;
    }

    public ImageView getComponent() {
        return component;
    }

    public void setComponent(ImageView component) {
        this.component = component;
    }

    public Image getImage() {
        return image;
    }

    public void setImage(Image image) {
        this.image = image;
    }
    
    
}
