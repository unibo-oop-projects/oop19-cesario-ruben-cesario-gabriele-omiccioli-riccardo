package utilities;

/**
 *  Models functions for 2-dimensional vectors.
 */
public interface MathVector {

    /**
     * Returns the components of this vector.
     * @param vector
     * @return the components of this vector.
     */
    Point2D components(Vector2D vector);

    /**
     * Returns a new vector opposite of the vector.
     * @param vector
     * @return a new vector opposite of the vector.
     */
    Vector2D opposite(Vector2D vector);

    /**
     * Sums the two vectors.
     * @param vector1 : the first vector.
     * @param vector2 : the second vector.
     * @return a new vector, sum between the two vectors.
     */
    Vector2D add(Vector2D vector1, Vector2D vector2);

    /**
     * Determines the difference between the first vector and the second vector.
     * @param vector1 : the first vector.
     * @param vector2 : the vector to be subtracted.
     * @return a new vector, difference between the two vectors.
     */
    Vector2D sub(Vector2D vector1, Vector2D vector2);

}
