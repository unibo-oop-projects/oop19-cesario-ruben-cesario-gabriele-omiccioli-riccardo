package model.entity;

import utilities.MathVector;

/**
 *  Models a rotating entity capable of moving and collide with other
 *  objects of the type MovingEntity. A MovingEntity is considered to
 *  have a radial hitbox.
 */
public interface MovingEntity extends RotatingEntity {

    /**
     * Changes the position of this entity according to its speed and
     * possibly other factors (es.: behaviour of special ships...).
     */
    void move();

    /**
     * Changes the speed of this entity instantaneously.
     * @param newSpeed : the new speed of this entity.
     */
    void resetSpeed(MathVector newSpeed);

    /**
     * Increases the speed of this entity by a certain amount towards the
     * direction of its acceleration.
     * @param acceleration : amount and direction of acceleration
     */
    void accelerate(MathVector acceleration);
    /**
     * Decreases the speed of this entity by a certain amount towards the
     * direction of its acceleration.
     * @param acceleration : amount and direction of acceleration
     */
    default void decelerate(MathVector acceleration) {
        this.accelerate(acceleration.opposite());
    }

    /**
     * Returns the radius of the circle occupied by this entity.
     * @return the radius of the circle occupied by this entity.
     */
    double getRadialHitbox();

}
