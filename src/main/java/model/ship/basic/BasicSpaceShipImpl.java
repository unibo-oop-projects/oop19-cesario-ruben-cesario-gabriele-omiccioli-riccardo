package model.ship.basic;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import model.entity.EntityID;
import model.entity.MovingEntityImpl;
import model.entity.EntityID.EntityIDCategory;
import model.weapon.Weapon;
import model.weapon.Weapon.Projectile;
import utilities.math.Point2D;
import utilities.math.Vector2D;

/**
 * Standard implementation for BasicSpaceShip.
 */
class BasicSpaceShipImpl extends MovingEntityImpl implements BasicSpaceShip {

    private static final BasicSpaceShipTemplate DEFAULT_MODEL = new BasicSpaceShipTemplate(EntityID.SPACESHIP_BASIC, 0, 0, 0, 0D, Collections.emptyList());

    private final BasicSpaceShipTemplate shipModel;
    private int health;

    BasicSpaceShipImpl(final Point2D position, final double radiantAngle, final Vector2D speed) {
        this(position, radiantAngle, speed, DEFAULT_MODEL);
    }
    BasicSpaceShipImpl(final Point2D position, final double radiantAngle, final Vector2D speed, 
                          final BasicSpaceShipTemplate model) {
        super(position, radiantAngle, speed, model.radius);
        this.shipModel = model;
    }

    //TODO: overriding movement methods and such

    /**
     * {@inheritDoc}
     */
    @Override
    public EntityID getID() {
        return this.shipModel.modelID;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<Projectile> shoot() {
        return this.getWeapons().stream().flatMap((weapon) -> weapon.shoot(this.getPosition(), this.getRotation()).stream())
                                .collect(Collectors.toSet());
    }

    /**
     * {@inheritDoc}
     * For a BasicSpaceShip, reduces its speed to a certain percentage of itself
     * depending on its drag. The higher the drag, the lower the percentage.
     */
    @Override
    public void decelerateByDrag() {
        this.decelerate(this.getSpeed().multiply(1 - this.getDrag()));
    }

    /**
     * {@inheritDoc}
     * For a BasicSpaceShip, reduces its health by the amount of damage received.
     */
    @Override
    public void receiveDamage(final int damage) {
        this.health -= damage;
    }

    /**
     * {@inheritDoc}
     * A BasicSpaceShip is destroyed when its health is zero or below. 
     */
    @Override
    public boolean isDestroyed() {
        return this.health <= 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Weapon> getWeapons() {
        return this.shipModel.weapons;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getMaxHealth() {
        return this.shipModel.maxHealth;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getHealth() {
        return health;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double getMaxSpeed() {
        return this.shipModel.maxSpeed;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double getDrag() {
        return this.shipModel.drag;
    }

    /*SETTERS & GETTERS------------------------------------------------*/
    /**
     * Returns the model of this ship.
     * @return the model of this ship.
     */
    public BasicSpaceShipTemplate getShipModel() {
        return shipModel;
    }
    /*-----------------------------------------------------------------*/

    /**
     * Represents the model of a BasicSpaceShip, containing all its
     * model-dependent properties.
     */
    protected static class BasicSpaceShipTemplate {

        private final EntityID modelID;
        private final int maxHealth;
        private final double maxSpeed;
        private final double radius;
        private final double drag;
        private final List<Weapon> weapons = new ArrayList<>();

        public BasicSpaceShipTemplate(final EntityID modelID, final int maxHealth, final double maxSpeed, final double radius, final double drag, final Collection<Weapon> weapons) {
            this.modelID = EntityID.requireBelonging(modelID, EntityIDCategory.SPACESHIPS_BASIC);
            this.maxHealth = maxHealth;
            this.maxSpeed = maxSpeed;
            this.drag = drag;
            this.radius = radius;
            this.weapons.addAll(weapons);
        }

        /*SETTERS & GETTERS------------------------------------------------*/
        /**
         * Returns this model ID.
         * @return this model ID.
         */
        public EntityID getModelID() {
            return this.modelID;
        }
        /*-----------------------------------------------------------------*/
    }

}

