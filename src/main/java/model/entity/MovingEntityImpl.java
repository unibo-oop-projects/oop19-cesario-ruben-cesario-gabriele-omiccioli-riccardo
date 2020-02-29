package model.entity;

import utilities.Point2D;
import utilities.Vector2D;
import utilities.MathVector;
import view.sprite.Sprite;

public class MovingEntityImpl extends RotatingEntityImpl implements MovingEntity {

    /* TODO: private static final Vector DEFAULT_SPEED */
    // private static final double DEFAULT_RADIUS = 0;

    private MathVector speed;
    private double radius;

    /* TODO:
    public MovingEntityImpl(Point position, Sprite sprite, double radiantAngle) {
        this(position, sprite, radiantAngle, DEFAULT_SPEED, DEFAULT_RADIUS);
    }*/

    public MovingEntityImpl(final Point2D position, final Sprite sprite, final double radiantAngle, final MathVector speed, final double radius) {
        super(position, sprite, radiantAngle);
        this.speed = speed;
        this.radius = radius;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void move() {
        //TODO <----------------------------------------------------------------------------------------------------
        //this.resetPosition(this.getPosition().translate(this.speed.components()));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void resetSpeed(final Vector2D newSpeed) {
        //TODO <----------------------------------------------------------------------------------------------------
        //this.speed = newSpeed;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void accelerate(final Vector2D acceleration) {
      //TODO <----------------------------------------------------------------------------------------------------
        //speed.add(acceleration);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double getRadialHitbox() {
        return this.radius;
    }

    /*SETTERS & GETTERS------------------------------------------------*/
    /**
     * Returns the speed of this entity.
     * @return the speed of this entity.
     */
    public MathVector getSpeed() {
        return speed;
    }

    /**
     * Changes the radius of the circle occupied by this entity into a new radius.
     * @param newRadius : the radius which will replace the radius of the 
     *                    occupied by this entity.
     */
    public void setRadius(final double newRadius) {
        this.radius = newRadius;
    }
    /*-----------------------------------------------------------------*/

    /*EQUALS & TOSTRING------------------------------------------------*/
    /**
     * {@inheritDoc}
     */
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        long temp;
        temp = Double.doubleToLongBits(radius);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        result = prime * result + ((speed == null) ? 0 : speed.hashCode());
        return result;
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final MovingEntityImpl other = (MovingEntityImpl) obj;
        if (Double.doubleToLongBits(radius) != Double.doubleToLongBits(other.radius)) {
            return false;
        }
        if (speed == null) {
            if (other.speed != null) {
                return false;
            }
        } else if (!speed.equals(other.speed)) {
            return false;
        }
        return true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return "MovingEntityImpl [position=" + getPosition() + ", sprite=" + getSprite()
               + ", radiantAngle=" + getRotation() + ", speed=" + speed + ", radius=" + radius + "]";
    }
    /*-----------------------------------------------------------------*/

}
