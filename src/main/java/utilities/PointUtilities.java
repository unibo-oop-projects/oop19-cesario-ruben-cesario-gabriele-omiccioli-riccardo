package utilities;

public class PointUtilities implements MathPoint {

    /**
     * 
     */
    @Override
    public Point2D translate(final Point2D point, final Point2D translation) {
        return new Point2D(point.getX() + translation.getX(), point.getY() + translation.getY());
    }

}
