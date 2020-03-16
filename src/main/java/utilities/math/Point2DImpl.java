package utilities.math;

public class Point2DImpl implements Point2D {

    private double x;
    private double y;

    public Point2DImpl() {
        this.x = 0;
        this.y = 0;
    }

    public Point2DImpl(final double x, final double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * 
     * @param x
     */
    public void setX(final double x) {
        this.x = x;
    }

    /**
     * 
     * @param y
     */
    public void setY(final double y) {
        this.y = y;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double getX() {
        return this.x;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double getY() {
        return this.y;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Point2D translate(final Point2D translation) {
        return new Point2DImpl(this.getX() + translation.getX(), this.getY() + translation.getY());
    }


}
