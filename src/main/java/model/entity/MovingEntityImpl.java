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

}
