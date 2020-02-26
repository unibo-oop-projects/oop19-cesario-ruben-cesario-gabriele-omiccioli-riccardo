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
    
}
