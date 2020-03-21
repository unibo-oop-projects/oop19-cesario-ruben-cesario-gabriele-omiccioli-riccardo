package utilities.math;

/**
 *  Models a point in a n-dimensional space.
 */
public interface Point2D {

    /**
     * Translates the point by the specified translation.
     * @param translation : the coordinates to be added to the point.
     * @return a new point, translation of this the.
     */
    Point2D translate(Point2D translation);

    // TODO: double distance(Point2D point);

    double getX();

    double getY();

}
