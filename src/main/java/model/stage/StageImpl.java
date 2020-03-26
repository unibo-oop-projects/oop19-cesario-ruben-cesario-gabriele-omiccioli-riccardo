package model.stage;

import java.util.ArrayList;
import java.util.Collection;
import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.weapon.BasicWeapon.StandardProjectile;

/**
 * @see Stage
 */
public class StageImpl implements Stage {

    private final Collection<EnemyShip> enemyShips = new ArrayList<>();
    private final Collection<StandardProjectile> projectiles = new ArrayList<>();
    private PlayerShip playerShip;
    private int level;

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<EnemyShip> enemies() {
        if (!enemyShips.isEmpty()) {
            return this.enemyShips;
        } else {
            return null;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void spawnEnemy(final EnemyShip enemy) {
        this.enemyShips.add(enemy);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void despawnEnemy(final EnemyShip enemy) {
        this.enemyShips.remove(enemy);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<StandardProjectile> projectiles() {
        return this.projectiles;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void spawnProjectile(final StandardProjectile projectile) {
        this.projectiles.add(projectile);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void despawnProjectile(final StandardProjectile projectile) {
        this.projectiles.remove(projectile);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public PlayerShip player() {
        return this.playerShip;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void spawnPlayer(final PlayerShip player) {
        this.playerShip = player;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void increaseDifficulty() {
        this.level = this.level + 1;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean levelCompleted() {
        return enemyShips.isEmpty();
    }

}
