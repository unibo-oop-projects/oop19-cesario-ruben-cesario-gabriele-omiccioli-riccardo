package model.stage;

import java.util.ArrayList;
import java.util.Collection;
import model.ship.EnemyShip;
import model.ship.PlayerShip;

public class StageImpl implements Stage {

    private Collection<EnemyShip> enemyShips = new ArrayList<EnemyShip>();
    private PlayerShip playerShip;
    private int level;

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<EnemyShip> enemies() {
        if (!enemyShips.isEmpty()) {
            return enemyShips;
        } else {
            return null;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void spawnEnemy(final EnemyShip enemy) {
        enemyShips.add(enemy);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void despawnEnemy(final EnemyShip enemy) {
        enemyShips.remove(enemy);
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
