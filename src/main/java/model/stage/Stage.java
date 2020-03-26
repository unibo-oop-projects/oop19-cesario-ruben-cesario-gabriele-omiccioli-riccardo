package model.stage;

import java.util.Collection;

import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.weapon.BasicWeapon.StandardProjectile;

/**
 *  Models the environment where the game will be resolving.
 *  This environment is defined by its dimensions, some enemies,
 *  the player and all shot projectiles. Also, the harshness of
 *  the environment increases as the player progresses in the game.
 */
public interface Stage {

    /**
     * Returns the enemies contained by this stage or null if there are no enemies in the stage.
     * @return the enemies contained by this stage or null if there are no enemies in the stage..
     */
    Collection<EnemyShip> enemies();

    /**
     * Adds an enemy to the enemies contained by this stage.
     * @param enemy : enemy to be added
     */
    void spawnEnemy(EnemyShip enemy);

    /**
     * Adds some enemies to the enemies contained by this stage.
     * @param enemies : enemies to be added
     */
    default void spawnEnemies(Collection<EnemyShip> enemies) {
        for (EnemyShip enemy : enemies) {
            spawnEnemy(enemy);
        }
    }

    /**
     * Remove an enemy from the enemies contained by this stage.
     * @param enemy : enemy to be added
     */
    void despawnEnemy(EnemyShip enemy);

    /**
     * Remove some enemies from the enemies contained by this stage.
     * @param enemies : enemies to be added
     */
    default void despawnEnemies(Collection<EnemyShip> enemies) {
        for (EnemyShip enemy : enemies) {
            despawnEnemy(enemy);
        }
    }

    /**
     * Returns the projectiles contained by this stage.
     * @return the projectiles contained by this stage.
     */
    Collection<StandardProjectile> projectiles();

    /**
     * Adds a projectile to the projectiles contained by this stage.
     * @param projectile : projectile to be added
     */
    void spawnProjectile(StandardProjectile projectile);

    /**
     * Adds some projectiles to the projectiles contained by this stage.
     * @param projectiles : projectiles to be added
     */
    default void spawnProjectiles(Collection<StandardProjectile> projectiles) {
        for (StandardProjectile projectile : projectiles) {
            spawnProjectile(projectile);
        }
    }

    /**
     * Remove a projectile from the projectiles contained by this stage.
     * @param projectile : projectile to be added
     */
    void despawnProjectile(StandardProjectile projectile);

    /**
     * Remove some projectiles from the projectiles contained by this stage.
     * @param projectiles : projectiles to be added
     */
    default void despawnProjectiles(Collection<StandardProjectile> projectiles) {
        for (StandardProjectile projectile : projectiles) {
            despawnProjectile(projectile);
        }
    }

    /**
     * Returns the player currently playing this stage.
     * @return the player currently playing this stage.
     */
    PlayerShip player();

    /**
     * Sets the current player of this stage to a new player.
     * @param player : player who will take control of the player ship.
     */
    void spawnPlayer(PlayerShip player);

    /**
     * Increases the difficulty of this stage according to the decided
     * difficulty curve.
     */
    void increaseDifficulty();

    /**
     * Tells if the stage can be considered ended (es.: there's nothing
     * more to be done by the player; all enemies are dead...).
     * @return true: the stage is ended | false: the stage is still up
     */
    boolean levelCompleted();
}
