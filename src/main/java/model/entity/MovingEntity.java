package model.entity;

import utilities.Vector;

/**
 *	Models a rotating entity capable of moving and collide with other
 *	objects of the type MovingEntity. A MovingEntity is considered to
 *  have a radial hitbox.
 */
public interface MovingEntity extends RotatingEntity {

	/**
	 * Changes the position of this entity according to its speed and
	 * possibly other factors (es.: behaviour of special ships...).
	 */
	public void move();

	/**
	 * Changes the speed of this entity instantaneously.
	 * @param newSpeed : the new speed of this entity.
	 */
	public void resetSpeed(Vector newSpeed);
	
	/**
	 * Increases the speed of this entity by a certain amount towards the
	 * direction of its acceleration.
	 * @param acceleration: amount and direction of acceleration
	 */
	public void accelerate(Vector acceleration);
	/**
     * Decreases the speed of this entity by a certain amount towards the
     * direction of its acceleration.
     * @param acceleration: amount and direction of acceleration
     */
	default public void decelerate(Vector acceleration) {
	    this.accelerate(acceleration.opposite());
	}
	
	/**
	 * Returns the radius of the circle occupied by this entity.
	 * @return the radius of the circle occupied by this entity.
	 */
	public double radius();
	
	
	/*CLASS SETTERS & GETTERS------------------------------------------------
	public Vector getSpeed();
	public void setSpeed(Vector speed);
	
	public double getRadialHitbox();
	public double setRadialHitbox();
	-------------------------------------------------------------------------*/
	
}
