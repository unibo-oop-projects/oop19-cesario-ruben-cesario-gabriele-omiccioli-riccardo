package view;

import java.util.HashMap;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import utilities.ui.ScreenUtilities;
import utilities.ui.UIUtilities;

/**
 * The Controller related to the arena.fxml GUI.
 */
public final class ArenaUIController {

    @FXML
    private Pane panel;

    @FXML
    private Rectangle background;

    //private ImageView playerShip = utilities.ui.Loader.loadImageView("resources/images/spaceships/player_spaceship.png");
    //private ImageView enemyShip1 = utilities.ui.Loader.loadImageView("resources/images/spaceships/enemy_spaceship_1.png");
    //private ImageView enemyShip2 = utilities.ui.Loader.loadImageView("resources/images/spaceships/enemy_spaceship_2.png");
    private static HashMap<String, ImageView> cache = new HashMap<String, ImageView>();

    public void draw() {
        background.setWidth(ScreenUtilities.getCurrentWidth());
        background.setHeight(ScreenUtilities.getCurrentHeight());

        cache.put("reference", utilities.ui.Loader.loadResizeImageView("resources/images/spaceships/reference.png"));
        cache.put("playerShip", utilities.ui.Loader.loadResizeImageView("resources/images/spaceships/player_spaceship.png"));
        cache.put("enemyShip1", utilities.ui.Loader.loadResizeImageView("resources/images/spaceships/enemy_spaceship_1.png"));
        cache.put("enemyShip2", utilities.ui.Loader.loadResizeImageView("resources/images/spaceships/enemy_spaceship_2.png"));

        //printStatistics(cache.get("playerShip"));

        refresh();
    }

    public void refresh() {
        //List<ImageView> list = new ArrayList<ImageView>();

            ImageView reference = new ImageView();
            reference.setImage(cache.get("reference").getImage());
            reference.setFitWidth(reference.getImage().getWidth() * ScreenUtilities.getCurrentScaleFactor());
            reference.setFitHeight(reference.getImage().getHeight() * ScreenUtilities.getCurrentScaleFactor());
            reference.setX(reference.getFitWidth() / 2 + background.getStrokeWidth());
            reference.setY(reference.getFitHeight() / 2 + background.getStrokeWidth());
            UIUtilities.reposition(reference, 0, 0);

            ImageView ship = new ImageView();
            ship.setImage(cache.get("playerShip").getImage());
            ship.setFitWidth(ship.getImage().getWidth() * ScreenUtilities.getCurrentScaleFactor());
            ship.setFitHeight(ship.getImage().getHeight() * ScreenUtilities.getCurrentScaleFactor());
            ship.setX(ship.getFitWidth() / 2 + background.getStrokeWidth());
            ship.setY(ship.getFitHeight() / 2 + background.getStrokeWidth());
            UIUtilities.reposition(ship, 0, 0);

            panel.getChildren().add(reference);
            panel.getChildren().add(ship);
            //list.add(ship);

            //list.forEach((ship) -> panel.getChildren().add(ship));
            //panel.getChildren().add(ship);
            //panel.getChildren().remove(reference);
    }

    private void printStatistics(final ImageView component) {
        System.out.println("X: " + component.getX() + "    Y: " + component.getY());
        System.out.println("LayoutX: " + component.getLayoutX() + "    LayoutY: " + component.getLayoutY());
        System.out.println("ScaleX: " + component.getScaleX() + "    ScaleY: " + component.getScaleY());
        System.out.println("FitWidth: " + component.getFitWidth() + "    FitHeight: " + component.getFitHeight() + "\n");
    }

}
