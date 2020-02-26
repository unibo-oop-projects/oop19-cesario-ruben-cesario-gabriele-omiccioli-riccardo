package utilities;

/**
 *  Models a point in a n-dimensional space.
 */
public interface Point {

    /**
     * Translates this point by the specified translation.
     * @param translation: the coordinates to be added to this point.
     * @return a new point, translation of this point.
     */
    public Point translate(Point translation);
    
}
