package model.weapon;

import java.util.Collection;
import java.util.Set;

import model.entity.EntityID;
import model.entity.MovingEntityImpl;
import utilities.math.Point2D;
import utilities.math.Vector2D;
import utilities.math.Vector2DImpl;

/**
 *  Basic implementation of the interface weapon.
 */
public class BasicWeapon implements Weapon {

    //TODO: statistics still to be decided | when implementing upgrades, it can't be a static final field
    private static final int DEFAULT_RATE_OF_FIRE = 100;
    private static final StandardProjectileTemplate PROJECTILE_TEMPLATE = new StandardProjectileTemplate(20, 10, 10);
    private final int rateOfFire;

    public BasicWeapon() {
        this.rateOfFire = DEFAULT_RATE_OF_FIRE;
    }
    public BasicWeapon(final int rateOfFire) {
        this.rateOfFire = rateOfFire;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<Projectile> shoot(final Point2D origin, final double direction) {
        return Set.of(new StandardProjectile(origin, direction, new Vector2DImpl(PROJECTILE_TEMPLATE.speed, direction),
                                             PROJECTILE_TEMPLATE.radius, PROJECTILE_TEMPLATE.damage));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getRateOfFire() {
        return this.rateOfFire;
    }

    //TODO: till upgrades are implemented, projectileTemplate will probably be a static final field
    /*SETTERS & GETTERS------------------------------------------------
    public StandardProjectileTemplate getProjectileTemplate() {
        return projectileTemplate;
    }
    -----------------------------------------------------------------*/

    /**
     *  Projectiles shot by a BasicWeapon.
     */
    public class StandardProjectile extends MovingEntityImpl implements Weapon.Projectile {

        private final int damage;

        public StandardProjectile(final Point2D position, final double radiantAngle, final Vector2D speed, final double radius, final int damage) {
            super(position, radiantAngle, speed, radius);
            this.damage = damage;
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public EntityID getID() {
            return EntityID.PROJECTILE_STANDARD;
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public int getDamage() {
            return this.damage;
        }
    }

    /**
     *  A container for the shot-independent properties of a StandardProjectile.
     */
    public static class StandardProjectileTemplate {

        private final double speed;
        private final double radius;
        private final int damage;

        public StandardProjectileTemplate(final double speed, final double radius, final int damage) {
            this.speed = speed;
            this.radius = radius;
            this.damage = damage;
        }

        //TODO: when implementing upgrades, setters will be added
        /*SETTERS & GETTERS------------------------------------------------*/
        /**
         * Returns the initial speed of projectiles of this template.
         * @return the initial speed of projectiles of this template.
         */
        public double getSpeed() {
            return speed;
        }

        /**
         * Returns the radius of the circles occupied by projectiles of this template.
         * @return the radius of the circles occupied by projectiles of this template
         */
        public double getRadius() {
            return radius;
        }

        /**
         * Returns the damage dealt by projectiles of this template.
         * @return the damage dealt by projectiles of this template.
         */
        public int getDamage() {
            return damage;
        }
        /*-----------------------------------------------------------------*/
    }

}
