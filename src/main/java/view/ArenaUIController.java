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
        System.out.println(background.getScaleX() + " | " + background.getScaleY());
        System.out.println(background.getWidth() + " | " + background.getHeight());
        System.out.println(background.getLayoutX() + " | " + background.getLayoutY());
        System.out.println(background.getX() + " | " + background.getY() + "\n");
        background.setScaleX(0.5);
        background.setScaleY(0.5);
        background.setLayoutX(0);
        background.setLayoutY(0);
        background.setX(0);
        background.setY(0);
        System.out.println(background.getScaleX() + " | " + background.getScaleY());
        System.out.println(background.getWidth() + " | " + background.getHeight());
        System.out.println(background.getLayoutX() + " | " + background.getLayoutY());
        System.out.println(background.getX() + " | " + background.getY());

        /*ImageView image1 = new ImageView();
        image1.setImage(utilities.ui.Loader.loadImage("/resources/images/spaceships/player_spaceship.png"));
        utilities.ui.UIUtilities.resizeAndReposition(image1, 10, 10);
        panel.getChildren().add(image1);
        ImageView image2 = new ImageView();
        image2.setImage(utilities.ui.Loader.loadImage("/resources/images/spaceships/player_spaceship.png"));
        utilities.ui.UIUtilities.resizeAndReposition(image2, 30, 30);
        panel.getChildren().add(image2);*/
    }

}
