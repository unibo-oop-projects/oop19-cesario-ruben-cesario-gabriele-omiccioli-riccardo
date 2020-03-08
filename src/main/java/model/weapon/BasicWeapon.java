package model.weapon;

import java.util.Collection;
import java.util.Set;

import utilities.Point2D;
import utilities.Vector2D;
import utilities.Vector2DImpl;
import view.sprite.Sprite;
import view.sprite.SpriteImpl;
import model.entity.MovingEntityImpl;

/**
 *  Basic implementation of the interface weapon.
 */
public class BasicWeapon implements Weapon {

    //TODO: missing sprite | statistics still to be decided | when implementing upgrades, it can't be a static final field
    private static final StandardProjectileTemplate PROJECTILE_TEMPLATE = new StandardProjectileTemplate(new SpriteImpl(null), 0, 0, 0);

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<Projectile> shoot(final Point2D origin, final double direction) {
        return Set.of(new StandardProjectile(PROJECTILE_TEMPLATE.sprite, origin, direction, new Vector2DImpl(PROJECTILE_TEMPLATE.speed, direction),
                                             PROJECTILE_TEMPLATE.radius, PROJECTILE_TEMPLATE.damage));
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

        public StandardProjectile(final Sprite sprite, final Point2D position, final double radiantAngle, final Vector2D speed, final double radius, final int damage) {
            super(sprite, position, radiantAngle, speed, radius);
            this.damage = damage;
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

        private final Sprite sprite;
        private final double speed;
        private final double radius;
        private final int damage;

        public StandardProjectileTemplate(final Sprite sprite, final double speed, final double radius, final int damage) {
            this.sprite = sprite;
            this.speed = speed;
            this.radius = radius;
            this.damage = damage;
        }

        //TODO: when implementing upgrades, setters will be added
        /*SETTERS & GETTERS------------------------------------------------*/
        /**
         * Returns the sprite of projectiles of this template.
         * @return the sprite of projectiles of this template.
         */
        public Sprite getSprite() {
            return sprite;
        }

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
