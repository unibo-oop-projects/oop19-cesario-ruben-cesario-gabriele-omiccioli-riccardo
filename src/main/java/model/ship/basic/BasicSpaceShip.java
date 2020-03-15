package model.ship.basic;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import model.entity.EntityID;
import model.entity.MovingEntityImpl;
import model.entity.EntityID.EntityIDCategory;
import model.ship.SpaceShip;
import model.weapon.Weapon;
import model.weapon.Weapon.Projectile;
import utilities.Point2D;
import utilities.Vector2D;

/**
 * Models a basic SpaceShip with a simple behavior depending on basic functions.
 */
class BasicSpaceShip extends MovingEntityImpl implements SpaceShip {

    private static final BasicSpaceShipTemplate DEFAULT_MODEL = new BasicSpaceShipTemplate(EntityID.SPACESHIP_BASIC, 0, 0, 0, 0D, Collections.emptyList());

    private final BasicSpaceShipTemplate shipModel;
    private int health;

    BasicSpaceShip(final Point2D position, final double radiantAngle, final Vector2D speed) {
        this(position, radiantAngle, speed, DEFAULT_MODEL);
    }
    BasicSpaceShip(final Point2D position, final double radiantAngle, final Vector2D speed, 
                          final BasicSpaceShipTemplate model) {
        super(position, radiantAngle, speed, model.radius);
        this.shipModel = model;
    }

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

    //TODO: when implementing upgrades, setters will be added
    /*SETTERS & GETTERS------------------------------------------------*/
    /**
     * Returns the model of this ship.
     * @return the model of this ship.
     */
    public BasicSpaceShipTemplate getShipModel() {
        return shipModel;
    }

    /**
     * Returns the weapons available to this ship.
     * @return the weapons available to this ship.
     */
    public List<Weapon> getWeapons() {
        return this.shipModel.weapons;
    }

    /**
     * Returns the maximum amount of health obtainable by this ship.
     * @return the maximum amount of health obtainable by this ship.
     */
    public int getMaxHealth() {
        return this.shipModel.maxHealth;
    }
    /**
     * Returns the amount of health remained to this ship.
     * @return the amount of health remained to this ship.
     */
    public int getHealth() {
        return health;
    }
    /**
     * Returns the maximum amount of speed reachable by this ship.
     * @return the maximum amount of speed reachable by this ship.
     */
    public double getMaxSpeed() {
        return this.shipModel.maxSpeed;
    }
    /**
     * Returns the amount of drag received by this ship.
     * @return the amount of drag received by this ship.
     */
    public double getDrag() {
        return this.shipModel.drag;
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

