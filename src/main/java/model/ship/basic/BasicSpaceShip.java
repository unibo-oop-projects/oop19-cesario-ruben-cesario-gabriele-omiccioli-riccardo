package model.ship.basic;

import java.util.List;

import model.ship.SpaceShip;
import model.weapon.Weapon;

/**
 * Models a basic SpaceShip with a simple behavior depending on basic functions.
 */
public interface BasicSpaceShip extends SpaceShip {

    /**
     * Returns the weapons available to this ship.
     * @return the weapons available to this ship.
     */
    List<Weapon> getWeapons();

    /**
     * Returns the maximum amount of health obtainable by this ship.
     * @return the maximum amount of health obtainable by this ship.
     */
    int getMaxHealth();

    /**
     * Returns the amount of health remained to this ship.
     * @return the amount of health remained to this ship.
     */
    double getHealth();

    /**
     * Returns the maximum amount of speed reachable by this ship.
     * @return the maximum amount of speed reachable by this ship.
     */
    double getMaxSpeed();

    /**
     * Returns the fastest this ship can accelerate.
     * @return the fastest this ship can accelerate.
     */
    double getMaxAcceleration();

    /**
     * Returns the fastest this ship can rotate.
     * @return the fastest this ship can rotate.
     */
    double getMaxAngularSpeed();

    /**
     * Returns the amount of drag received by this ship.
     * @return the amount of drag received by this ship.
     */
    double getDrag();

}
