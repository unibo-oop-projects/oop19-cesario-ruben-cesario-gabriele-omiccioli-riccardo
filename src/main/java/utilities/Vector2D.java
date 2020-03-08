package utilities;

/**
 *  Models functions for 2-dimensional vectors.
 */
public interface Vector2D {

    /**
     * Returns the components of this vector.
     * @return the components of this vector.
     */
    Point2D components();

    /**
     * Returns a new vector opposite of the vector.
     * @return a new vector opposite of the vector.
     */
    Vector2D opposite();

    /**
     * Sums the two vectors.
     * @param vector
     * @return a new vector, sum between the two vectors.
     */
    Vector2D add(Vector2D vector);

    /**
     * Determines the difference between the first vector and the second vector.
     * @param vector
     * @return a new vector, difference between the two vectors.
     */
    default Vector2D sub(Vector2D vector) {
        return this.add(vector.opposite());
    }

    //TODO: Vector2D multiply(double scalar);

}
