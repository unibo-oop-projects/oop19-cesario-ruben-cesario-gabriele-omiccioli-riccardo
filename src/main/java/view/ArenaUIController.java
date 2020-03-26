package view;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import model.stage.Stage;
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

    /* HashMap used to store the different images used in the game.
     * When it is necessary to load an ImageView it can be taken from this map which acts as a cache, thus improving performance.
     */
    private static Map<String, ImageView> cache = new HashMap<>();

    // The list of ImageViews to be displayed.
    private final List<ImageView> list = new ArrayList<>();

    // Reference to model.Stage
    private Stage stageRef;

    public void setStage(final Stage stage) {
        this.stageRef = stage;
    }

    public Stage getStage() {
        return this.stageRef;
    }

    // This function resizes and reposition all the elements when the related .fxml is loaded
    public void draw() {
        UIUtilities.resizeAndReposition(panel, background);
        cache.put("reference", utilities.ui.Loader.loadResizeImageView("resources/images/spaceships/reference.png"));
        cache.put("playerShip", utilities.ui.Loader.loadResizeImageView("resources/images/spaceships/player_spaceship.png"));
        cache.put("enemyShip1", utilities.ui.Loader.loadResizeImageView("resources/images/spaceships/enemy_spaceship_1.png"));
        cache.put("enemyShip2", utilities.ui.Loader.loadResizeImageView("resources/images/spaceships/enemy_spaceship_2.png"));
        cache.put("playerProjectile", utilities.ui.Loader.loadResizeImageView("resources/images/objects/player_projectile.png"));
        cache.put("enemyProjectile", utilities.ui.Loader.loadResizeImageView("resources/images/objects/enemy_projectile.png"));
        cache.put("bonus", utilities.ui.Loader.loadResizeImageView("resources/images/objects/bonus.png"));
        //printStatistics(cache.get("playerShip"));
        refresh();
    }

    public void refresh() {

            ImageView reference = new ImageView();
            reference.setImage(cache.get("reference").getImage());
            reference.setFitWidth(reference.getImage().getWidth() * ScreenUtilities.getCurrentScaleFactor());
            reference.setFitHeight(reference.getImage().getHeight() * ScreenUtilities.getCurrentScaleFactor());
            reference.setX(reference.getFitWidth() / 2 + background.getStrokeWidth());
            reference.setY(reference.getFitHeight() / 2 + background.getStrokeWidth());
            UIUtilities.reposition(reference, 0, 0);
            list.add(reference);

            ImageView playerShip = new ImageView();
            playerShip.setImage(cache.get("playerShip").getImage());
            playerShip.setFitWidth(playerShip.getImage().getWidth() * ScreenUtilities.getCurrentScaleFactor());
            playerShip.setFitHeight(playerShip.getImage().getHeight() * ScreenUtilities.getCurrentScaleFactor());
            playerShip.setX(playerShip.getFitWidth() / 2 + background.getStrokeWidth());
            playerShip.setY(playerShip.getFitHeight() / 2 + background.getStrokeWidth());
            UIUtilities.reposition(playerShip, 0, 20);
            list.add(playerShip);

            ImageView enemyShip1 = new ImageView();
            enemyShip1.setImage(cache.get("enemyShip1").getImage());
            enemyShip1.setFitWidth(enemyShip1.getImage().getWidth() * ScreenUtilities.getCurrentScaleFactor());
            enemyShip1.setFitHeight(enemyShip1.getImage().getHeight() * ScreenUtilities.getCurrentScaleFactor());
            enemyShip1.setX(enemyShip1.getFitWidth() / 2 + background.getStrokeWidth());
            enemyShip1.setY(enemyShip1.getFitHeight() / 2 + background.getStrokeWidth());
            UIUtilities.reposition(enemyShip1, 10, 20);
            list.add(enemyShip1);

            ImageView enemyShip2 = new ImageView();
            enemyShip2.setImage(cache.get("enemyShip2").getImage());
            enemyShip2.setFitWidth(enemyShip2.getImage().getWidth() * ScreenUtilities.getCurrentScaleFactor());
            enemyShip2.setFitHeight(enemyShip2.getImage().getHeight() * ScreenUtilities.getCurrentScaleFactor());
            enemyShip2.setX(enemyShip2.getFitWidth() / 2 + background.getStrokeWidth());
            enemyShip2.setY(enemyShip2.getFitHeight() / 2 + background.getStrokeWidth());
            UIUtilities.reposition(enemyShip2, 20, 20);
            list.add(enemyShip2);

            ImageView playerProjectile = new ImageView();
            playerProjectile.setImage(cache.get("playerProjectile").getImage());
            playerProjectile.setFitWidth(playerProjectile.getImage().getWidth() * ScreenUtilities.getCurrentScaleFactor());
            playerProjectile.setFitHeight(playerProjectile.getImage().getHeight() * ScreenUtilities.getCurrentScaleFactor());
            playerProjectile.setX(playerProjectile.getFitWidth() / 2 + background.getStrokeWidth());
            playerProjectile.setY(playerProjectile.getFitHeight() / 2 + background.getStrokeWidth());
            UIUtilities.reposition(playerProjectile, 0, 10);
            list.add(playerProjectile);

            ImageView enemyProjectile = new ImageView();
            enemyProjectile.setImage(cache.get("enemyProjectile").getImage());
            enemyProjectile.setFitWidth(enemyProjectile.getImage().getWidth() * ScreenUtilities.getCurrentScaleFactor());
            enemyProjectile.setFitHeight(enemyProjectile.getImage().getHeight() * ScreenUtilities.getCurrentScaleFactor());
            enemyProjectile.setX(enemyProjectile.getFitWidth() / 2 + background.getStrokeWidth());
            enemyProjectile.setY(enemyProjectile.getFitHeight() / 2 + background.getStrokeWidth());
            UIUtilities.reposition(enemyProjectile, 10, 10);
            list.add(enemyProjectile);

            ImageView bonus = new ImageView();
            bonus.setImage(cache.get("bonus").getImage());
            bonus.setFitWidth(bonus.getImage().getWidth() * ScreenUtilities.getCurrentScaleFactor());
            bonus.setFitHeight(bonus.getImage().getHeight() * ScreenUtilities.getCurrentScaleFactor());
            bonus.setX(bonus.getFitWidth() / 2 + background.getStrokeWidth());
            bonus.setY(bonus.getFitHeight() / 2 + background.getStrokeWidth());
            UIUtilities.reposition(bonus, 20, 10);
            list.add(bonus);

            list.forEach((component) -> panel.getChildren().add(component));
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
