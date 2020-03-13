package view.sprite;

import javafx.scene.control.Label;

/**
 * 
 * @author Ruben
 *
 */
public class LabelImpl extends ViewComponentImpl {

    private final Label component;
    
    public LabelImpl(final Label component, final double xPosition, final double yPosition) {
        super(xPosition, yPosition);
        this.component = component;
    }

    public Label getComponent() {
        return component;
    }
    
}
