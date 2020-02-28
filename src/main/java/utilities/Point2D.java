package utilities;

public class Point2D {

    private double x;
    private double y;

    public Point2D() {
        this.x = 0;
        this.y = 0;
    }

    public Point2D(final double x, final double y) {
        this.x = x;
        this.y = y;
    }

    public final double getX() {
        return this.x;
    }

    public final double getY() {
        return this.y;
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
}
