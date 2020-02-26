package model.entity;

/**
 *	Models an entity capable of rotating itself.
 */
public interface RotatingEntity extends Entity {

    /**
     * Returns the angle of rotation of this entity.
     * @return the angle of rotation of this entity.
     */
    public double getRotation();
    
    /**
     * Changes the angle of rotation of this entity instantaneously.
     * @param newAngle : the new rotation of this entity.
     */
    public void resetRotation(double newAngle);
    
	/**
	 * Rotates this entity of a certain angle, anti-clockwise.
	 * @param angle : angle of rotation.
	 */
	public void rotateAnticlockwise(double angle);
	/**
	 * Rotates this entity of a certain angle, clockwise.
	 * @param angle : angle of rotation.
	 */
	default public void rotateClockwise(double angle) {
		rotateAnticlockwise(-angle);
	}
	
}
