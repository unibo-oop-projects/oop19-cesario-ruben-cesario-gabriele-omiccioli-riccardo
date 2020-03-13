package view.sprite;

/**
 * 
 * @author Ruben
 *
 */
public class ViewComponentImpl implements ViewComponent {

    private double xPosition;
    private double yPosition;
    
    public ViewComponentImpl(double xPosition, double yPosition) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
    }

    public double getxPosition() {
        return xPosition;
    }


    public double getyPosition() {
        return yPosition;
    }

    /**
     * {@inheritDoc}
     */
    public void changePosition(double xPosition, double yPosition) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
    }
    
}
