package utilities.math;

/**
 * @see Vector2D
 */
public class Vector2DImpl implements Vector2D {

    private double xComponent;
    private double yComponent;

    public Vector2DImpl(final double module, final double angle) {
        this.xComponent = module * Math.sin(Math.toRadians(angle));
        this.yComponent = module * Math.cos(Math.toRadians(angle));
    }

    public Vector2DImpl(final Point2D pointA, final Point2D pointB) {
        this.xComponent = Math.sqrt(Math.pow((pointB.getX() - pointA.getX()), 2));
        this.yComponent = Math.sqrt(Math.pow((pointB.getY() - pointA.getY()), 2));
    }

    public Vector2DImpl(final Point2D components) {
        this.xComponent = components.getX();
        this.yComponent = components.getY();
    }

    public Vector2DImpl() {
        this(new Point2DImpl(0, 0));
    }

    /**
     * @return The X component of this vector
     */
    public double getXComponent() {
        return this.xComponent;
    }

    /** 
     * @return The Y component of this vector
     */
    public double getYComponent() {
        return this.yComponent;
    }

    /**
     * Sets the X component.
     * @param x
     */
    public void seXComponent(final double x) {
        this.xComponent = x;
    } 

    /** 
     * Set the Y component.
     * @param y
     */
    public void seYComponent(final double y) {
        this.yComponent = y;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Point2D components() {
        return new Point2DImpl(this.xComponent, this.yComponent);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double module() {
        return Math.sqrt(Math.pow(xComponent, 2) + Math.pow(yComponent, 2));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Vector2D opposite() {
        return new Vector2DImpl(new Point2DImpl(-this.xComponent, -this.yComponent));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Vector2D add(final Vector2D vector) {
        return new Vector2DImpl(this.components().translate(vector.components()));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Vector2D multiply(final double scalar) {
        return new Vector2DImpl(new Point2DImpl(this.xComponent * scalar, this.yComponent * scalar));
    }

}
