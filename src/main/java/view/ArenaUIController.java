package view;

import java.util.ArrayList;
import java.util.Map;

import application.Main;
import controller.stagehandler.StageHandlerImpl;
import java.util.HashMap;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import model.Stage;
import model.entity.MovingEntity;
import model.ship.basic.BasicEnemyShip;
import model.ship.basic.BasicPlayerShip;
import utilities.math.Point2D;
import utilities.math.Point2DImpl;
import utilities.ui.ScreenUtilities;
import utilities.ui.UIUtilities;

/**
 * The Controller related to the arena.fxml GUI.
 */
public final class ArenaUIController {

    // X and Y positions of the score label in percentage relative to the stage.
    private static final double SCORE_X = 50;
    private static final double SCORE_Y = 1;

    // X and Y positions of the level label in percentage relative to the stage.
    private static final double LEVEL_X = 82;
    private static final double LEVEL_Y = 97;

    // X and Y positions of the speed bar in percentage relative to the stage.
    private static final double SPEED_X = 12;
    private static final double SPEED_Y = 97;

    // X and Y positions of the health bar in percentage relative to the stage.
    private static final double HEALTH_X = 50;
    private static final double HEALTH_Y = 97;

    // Offset of the thrusters relative to the ImageView of the entities.
    private static final double THRUSTERS_OFFSET = 25;

    // Offset of the crosshair relative to the ImageView of the player.
    private static final double CROSSHAIR_OFFSET = 100;

    @FXML
    private Pane panel;

    @FXML
    private Rectangle background;

    @FXML
    private Label score;

    @FXML
    private Label level;

    @FXML
    private ProgressBar speed;

    @FXML
    private ProgressBar health;

    @FXML
    private ImageView pauseBackground;

    @FXML
    private Label pause;

    @FXML
    private ImageView resumeButton;

    /* HashMap used to store the different images used in the game
     * When it is necessary to load an ImageView it can be taken from this map which acts as a cache, thus improving performance
     */
    private static Map<String, ImageView> cache = new HashMap<>();

    // The list of entities ImageViews to be displayed
    private final List<ImageView> list = new ArrayList<>();

    // ImageViews list of graphics to be displayed
    private final List<ImageView> graphics = new ArrayList<>();

    private final List<Node> nodes = new ArrayList<>();

    // Reference to model.Stage
    private Stage stageRef;

    // Variable used to activate or deactivate the permanence of images on the screen
    private static Boolean trails = true;

    public void setStage(final Stage stage) {
        this.stageRef = stage;
    }

    public Stage getStage() {
        return this.stageRef;
    }

    public void initialize() {
        view.View.setArenaController(this);
        draw();
    }

    @FXML
    public void resumeButtonClicked() {
    }

    @FXML
    public void buttonMouseEntered() {
        Sound.play("mouseOver");
        Main.setCursorOver();
    }

    @FXML
    public void buttonMouseExited() {
        Main.setCursorPointer();
    }

    /**
     * This function resizes and reposition all elements when the related FXML file is loaded to adapt them to the resolution of the game.
     */
    public void draw() {
        UIUtilities.resizeAndReposition(panel, background);
        background.setStrokeWidth(background.getStrokeWidth() * ScreenUtilities.getCurrentScaleFactor());
        Font.loadFont(ClassLoader.getSystemResource("fonts/roboclonesemistraight.ttf").toString(), 0);
        UIUtilities.resizeAndReposition(score, SCORE_X, SCORE_Y);
        UIUtilities.resizeAndReposition(level, LEVEL_X, LEVEL_Y);
        UIUtilities.resizeAndReposition(speed, SPEED_X, SPEED_Y);
        UIUtilities.resizeAndReposition(health, HEALTH_X, HEALTH_Y);

        UIUtilities.resizeAndReposition(pauseBackground, 50, 40);
        UIUtilities.resizeAndReposition(pause, 50, 50);
        UIUtilities.resizeAndReposition(resumeButton, 50, 60);
        pauseBackground.setVisible(false);
        pause.setOpacity(0);
        resumeButton.setOpacity(0);

        cache.put("reference", utilities.ui.Loader.loadResizeImageView("images/spaceships/reference.png"));

        cache.put("playerShip1", utilities.ui.Loader.loadResizeImageView("images/spaceships/player_spaceship_1.png"));
        cache.put("playerShip2", utilities.ui.Loader.loadResizeImageView("images/spaceships/player_spaceship_2.png"));
        cache.put("playerShip3", utilities.ui.Loader.loadResizeImageView("images/spaceships/player_spaceship_3.png"));

        cache.put("enemyShip1", utilities.ui.Loader.loadResizeImageView("images/spaceships/enemy_spaceship_1.png"));
        cache.put("enemyShip2", utilities.ui.Loader.loadResizeImageView("images/spaceships/enemy_spaceship_2.png"));
        cache.put("easterEggShip", utilities.ui.Loader.loadResizeImageView("images/spaceships/easter_egg_ship.png"));

        cache.put("playerProjectile", utilities.ui.Loader.loadResizeImageView("images/objects/player_projectile.png"));
        cache.put("enemyProjectile", utilities.ui.Loader.loadResizeImageView("images/objects/enemy_projectile.png"));

        cache.put("bonus", utilities.ui.Loader.loadResizeImageView("images/objects/bonus.png"));

        cache.put("crosshair", utilities.ui.Loader.loadResizeImageView("images/objects/crosshair.png"));

        cache.put("playerThruster", utilities.ui.Loader.loadResizeImageView("images/objects/player_thruster.png"));
        cache.put("enemyThruster", utilities.ui.Loader.loadResizeImageView("images/objects/enemy_thruster.png"));

        View.reset();
    }

    /**
     * Updates each game element in the panel with the correct position and angle according to the entities in the stage.
     */
    public void refresh() {
        list.forEach((component) -> panel.getChildren().remove(component));
        graphics.forEach((component) -> panel.getChildren().remove(component));
        nodes.forEach((component) -> panel.getChildren().remove(component));
        if (trails) {
            list.clear();
            graphics.clear();
            nodes.clear();
        }

        stageRef.enemies().forEach((enemy) -> {
            if (View.isEasterEggs()) {
                refreshImageView(enemy, "easterEggShip");
            } else {
                refreshImageView(enemy, "enemyShip1");
            }
            entityCenteredImageView(enemy, "enemyThruster", THRUSTERS_OFFSET, 180, enemy.getSpeed().module());
            entityCenteredProgressBar(enemy, 40, 180, ((BasicEnemyShip) enemy).getHealth() / ((BasicEnemyShip) enemy).getMaxHealth());
        });

        stageRef.projectiles().forEach((projectile) -> {
            refreshImageView(projectile, "enemyProjectile");
        });

        refreshImageView(stageRef.player(), "playerShip3");
        entityCenteredImageView(stageRef.player(), "playerThruster", THRUSTERS_OFFSET, 180, stageRef.player().getSpeed().module());
        entityCenteredImageView(stageRef.player(), "crosshair", CROSSHAIR_OFFSET, 0, 1);

        nodes.forEach((component) -> panel.getChildren().add(component));
        graphics.forEach((component) -> panel.getChildren().add(component));
        list.forEach((component) -> panel.getChildren().add(component));

        score.setText(String.valueOf(stageRef.player().getPlayerScore().getTotalScore()));
        level.setText("LEVEL:  " + String.valueOf(stageRef.player().getPlayerScore().getLevelBeaten() + 1));
        //min(Amax/drag ; Vmax)
        //speed.setProgress(stageRef.player().getSpeed().module() / 1.2);
        speed.setProgress(stageRef.player().getSpeed().module()
                / Math.min(((BasicPlayerShip) stageRef.player()).getMaxAcceleration() / ((BasicPlayerShip) stageRef.player()).getDrag(), ((BasicPlayerShip) stageRef.player()).getMaxSpeed()));
        health.setProgress(((BasicPlayerShip) stageRef.player()).getHealth() / ((BasicPlayerShip) stageRef.player()).getMaxHealth());
        System.out.println("REFRESH");
    }

    /**
     * Create a new ImageView with position and angle read by the entity passed at the method and adds the ImageView to the ImageView list.
     * @param entity
     * @param type The key corresponding to the image in the cache
     */
    private void refreshImageView(final MovingEntity entity, final String type) {
        final ImageView component = new ImageView();
        component.setImage(cache.get(type).getImage());
        component.setFitWidth(component.getImage().getWidth() * ScreenUtilities.getCurrentScaleFactor());
        component.setFitHeight(component.getImage().getHeight() * ScreenUtilities.getCurrentScaleFactor());
        //component.setX(component.getFitWidth() / 2 + background.getStrokeWidth());
        //component.setY(component.getFitHeight() / 2 + background.getStrokeWidth());
        component.setX(ScreenUtilities.getCurrentWidth() * entity.getPosition().getX() / StageHandlerImpl.STAGE_WIDTH - component.getFitWidth() / 2 + background.getStrokeWidth());
        component.setY(ScreenUtilities.getCurrentHeight() * (StageHandlerImpl.STAGE_HEIGHT - entity.getPosition().getY()) / StageHandlerImpl.STAGE_HEIGHT 
                - component.getFitHeight() / 2 + background.getStrokeWidth());
        component.setRotate(Math.toDegrees(-entity.getRotation()) + 90);
        //UIUtilities.reposition(component, entity.getPosition().getX(), entity.getPosition().getY());
        list.add(component);
    }

    private Point2D getEntityArenaPosition(final MovingEntity entity) {
        Point2D position = new Point2DImpl();
        position.setX((ScreenUtilities.getCurrentWidth() * entity.getPosition().getX() / StageHandlerImpl.STAGE_WIDTH));
        position.setY((ScreenUtilities.getCurrentHeight() * (StageHandlerImpl.STAGE_HEIGHT - entity.getPosition().getY()) / StageHandlerImpl.STAGE_HEIGHT));
        return position;
    }

    private void entityCenteredImageView(final MovingEntity entity, final String type, final double offset, final double angle, final double opacity) {
        final ImageView component = new ImageView();
        component.setImage(cache.get(type).getImage());
        component.setX(getEntityArenaPosition(entity).getX() -  offset * Math.sin(entity.getRotation() + Math.toRadians(angle - 90)) - component.getImage().getWidth() / 2);
        component.setY(getEntityArenaPosition(entity).getY() -  offset * Math.cos(entity.getRotation() + Math.toRadians(angle - 90)) - component.getImage().getHeight() / 2);
        component.setRotate(Math.toDegrees(-entity.getRotation()) + 90);
        component.setOpacity(opacity);
        component.setScaleX(ScreenUtilities.getCurrentScaleFactor());
        component.setScaleY(ScreenUtilities.getCurrentScaleFactor());
        graphics.add(component);
    }

    private void entityCenteredProgressBar(final MovingEntity entity, final double offset, final double angle, final double value) {
        final ProgressBar component = new ProgressBar();
        component.getStyleClass().add("enemy-progress-bar");
        component.setPrefWidth(100 * ScreenUtilities.getCurrentScaleFactor());
        component.setPrefHeight(10 * ScreenUtilities.getCurrentScaleFactor());
        component.setLayoutX(getEntityArenaPosition(entity).getX() - component.getPrefWidth() / 2);
        component.setLayoutY(getEntityArenaPosition(entity).getY() - component.getPrefHeight() / 2 + offset);
        component.setProgress(value);
        nodes.add(component);
    }

    /**
     * Toggles trails value.
     * Toggle between persistent display mode and normal display mode.
     */
    public static void trails() {
        trails = !trails;
    }

    public void drawPauseMenu() {
        if (Main.getController().isPaused()) {
            pause.setOpacity(1);
            resumeButton.setOpacity(1);
            pauseBackground.toFront();
            pauseBackground.setVisible(true);
        } else {
            pauseBackground.setVisible(false);
            pause.setOpacity(0);
            resumeButton.setOpacity(0);
        }


    }

}
