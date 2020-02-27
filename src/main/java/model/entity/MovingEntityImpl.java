package model.entity;

import utilities.Point;
import utilities.Vector;
import view.sprite.Sprite;

public class MovingEntityImpl extends RotatingEntityImpl implements MovingEntity {

    /* TODO: private static final Vector DEFAULT_SPEED */
    // private static final double DEFAULT_RADIUS = 0;
    
    private Vector speed;
    private double radius;
    
    /* TODO:
    public MovingEntityImpl(Point position, Sprite sprite, double radiantAngle) {
        this(position, sprite, radiantAngle, DEFAULT_SPEED, DEFAULT_RADIUS);
    }*/
    
    public MovingEntityImpl(Point position, Sprite sprite, double radiantAngle, Vector speed, double radius) {
        super(position, sprite, radiantAngle);
        this.speed = speed;
        this.radius = radius;
    }

    @Override
    public void move() {
        this.resetPosition(this.getPosition().translate(this.speed.components()));
    }

    @Override
    public void resetSpeed(Vector newSpeed) {
        this.speed = newSpeed;
    }

    @Override
    public void accelerate(Vector acceleration) {
        speed.add(acceleration);
    }

    @Override
    public double getRadialHitbox() {
        return this.radius;
    }

    /*SETTERS & GETTERS------------------------------------------------*/
    public Vector getSpeed() {
        return speed;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
    /*-----------------------------------------------------------------*/

    /*EQUALS & TOSTRING------------------------------------------------*/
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
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!super.equals(obj))
            return false;
        if (getClass() != obj.getClass())
            return false;
        MovingEntityImpl other = (MovingEntityImpl) obj;
        if (Double.doubleToLongBits(radius) != Double.doubleToLongBits(other.radius))
            return false;
        if (speed == null) {
            if (other.speed != null)
                return false;
        } else if (!speed.equals(other.speed))
            return false;
        return true;
    }
    
    @Override
    public String toString() {
        return "MovingEntityImpl [position=" + getPosition() + ", sprite=" + getSprite() +
               ", radiantAngle=" + getRotation() + ", speed=" + speed + ", radius=" + radius + "]";
    }
    /*-----------------------------------------------------------------*/

}
