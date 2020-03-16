package view;

import javafx.fxml.FXML;
import javafx.scene.shape.Rectangle;
import utilities.ui.ScreenUtilities;

/**
 * The Controller related to the arena.fxml GUI.
 */
public final class ArenaUIController {

    @FXML
    private Rectangle background;

    public void draw() {
        background.resize(ScreenUtilities.getCurrentWidth(), ScreenUtilities.getCurrentHeight());
    }

}
