package controller.stagehandler.collisionhandler.collider;

import model.entity.CollidableEntity;
import model.ship.EnemyShip;
import model.ship.PlayerShip;
import model.ship.basic.BasicSpaceShip;
import model.weapon.Weapon.Projectile;

/**
 * Controls the behaviour of a BasicSpaceShip on collision.
 */
public class BasicSpaceShipCollider implements Collider {

    private static final int COLLISION_DAMAGE = 10;
    private static final double COLLISION_DECELERATION_FACTOR = 0.1;

    /**
     * {@inheritDoc}
     * A BasicSpaceShipCollider will decelerate the specified entity by a constant
     * factor, also dealing collision damage based on its speed in relation to its maximum speed.
     * The specified entity is implicitly considered to be a BasicSpaceShip.
     */
    @Override
    public void collideWithPlayer(final CollidableEntity entity, final PlayerShip player) {
        collideWithSpaceShip((BasicSpaceShip) entity);
    }

    /**
     * {@inheritDoc}
     * A BasicSpaceShipCollider will decelerate the specified entity by a constant
     * factor, also dealing collision damage based on its speed in relation to its maximum speed.
     * The specified entity is implicitly considered to be a BasicSpaceShip.
     */
    @Override
    public void collideWithEnemy(final CollidableEntity entity, final EnemyShip enemy) {
        collideWithSpaceShip((BasicSpaceShip) entity);
    }

    /**
     * {@inheritDoc}
     * A BasicSpaceShipCollider will deal damage to the specified entity according to
     * the damage of the specified projectile.
     * The specified entity is implicitly considered to be a BasicSpaceShip.
     */
    @Override
    public void collideWithProjectile(final CollidableEntity entity, final Projectile projectile) {
        ((BasicSpaceShip) entity).receiveDamage(projectile.getDamage());
    }

    /**
     * Changes the properties of the specified spaceship, being considered a collision with another
     * spaceship happened.
     * @param spaceship : the specified spaceship.
     */
    private void collideWithSpaceShip(final BasicSpaceShip spaceship) {
        spaceship.receiveDamage((int) (COLLISION_DAMAGE * getSpeedPercentage(spaceship)));
        spaceship.resetSpeed(spaceship.getSpeed().multiplyByScalar(1 - COLLISION_DECELERATION_FACTOR));
    }

    /**
     * Returns how fast the specified spaceship is moving in relation to its maximum speed.
     * @param spaceShip : the specified spaceship.
     * @return how fast the specified spaceship is moving in relation to its maximum speed.
     */
    private double getSpeedPercentage(final BasicSpaceShip spaceShip) {
        return spaceShip.getSpeed().module() / spaceShip.getMaxSpeed();
    }

}
