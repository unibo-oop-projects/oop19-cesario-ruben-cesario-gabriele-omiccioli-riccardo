package model.ship;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import model.entity.EntityID;
import model.entity.MovingEntityImpl;
import model.weapon.BasicWeapon;
import model.weapon.Weapon;
import model.weapon.Weapon.Projectile;
import utilities.Point2D;
import utilities.Vector2D;

public class BasicSpaceShip extends MovingEntityImpl implements SpaceShip {

    //TODO: statistics still to be decided
    private static final int DEFAULT_MAX_HEALTH = 100;
    private static final int DEFAULT_MAX_SPEED = 3;
    private static final double DEFAULT_DRAG = 0.1D;
    private static final List<Weapon> DEFAULT_WEAPONS = List.of(new BasicWeapon());

    private final List<Weapon> weapons = new ArrayList<>();
    private int maxHealth;
    private int health;
    private double maxSpeed;
    private double drag;

    //TODO: think about thinning constructors
    public BasicSpaceShip() {
        super();
        this.setProperties(DEFAULT_MAX_HEALTH, DEFAULT_MAX_SPEED, DEFAULT_DRAG, DEFAULT_WEAPONS);
    }
    public BasicSpaceShip(final Point2D position, final double radiantAngle) {
        super(position, radiantAngle);
        this.setProperties(DEFAULT_MAX_HEALTH, DEFAULT_MAX_SPEED, DEFAULT_DRAG, DEFAULT_WEAPONS);
    }
    public BasicSpaceShip(final Point2D position, final double radiantAngle, final Vector2D speed, final double radius) {
        this(position, radiantAngle, speed, radius, DEFAULT_MAX_HEALTH, DEFAULT_MAX_SPEED, DEFAULT_DRAG, DEFAULT_WEAPONS);
    }
    public BasicSpaceShip(final Point2D position, final double radiantAngle, final Vector2D speed, final double radius,
                          final int maxHealth, final double maxSpeed, final double drag, final Collection<Weapon> weapons) {
        super(position, radiantAngle, speed, radius);
        this.setProperties(maxHealth, maxSpeed, drag, weapons);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public EntityID getID() {
        return EntityID.SPACESHIP_BASIC;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<Projectile> shoot() {
        return weapons.stream().flatMap((weapon) -> weapon.shoot(this.getPosition(), this.getRotation()).stream())
                               .collect(Collectors.toSet());
    }

    /**
     * {@inheritDoc}
     * For a BasicSpaceShip, reduces its speed to a certain percentage
     * represented by its drag.
     */
    @Override
    public void decelerateByDrag() {
        //TODO: needing method Vector2D.multiply : this.decelerate(this.getSpeed().multiply(drag));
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

    /*PRIVATE UTILITIES------------------------------------------------*/
    /**
     * Initialises the property of this ship.
     * @param maxHealth : the maximum amount of health obtainable by this ship.
     * @param maxSpeed : the maximum amount of speed reachable by this ship.
     * @param drag : the amount of drag received by this ship.
     * @param weapons : the weapons available to this ship.
     */
    private void setProperties(final int maxHealth, final double maxSpeed, final double drag, final Collection<Weapon> weapons) {
        this.maxHealth = maxHealth;
        this.health = this.maxHealth;
        this.maxSpeed = maxSpeed;
        this.drag = drag;
        this.weapons.addAll(weapons);
    }
    /*-----------------------------------------------------------------*/

    //TODO: when implementing upgrades, setters will be added
    /*SETTERS & GETTERS------------------------------------------------*/
    /**
     * Returns the weapons available to this ship.
     * @return the weapons available to this ship.
     */
    public List<Weapon> getWeapons() {
        return weapons;
    }
    /**
     * Returns the maximum amount of health obtainable by this ship.
     * @return the maximum amount of health obtainable by this ship.
     */
    public int getMaxHealth() {
        return maxHealth;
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
        return maxSpeed;
    }
    /**
     * Returns the amount of drag received by this ship.
     * @return the amount of drag received by this ship.
     */
    public double getDrag() {
        return drag;
    }
    /*-----------------------------------------------------------------*/

}
