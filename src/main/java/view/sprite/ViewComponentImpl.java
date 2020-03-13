package view.sprite;

/**
 * 
 * @author Ruben
 *
 */
public class ViewComponentImpl implements ViewComponent {

    private double xPosition;
    private double yPosition;
    
    public ViewComponentImpl(final double xPosition, final double yPosition) {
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
    public void changePosition(final double xPosition, final double yPosition) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
    }
    
}
