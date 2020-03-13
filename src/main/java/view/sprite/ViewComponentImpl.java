package view.sprite;

import javafx.scene.image.ImageView;

/**
 * 
 * @author Ruben
 *
 */
public class ViewComponentImpl implements ViewComponent {

    private final ImageView component;
    private double xPosition;
    private double yPosition;
    
    public ViewComponentImpl(ImageView component, double xPosition, double yPosition) {
        this.component = component;
    }

    public ImageView getComponent() {
        return component;
    }

    public double getxPosition() {
        return xPosition;
    }

    public void setxPosition(double xPosition) {
        this.xPosition = xPosition;
    }

    public double getyPosition() {
        return yPosition;
    }

    public void setyPosition(double yPosition) {
        this.yPosition = yPosition;
    }
    
    

}
