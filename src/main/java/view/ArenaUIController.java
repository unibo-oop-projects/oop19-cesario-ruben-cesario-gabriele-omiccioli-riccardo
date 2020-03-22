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
        System.out.println(background.xProperty() + " | " + background.yProperty() + "\n");

        background.setWidth(ScreenUtilities.getCurrentWidth());
        background.setHeight(ScreenUtilities.getCurrentHeight());

        System.out.println(background.getScaleX() + " | " + background.getScaleY());
        System.out.println(background.getWidth() + " | " + background.getHeight());
        System.out.println(background.getLayoutX() + " | " + background.getLayoutY());
        System.out.println(background.getX() + " | " + background.getY());
        System.out.println(background.xProperty() + " | " + background.yProperty() + "\n");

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
