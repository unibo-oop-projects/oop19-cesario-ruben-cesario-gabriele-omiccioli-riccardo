package view.sprite;

import javafx.scene.control.Label;

public class LabelImpl extends ViewComponentImpl {

    private final Label component;
    
    public LabelImpl(Label component, double xPosition, double yPosition) {
        super(xPosition, yPosition);
        this.component = component;
    }
    
    

}
