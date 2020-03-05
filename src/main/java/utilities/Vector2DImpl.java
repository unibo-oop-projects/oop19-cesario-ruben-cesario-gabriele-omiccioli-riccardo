package utilities;

public class Vector2DImpl implements Vector2D {

    private double xComponent;
    private double yComponent;

    public Vector2DImpl(final double module, final double angle) {
        this.xComponent = module * Math.sin(Math.toRadians(angle));
        this.yComponent = module * Math.cos(Math.toRadians(angle));
    }

    public Vector2DImpl(final Point2D components) {
        this.xComponent = components.getX();
        this.yComponent = components.getY();
    }

    public Vector2DImpl() {
        this(new Point2DImpl(0, 0));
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
     */
    @Override
    public Point2D components() {
        return new Point2DImpl(this.xComponent, this.yComponent);
    }

    /**
     * 
     */
    @Override
    public Vector2D opposite() {
        return new Vector2DImpl(new Point2DImpl(-this.xComponent, -this.yComponent));
    }

    /**
     * 
     */
    @Override
    public Vector2D add(final Vector2D vector) {
        return new Vector2DImpl(this.components().translate(vector.components()));
    }

}
