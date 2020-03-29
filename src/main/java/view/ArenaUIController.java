package view;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import model.entity.MovingEntity;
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

    // This function resizes and reposition all elements when the related FXML file is loaded to adapt them to the resolution of the game
    public void draw() {
        UIUtilities.resizeAndReposition(panel, background);
        background.setStrokeWidth(background.getStrokeWidth() * ScreenUtilities.getCurrentScaleFactor());
        cache.put("reference", utilities.ui.Loader.loadResizeImageView("resources/images/spaceships/reference.png"));
        cache.put("playerShip", utilities.ui.Loader.loadResizeImageView("resources/images/spaceships/player_spaceship.png"));
        cache.put("enemyShip1", utilities.ui.Loader.loadResizeImageView("resources/images/spaceships/enemy_spaceship_1.png"));
        cache.put("enemyShip2", utilities.ui.Loader.loadResizeImageView("resources/images/spaceships/enemy_spaceship_2.png"));
        cache.put("playerProjectile", utilities.ui.Loader.loadResizeImageView("resources/images/objects/player_projectile.png"));
        cache.put("enemyProjectile", utilities.ui.Loader.loadResizeImageView("resources/images/objects/enemy_projectile.png"));
        cache.put("bonus", utilities.ui.Loader.loadResizeImageView("resources/images/objects/bonus.png"));

        final ImageView reference = new ImageView();
        reference.setImage(cache.get("reference").getImage());
        reference.setFitWidth(reference.getImage().getWidth() * ScreenUtilities.getCurrentScaleFactor());
        reference.setFitHeight(reference.getImage().getHeight() * ScreenUtilities.getCurrentScaleFactor());
        reference.setX(reference.getFitWidth() / 2 + background.getStrokeWidth());
        reference.setY(reference.getFitHeight() / 2 + background.getStrokeWidth());
        UIUtilities.reposition(reference, 0, 0);
        list.add(reference);

        final ImageView playerShip = new ImageView();
        playerShip.setImage(cache.get("playerShip").getImage());
        playerShip.setFitWidth(playerShip.getImage().getWidth() * ScreenUtilities.getCurrentScaleFactor());
        playerShip.setFitHeight(playerShip.getImage().getHeight() * ScreenUtilities.getCurrentScaleFactor());
        playerShip.setX(playerShip.getFitWidth() / 2 + background.getStrokeWidth());
        playerShip.setY(playerShip.getFitHeight() / 2 + background.getStrokeWidth());
        UIUtilities.reposition(playerShip, 0, 0);
        list.add(playerShip);

        list.forEach((component) -> panel.getChildren().add(component));
    }

    /**
     * Updates each game element in the panel with the correct position and angle according to the entities in the stage.
     */
    public void refresh() {
        list.forEach((component) -> panel.getChildren().remove(component));

        stageRef.enemies().forEach((enemy) -> {
            refreshImageView(enemy, "enemyShip1");
        });

        stageRef.projectiles().forEach((projectile) -> {
            refreshImageView(projectile, "enemyProjectile");
        });

        refreshImageView(stageRef.player(), "playerShip");

        list.forEach((component) -> panel.getChildren().add(component));
    }

    /**
     * Create a new ImageView with position and angle read by the entity passed at the method and adds the ImageView to the ImageView list.
     * @param entity
     * @param type The key corresponding to the image in the cache.
     */
    private void refreshImageView(final MovingEntity entity, final String type) {
        final ImageView component = new ImageView();
        component.setImage(cache.get(type).getImage());
        component.setFitWidth(component.getImage().getWidth() * ScreenUtilities.getCurrentScaleFactor());
        component.setFitHeight(component.getImage().getHeight() * ScreenUtilities.getCurrentScaleFactor());
        component.setX(component.getFitWidth() / 2 + background.getStrokeWidth());
        component.setY(component.getFitHeight() / 2 + background.getStrokeWidth());
        component.setRotate(entity.getRotation());
        UIUtilities.reposition(component, entity.getPosition().getX(), entity.getPosition().getY());
        list.add(component);
    }

}
