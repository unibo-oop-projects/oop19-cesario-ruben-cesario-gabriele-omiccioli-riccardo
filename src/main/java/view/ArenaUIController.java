package view;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import utilities.ui.ScreenUtilities;

/**
 * The Controller related to the arena.fxml GUI.
 */
public final class ArenaUIController {

    @FXML
    private Pane panel;

    @FXML
    private Rectangle background;

    public void draw() {
        background.setWidth(ScreenUtilities.getCurrentWidth());
        background.setHeight(ScreenUtilities.getCurrentHeight());

        ImageView image1 = utilities.ui.Loader.loadImageView("resources/images/spaceships/player_spaceship.png");
        utilities.ui.UIUtilities.resizeAndReposition(image1, 10, 10);
        panel.getChildren().add(image1);

        ImageView image2 = utilities.ui.Loader.loadImageView("resources/images/spaceships/enemy_spaceship_1.png");
        utilities.ui.UIUtilities.resizeAndReposition(image2, 20, 10);
        panel.getChildren().add(image2);

        ImageView image3 = utilities.ui.Loader.loadImageView("resources/images/spaceships/enemy_spaceship_2.png");
        utilities.ui.UIUtilities.resizeAndReposition(image3, 30, 10);
        panel.getChildren().add(image3);

    }

}
