package controller.stagehandler;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import controller.stagehandler.collisionhandler.CollisionHandlerImpl;
import controller.stagehandler.opponentbehaviour.OpponentHandler;
import controller.stagehandler.opponentbehaviour.OpponentHandlerImpl;
import controller.stagehandler.playerhandler.PlayerHandler;
import controller.stagehandler.playerhandler.PlayerHandlerImpl;
import model.entity.Entity;
import model.entity.EntityID;
import model.entity.MovingEntity;
import model.ship.EnemyShip;
import model.ship.basic.BasicSpaceShipFactory;
import model.stage.Stage;
import model.stage.StageImpl;
import model.weapon.Weapon.Projectile;
import utilities.math.Point2D;
import utilities.math.Point2DImpl;

/**
 * Controls the stage and every stage-related event.
 */
public class StageHandlerImpl {

    /** The width of the playable stage within the StageHandler. */
    public static final double STAGE_WIDTH = 16;
    /** The height of the playable stage within the StageHandler. */
    public static final double STAGE_HEIGHT = 9;
    /** The center of the playable stage within the StageHandler. */
    public static final Point2DImpl STAGE_CENTER = new Point2DImpl(STAGE_WIDTH / 2, STAGE_HEIGHT / 2);

    private static final int MIN_ENEMYQUANTITY = 3;
    private static final int MAX_ENEMYQUANTITY = 6;
    private static final double MIN_SPAWNING_DISTANCE = Math.min(STAGE_WIDTH, STAGE_HEIGHT) / 4;

    private static final BasicSpaceShipFactory FACTORY = new BasicSpaceShipFactory();

    //TODO: private final View view;

    private final PlayerHandler playerHandler;
    private final OpponentHandler opponentHandler;
    /*TODO: extrapolate interface */ private final CollisionHandlerImpl collisionHandler;

    private final Stage stage = new StageImpl();
    private final Set<EnemyShip> despawnedEnemyList = new HashSet<>();
    private final Set<Projectile> despawnedProjectileList = new HashSet<>();

    private int currentLevel;

    public StageHandlerImpl(final String playerName, final EntityID modelID) {
        //TODO: this.view = new ViewImpl(this.stage);
        FACTORY.buildPlayerShip(modelID, STAGE_CENTER, playerName);
        /*TODO: this.playerHandler = new PlayerHandlerImpl(this.stage.player());*/ this.playerHandler = new PlayerHandlerImpl();
        this.opponentHandler = new OpponentHandlerImpl(this.stage);
        this.collisionHandler = new CollisionHandlerImpl(this.stage);
        this.currentLevel = 0;
        this.loadNewLevel();
    }

    /**
     * Starts the game on a stage. The game develops through a sequence
     * of turns. Each turn let the player, the enemies and the projectiles
     * move in this order, checking possible collision at the end of every
     * movement. After a collision, an entity may despawn. When all the
     * enemies in the stage have been despawned, it loads a new level.
     */
    public void startGame() {
        while (!isGameOver()) {
            this.startTurn();
            this.moveEntities();
            this.collisionHandler.checkCollisions();
            this.analyzeStageChanges();
            this.terminateTurn();
        }
    }

    /**
     * Returns true if the current level has ended.
     * @return true if the current level has ended; false otherwise.
     */
    public boolean isLevelCompleted() {
        return this.stage.enemies().isEmpty();
    }

    /**
     * Returns true if the game has ended.
     * @return true if the game has ended; false otherwise.
     */
    public boolean isGameOver() {
        return this.stage.player().isDestroyed();
    }

    /* TODO: think about handling scores | let the player handles its score?
    public PlayerScore getFinalScore() {
        if (isGameOver()) {
            return this.stage.player().getScore();
        } else {
            throw new IllegalStateException("Impossible to request a final score if the game hasn't ended yet.");
        }
    }
    */

    /*TURN EXECUTION UTILITIES--------------------------------------------------------------*/
    /**
     * Starts this turn, updating the images on screen, the remaining opponents
     * and their strategies and executing the queued player's actions.
     */
    private void startTurn() {
        //TODO: View.redraw();
        this.opponentHandler.invoke();
        this.playerHandler.computeAction();
    }
    /**
     * Moves the player, each enemy and each projectile.
     */
    private void moveEntities() {
        moveWithinStage(this.stage.player());
        for (final EnemyShip enemy : this.stage.enemies()) {
            moveWithinStage(enemy);
        }
        for (final Projectile projectile : this.stage.projectiles()) {
            projectile.move();
        }
    }

    /**
     * Analizes the stage entities deciding which entities are to be despawned.
     */
    private void analyzeStageChanges() {
        for (final EnemyShip enemy : this.stage.enemies()) {
            if (enemy.isDestroyed()) {
                this.despawnedEnemyList.add(enemy);
                //TODO: this.stage.player().getScore().addScore(enemy.getScorePoints())
            }
            /*TODO: implement a way to determine if a projectile is destroyed...
            if (projectile.isDestroyed() || !isEntityInStage(projectile)) {
                this.despawnedProjectileList.add(projectile);
            }
            */
        }
    }

    /**
     * Makes effective the changes on the stage and load a new level if needed.
     */
    private void terminateTurn() {
        this.stage.despawnEnemies(this.despawnedEnemyList);
        //TODO: update(List) -> update(Collection) : this.opponentHandler.update(this.despawnedEnemyList);
        //TODO: StandardProjectile in stage -> Projectile : this.stage.despawnProjectiles(this.despawnProjectileList);
        this.despawnedEnemyList.clear();
        this.despawnedProjectileList.clear();
        if (this.isLevelCompleted()) {
            this.loadNewLevel();
        }
    }
    /*--------------------------------------------------------------------------------------*/

    /*STAGE LOADING UTILITIES---------------------------------------------------------------*/
    /**
     * Loads a new level, incrementing the level counter.
     */
    private void loadNewLevel() {
        final Random randomGenerator = new Random();
        Point2D enemyPosition;
        for (int i = 0; i < this.evaluateEnemyQuantity(); i++) {
            do {
                enemyPosition = new Point2DImpl(randomGenerator.nextDouble() * STAGE_WIDTH,
                                                randomGenerator.nextDouble() * STAGE_HEIGHT);
            } while (enemyPosition.distance(this.stage.player().getPosition()) < MIN_SPAWNING_DISTANCE);
            FACTORY.buildEnemyShip(EntityID.SPACESHIP_BASIC, enemyPosition);
        }
        this.opponentHandler.reset();
        this.currentLevel++;
    }
    /**
     * Returns the number of enemies that have to be spawned in the current level.
     * @return the number of enemies that have to be spawned in the current level.
     */
    private int evaluateEnemyQuantity() {
        return Math.min(MIN_ENEMYQUANTITY + this.currentLevel, MAX_ENEMYQUANTITY);
    }
    /*--------------------------------------------------------------------------------------*/

    /*OTHER UTILITIES-----------------------------------------------------------------------*/
    /**
     * Returns true if the specified entity is within the playable stage.
     * @param entity : the specified entity.
     * @return true if the specified entity is within the playable stage; false otherwise.
     */
    private boolean isEntityInStage(final Entity entity) {
        return entity.getPosition().getX() >= 0 && entity.getPosition().getX() <= STAGE_WIDTH
            && entity.getPosition().getY() >= 0 && entity.getPosition().getY() <= STAGE_HEIGHT;
    }

    /**
     * Moves an entity, correcting its position if it would move outside the playable
     * stage.
     * @param entity : the entity to be moved.
     */
    private void moveWithinStage(final MovingEntity entity) {
        entity.move();
        if (!isEntityInStage(entity)) {
            correctPosition(entity);
        }
    }
    /**
     * Corrects an entity position overriding its coordinates with the lower bound in
     * case of underflow and with the upper bound in case of overflow.
     * @param entity
     */
    private void correctPosition(final Entity entity) {
        final Point2DImpl correctedPosition = new Point2DImpl(entity.getPosition().getX(), entity.getPosition().getY());
        if (entity.getPosition().getX() < 0) {
            correctedPosition.setX(0);
        } else if (entity.getPosition().getX() > STAGE_WIDTH) {
            correctedPosition.setX(STAGE_WIDTH);
        }
        if (entity.getPosition().getY() < 0) {
            correctedPosition.setY(0);
        } else if (entity.getPosition().getY() > STAGE_HEIGHT) {
            correctedPosition.setY(STAGE_HEIGHT);
        }
        entity.resetPosition(correctedPosition);
    }
    /*--------------------------------------------------------------------------------------*/

}
