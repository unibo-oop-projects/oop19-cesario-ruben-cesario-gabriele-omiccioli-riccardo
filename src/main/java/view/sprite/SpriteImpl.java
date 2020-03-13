package view.sprite;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class SpriteImpl extends ViewComponentImpl implements Sprite {

    private Image image;
    
    public SpriteImpl(ImageView component, double xPosition, double yPosition) {
        super(component, xPosition, yPosition);
    }
    
    public SpriteImpl(ImageView component, double xPosition, double yPosition, Image image) {
        super(component, xPosition, yPosition);
        this.image = image;
    }

    public Image getImage() {
        return image;
    }

    public void setImage(Image image) {
        this.image = image;
    }
    
    
}
