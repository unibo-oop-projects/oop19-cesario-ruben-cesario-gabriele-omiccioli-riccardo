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
        this.xComponent = pointB.getX() - pointA.getX();
        this.yComponent = pointB.getY() - pointA.getY();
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
    public Vector2D multiplyByScalar(final double scalar) {
        return new Vector2DImpl(new Point2DImpl(this.xComponent * scalar, this.yComponent * scalar));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double multiply(final Vector2D vector) {
        return this.xComponent * vector.components().getX() + this.yComponent * vector.components().getY();
    }

    /**
     * {@inheritDoc}}
     */
    @Override
    public void distance(final Point2D pointA, final Point2D pointB) {
        this.xComponent = pointB.getX() - pointA.getX();
        this.yComponent = pointB.getY() - pointA.getY();
    }

    /**
     * {@inheritDoc}}
     */
    @Override
    public double angle(final Vector2D vector) {
        return multiply(vector) / (this.module() * vector.module());
    }

    /**
     * {@inheritDoc}}
     */
    @Override
    public final double angleOfThisVector() {
        // Special cases when at least one component is 0
        if (this.xComponent == 0) {
            return this.yComponent > 0 ? 0 
                    : this.yComponent == 0 ? 0 
                    : Math.toDegrees(Math.PI);
        } else if (this.yComponent == 0) {
            return this.xComponent > 0 ? Math.toDegrees(Math.PI / 2) 
                    : Math.toDegrees(Math.PI * 3 / 2);
        }
        // When both components are not 0
        double res = Math.atan(this.yComponent / this.xComponent);
        if (this.xComponent < 0 && this.yComponent < 0) { // III quadrant
            res = Math.PI + res;
        } else if (this.xComponent < 0) { // IV quadrant
            res = 3 / 2 * Math.PI + res;
        } else if (this.yComponent < 0) { // II quadrant
            res = Math.PI / 2 + res;
        }
        return Math.toDegrees(res);
    }

}
