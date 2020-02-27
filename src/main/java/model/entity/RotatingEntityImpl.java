package model.entity;

import utilities.Point;
import view.sprite.Sprite;

public class RotatingEntityImpl extends EntityImpl implements RotatingEntity {

    private static final double DEFAULT_ANGLE = 0;
    
    private double radiantAngle;
    
    public RotatingEntityImpl(Point position, Sprite sprite) {
        this(position, sprite, DEFAULT_ANGLE);
    }
    public RotatingEntityImpl(Point position, Sprite sprite, double radiantAngle) {
        super(position, sprite);
        this.radiantAngle = radiantAngle;
    }
    
    @Override
    public double getRotation() {
        return this.radiantAngle;
    }
    
    @Override
    public void resetRotation(double newAngle) {
        this.radiantAngle = newAngle;
    }

    @Override
    public void rotateAnticlockwise(double angle) {
        this.radiantAngle += angle;
    }
    
    /*EQUALS & TOSTRING------------------------------------------------*/
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        long temp;
        temp = Double.doubleToLongBits(radiantAngle);
        result = prime * result + (int) (temp ^ (temp >>> 32));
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
        RotatingEntityImpl other = (RotatingEntityImpl) obj;
        if (Double.doubleToLongBits(radiantAngle) != Double.doubleToLongBits(other.radiantAngle))
            return false;
        return true;
    }
    @Override
    public String toString() {
        return "RotatingEntityImpl [position=" + getPosition() + ", sprite=" + getSprite() + ", radiantAngle=" + radiantAngle + "]";
    }
    /*-----------------------------------------------------------------*/
}
