package utilities;

public class Vector2D {

    private Point2D origin;
    private double xComponent;
    private double yComponent;
    private double module;
    private double angle;

    public Vector2D(final Point2D point, final double module, final double angle) {
        this.origin = new Point2D(point.getX(), point.getY());
        this.xComponent = module * Math.sin(Math.toRadians(angle));
        this.yComponent = module * Math.cos(Math.toRadians(angle));
        this.module = module;
        this.angle = angle;
    }

    public Vector2D(final double module, final double angle) {
        this.origin = new Point2D(0, 0);
        this.module = module;
        this.angle = angle;
    }

    public Vector2D() {
        this.origin = new Point2D(0, 0);
        this.xComponent = 0;
        this.yComponent = 0;
        this.module = 0;
        this.angle = 0;
    }

    /**
     * 
     * @return The origin of the vector as a 2D point
     */
    public Point2D getOriginPoint() {
        return this.origin;
    }

    /**
     * 
     * @return The X coordinate of the vector's origin
     */
    public double getOriginX() {
        return this.origin.getX();
    }

    /**
     * 
     * @return The Y coordinate of the vector's origin
     */
    public double getOriginY() {
        return this.origin.getY();
    }

    /**
     * 
     * @return The X component of this vector
     */
    public double getXComponent() {
        return this.xComponent;
    }

    /**
     * 
     * @return The Y component of this vector
     */
    public double getYComponent() {
        return this.yComponent;
    }

    /**
     * 
     * @return The module of the vector
     */
    public double getModule() {
        return this.module;
    }

    /**
     * 
     * @return The angle of the vector
     */
    public double getAngle() {
        return this.angle;
    }

    /**
     * 
     * @param point
     */
    public void setOriginPoint(final Point2D point) {
        this.origin.setX(point.getX());
        this.origin.setY(point.getY());
    }

    /**
     * 
     * @param x
     */
    public void setOriginX(final double x) {
        this.origin.setX(x);
    }

    /**
     * 
     * @param y
     */
    public void setOriginY(final double y) {
        this.origin.setY(y);
    }

    /**
     * 
     * @param x
     */
    public void seXComponent(final double x) {
        this.xComponent = x;
    } 

    /**
     * 
     * @param y
     */
    public void seYComponent(final double y) {
        this.yComponent = y;
    }

    /**
     * 
     * @param module
     */
    public void setModule(final double module) {
        this.module = module;
    }

    /**
     * 
     * @param angle
     */
    public void setAngle(final double angle) {
        this.angle = angle;
    }

}
