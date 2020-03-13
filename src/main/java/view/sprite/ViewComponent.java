package view.sprite;

public interface ViewComponent {

    /**
     * Change x and y positions of the component. 
     * They are in percentage relative to the stage.
     * @param xPosition
     * @param yPosition
     */
    void changePosition(double xPosition, double yPosition);
}
