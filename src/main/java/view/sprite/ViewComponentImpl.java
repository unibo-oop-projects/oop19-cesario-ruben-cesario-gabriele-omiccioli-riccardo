package view.sprite;

public class ViewComponentImpl implements ViewComponent {

    private double xPosition;
    private double yPosition;
    
    public ViewComponentImpl(final double xPosition, final double yPosition) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
    }

    public final double getxPosition() {
        return xPosition;
    }


    public final double getyPosition() {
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
