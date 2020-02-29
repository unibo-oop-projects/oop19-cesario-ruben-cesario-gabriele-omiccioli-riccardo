package model.ship;

import java.util.Collection;
import model.entity.MovingEntity;
import utilities.Point2D;
import model.weapon.Weapon.Projectile;

/**
 *  Models a ship most generic. It's a MovingEntity capable of shooting
 *  (therefore dealing damage), receiving damage, restoring itself and be
 *  destroyed. Also, its movement is affected by its shape, referred as
 *  drag, which will reduce the speed of this ship over time.
 */
public interface SpaceShip extends MovingEntity {

    /**
     * Makes this ship shoot with all its ready weapons, aiming at a certain
     * target on the stage.
     * @param target : target aimed by the ship
     * @return the projectiles shot by the ship
     */
    Collection<Projectile> shoot(Point2D target);

    /**
     * Slows down this ship according to its drag and possibly other ship
     * properties.
     */
    void decelerateByDrag();

    /**
     * Reduces the health of this ship according to the damage taken and
     * possibly other ship properties.
     * @param damage : damage taken by this ship
     */
    void receiveDamage(int damage);
    /**
     * Increases the health of this ship according to the healing received
     * and possibly other ship properties.
     * @param healthHealed : the amount of health to be restored
     */
    default void repairSelf(int healthHealed) {
        receiveDamage(-healthHealed);
    }

    /**
     * Tells if this ship is destroyed (and therefore to be despawned).
     * @return true: if the ship is destroyed | false: if the ship is still intact
     */
    boolean isDestroyed();

    /* TO_DECIDE : POSSIBLE UPGRADES FROM CONSUMABLES-----------------------
    public void upgradeMaxHealth...
    default public void downgradeMaxHealth...

    public void upgradeMaxSpeed...
    default public void downgradeMaxSpeed...

    public void upgradeDrag...
    default public void downgradeDrag...

    public void upgradeWeaponDamage...
    default public void downgradeWeaponDamage...
    ...
    ------------------------------------------------------------------------*/

    /*CLASS SETTERS & GETTERS------------------------------------------------
    public int getHealth();
    public void setHealth(int newHealth);

    public int getMaxHealth();
    public void setMaxHealth(int newMaxHealth);

    public double getMaxSpeed();
    public void setMaxSpeed(double newMaxSpeed);

    public double getDrag();
    public void setDrag(double newDrag);

    public Collection<Weapon> getWeapons();
    public void setWeapons(Collection<Weapon> newWeapons);
    -------------------------------------------------------------------------*/

}
