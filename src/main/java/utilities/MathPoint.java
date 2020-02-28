package utilities;

/**
 *  Models a point in a n-dimensional space.
 */
public interface MathPoint {

    /**
     * Translates the point by the specified translation.
     * @param point
     * @param translation : the coordinates to be added to the point.
     * @return a new point, translation of this the.
     */
    Point2D translate(Point2D point, Point2D translation);

}
