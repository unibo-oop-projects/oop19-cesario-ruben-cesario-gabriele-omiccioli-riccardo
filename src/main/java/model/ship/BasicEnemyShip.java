package model.ship;

import java.util.Collection;

import model.entity.EntityID;
import model.weapon.Weapon;
import utilities.Point2D;
import utilities.Vector2D;

public class BasicEnemyShip extends BasicSpaceShip implements EnemyShip {

    public BasicEnemyShip(final Point2D position, final double radiantAngle, final Vector2D speed, final BasicEnemyShipTemplate model) {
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
    public static class BasicEnemyShipTemplate extends BasicSpaceShipTemplate {

        private final int scorepointValue;

        public BasicEnemyShipTemplate(final EntityID modelID, final int maxHealth, final double maxSpeed, final double radius,
                                      final double drag, final Collection<Weapon> weapons, final int scorepointValue) {
            super(modelID, maxHealth, maxSpeed, radius, drag, weapons);
            this.scorepointValue = scorepointValue;
        }
    }
}
