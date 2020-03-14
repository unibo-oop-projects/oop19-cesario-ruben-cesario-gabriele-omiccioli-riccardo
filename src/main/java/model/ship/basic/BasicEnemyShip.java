package model.ship.basic;

import java.util.Collection;

import model.entity.EntityID;
import model.ship.EnemyShip;
import model.weapon.Weapon;
import utilities.Point2D;
import utilities.Vector2D;

/**
 * Models a BasicSpaceShip belonging to an AI-driven opponent, with an associated
 * score value granted to the player when destroyed.
 */
class BasicEnemyShip extends BasicSpaceShip implements EnemyShip {

    BasicEnemyShip(final Point2D position, final double radiantAngle, final Vector2D speed, 
                             final BasicEnemyShipTemplate model) {
        super(position, radiantAngle, speed, model);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getScorePoints() {
        return ((BasicEnemyShipTemplate) this.getShipModel()).scorepointValue;
    }

    /**
     * Represents the model of a BasicEnemyShip, containing all its
     * model-dependent properties, including the scorepoint value of this ship.
     */
    protected static class BasicEnemyShipTemplate extends BasicSpaceShipTemplate {

        private final int scorepointValue;

        public BasicEnemyShipTemplate(final EntityID modelID, final int maxHealth, final double maxSpeed, final double radius,
                                      final double drag, final Collection<Weapon> weapons, final int scorepointValue) {
            super(modelID, maxHealth, maxSpeed, radius, drag, weapons);
            this.scorepointValue = scorepointValue;
        }
    }
}
